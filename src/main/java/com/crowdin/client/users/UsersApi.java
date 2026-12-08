package com.crowdin.client.users;

import com.crowdin.client.core.CrowdinApi;
import com.crowdin.client.core.http.HttpRequestConfig;
import com.crowdin.client.core.http.exceptions.HttpBadRequestException;
import com.crowdin.client.core.http.exceptions.HttpException;
import com.crowdin.client.core.model.*;
import com.crowdin.client.users.model.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class UsersApi extends CrowdinApi {
    public UsersApi(Credentials credentials) {
        super(credentials);
    }

    public UsersApi(Credentials credentials, ClientConfig clientConfig) {
        super(credentials, clientConfig);
    }

    /**
     * List group managers. For Crowdin Enterprise only
     * @param groupId Group Identifier. Get via List Groups
     * @param teamIds Defines team ids. It can be one team id or a list of comma-separated ones.
     * @param orderBy
     * @return list of group managers
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.groups.managers.getMany" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<GroupManager> listGroupManagers(Long groupId, List<Long> teamIds, String orderBy) throws HttpException, HttpBadRequestException {
        Map<String, Optional<Object>> queryParams = HttpRequestConfig.buildUrlParams(
                "teamIds", Optional.ofNullable(joinIds(teamIds)),
                "orderBy", Optional.ofNullable(orderBy)
        );
        GroupManagerResponseList response = this.httpClient.get(this.url + "/groups/" + groupId + "/managers", new HttpRequestConfig(queryParams), GroupManagerResponseList.class);
        return GroupManagerResponseList.to(response);
    }

    /**
     * List group managers. For Crowdin Enterprise only
     * @param groupId Group Identifier. Get via List Groups
     * @param params ListGroupManagersParams
     * @return list of group managers
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.groups.managers.getMany" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<GroupManager> listGroupManagers(Long groupId, ListGroupManagersParams params) throws HttpException, HttpBadRequestException {
        ListGroupManagersParams query = Optional.ofNullable(params).orElse(new ListGroupManagersParams());

        Map<String, Optional<Object>> queryParams = HttpRequestConfig.buildUrlParams(
                "teamIds", Optional.ofNullable(joinIds(query.getTeamIds())),
                "orderBy", Optional.ofNullable(OrderByField.generateSortParam(query.getOrderBy())),
                "limit", Optional.ofNullable(query.getLimit()),
                "offset", Optional.ofNullable(query.getOffset())
        );
        GroupManagerResponseList response = this.httpClient.get(this.url + "/groups/" + groupId + "/managers", new HttpRequestConfig(queryParams), GroupManagerResponseList.class);
        return GroupManagerResponseList.to(response);
    }

    /**
     * Update group managers. For Crowdin Enterprise only
     * @param groupId group identifier
     * @param request request object
     * @return list of updated group managers
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.groups.managers.patch" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<GroupManager> updateGroupManagers(Long groupId, List<PatchRequest> request) throws HttpException, HttpBadRequestException {
        GroupManagerResponseList response = this.httpClient.patch(this.url + "/groups/" + groupId + "/managers", request, new HttpRequestConfig(), GroupManagerResponseList.class);
        return GroupManagerResponseList.to(response);
    }

    /**
     * Get group manager. For Crowdin Enterprise only
     * @param groupId group identifier
     * @param userId user identifier
     * @return group manager
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.groups.managers.get" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseObject<GroupManager> getGroupManager(Long groupId, Long userId) throws HttpException, HttpBadRequestException {
        GroupManagerResponseObject response = this.httpClient.get(this.url + "/groups/" + groupId + "/managers/" + userId, new HttpRequestConfig(), GroupManagerResponseObject.class);
        return ResponseObject.of(response.getData());
    }

    /**
     * List project members. For Crowdin Enterprise only
     * @param projectId Project Identifier. Get via List Projects
     * @param search Search users by firstName, lastName or username
     * @param languageId Language Identifier. Get via Project Target Languages
     * @param workflowStepId Workflow Step Identifier. Get via List Workflow Steps
     * @param limit A maximum number of items to retrieve
     * @param offset A starting offset in the collection
     * @return list of project members
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.projects.members.getMany" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<ProjectMember> listProjectMembersEnterprise(Long projectId, String search, String languageId, Long workflowStepId, Integer limit, Integer offset) throws HttpException, HttpBadRequestException {
        String builtUrl = String.format("%s/projects/%d/members", this.url, projectId);
        Map<String, Optional<Object>> queryParams = HttpRequestConfig.buildUrlParams(
            "search", Optional.ofNullable(search),
            "languageId", Optional.ofNullable(languageId),
            "workflowStepId", Optional.ofNullable(workflowStepId),
            "limit", Optional.ofNullable(limit),
            "offset", Optional.ofNullable(offset)
        );
        ProjectMemberResponseList response = this.httpClient.get(builtUrl, new HttpRequestConfig(queryParams), ProjectMemberResponseList.class);
        return ProjectMemberResponseList.to(response);
    }

    /**
     * List project members. For Crowdin Enterprise only
     * @param projectId Project Identifier. Get via List Projects
     * @param search Search users by firstName, lastName or username
     * @param languageId Language Identifier. Get via Project Target Languages
     * @param workflowStepId Workflow Step Identifier. Get via List Workflow Steps
     * @param limit A maximum number of items to retrieve
     * @param offset A starting offset in the collection
     * @param orderBy list of OrderByField
     * @return list of project members
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.projects.members.getMany" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<ProjectMember> listProjectMembersEnterprise(Long projectId, String search, String languageId, Long workflowStepId, Integer limit, Integer offset, List<OrderByField> orderBy) throws HttpException, HttpBadRequestException {
        String builtUrl = String.format("%s/projects/%d/members", this.url, projectId);
        Map<String, Optional<Object>> queryParams = HttpRequestConfig.buildUrlParams(
                "search", Optional.ofNullable(search),
                "languageId", Optional.ofNullable(languageId),
                "workflowStepId", Optional.ofNullable(workflowStepId),
                "limit", Optional.ofNullable(limit),
                "offset", Optional.ofNullable(offset),
                "orderBy", Optional.ofNullable(OrderByField.generateSortParam(orderBy))
        );
        ProjectMemberResponseList response = this.httpClient.get(builtUrl, new HttpRequestConfig(queryParams), ProjectMemberResponseList.class);
        return ProjectMemberResponseList.to(response);
    }

    /**
     * @param projectId project identifier
     * @param request request object
     * @return project team members response info
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/api/v2/#operation/api.projects.members.post" target="_blank"><b>API Documentation</b></a></li>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.projects.members.post" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ProjectMembersResponse addProjectMember(Long projectId, AddProjectMemberRequest request) throws HttpException, HttpBadRequestException {
        return this.httpClient.post(this.url + "/projects/" + projectId + "/members", request, new HttpRequestConfig(), ProjectMembersResponse.class);
    }

    /**
     * @param projectId project identifier
     * @param memberId member identifier
     * @return project member info
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/api/v2/#operation/api.projects.members.get" target="_blank"><b>API Documentation</b></a></li>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.projects.members.get" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseObject<ProjectMember> getProjectMemberPermissions(Long projectId, Long memberId) throws HttpException, HttpBadRequestException {
        String builtUrl = String.format("%s/projects/%d/members/%d", this.url, projectId, memberId);
        ProjectMemberResponseObject response = this.httpClient.get(builtUrl, new HttpRequestConfig(), ProjectMemberResponseObject.class);
        return ResponseObject.of(response.getData());

    }

    /**
     * @param projectId project identifier
     * @param memberId member identifier
     * @param request request object
     * @return updated project member info
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/api/v2/#operation/api.projects.members.put" target="_blank"><b>API Documentation</b></a></li>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.projects.members.put" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseObject<ProjectMember> replaceProjectMemberPermissions(Long projectId, Long memberId, ReplaceProjectMemberPermissionsRequest request) throws HttpException, HttpBadRequestException {
        String builtUrl = String.format("%s/projects/%d/members/%d", this.url, projectId, memberId);
        ProjectMemberResponseObject response = this.httpClient.put(builtUrl, request, new HttpRequestConfig(), ProjectMemberResponseObject.class);
        return ResponseObject.of(response.getData());
    }

    /**
     * @param projectId project identifier
     * @param memberId member identifier
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/api/v2/#operation/api.projects.members.delete" target="_blank"><b>API Documentation</b></a></li>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.projects.members.delete" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public void deleteMemberFromProject(Long projectId, Long memberId) throws HttpException, HttpBadRequestException {
        String builtUrl = String.format("%s/projects/%d/members/%d", this.url, projectId, memberId);
        this.httpClient.delete(builtUrl, new HttpRequestConfig(), Void.class);
    }

    /**
     * @param status filter by status
     * @param search search users by firstName, lastName, username, or email (2 or more characters)
     * @param twoFactor filter by two-factor authentication status
     * @param limit maximum number of items to retrieve (default 25)
     * @param offset starting offset in the collection (default 0)
     * @return list of users
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.users.getMany" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<User> listUsers(Status status, String search, TwoFactor twoFactor, Integer limit, Integer offset) throws HttpException, HttpBadRequestException {
        Map<String, Optional<Object>> queryParams = HttpRequestConfig.buildUrlParams(
                "status", Optional.ofNullable(status),
                "search", Optional.ofNullable(search),
                "twoFactor", Optional.ofNullable(twoFactor),
                "limit", Optional.ofNullable(limit),
                "offset", Optional.ofNullable(offset)
        );
        UserResponseList userResponseList = this.httpClient.get(this.url + "/users", new HttpRequestConfig(queryParams), UserResponseList.class);
        return UserResponseList.to(userResponseList);
    }

    /**
     * @param status filter by status
     * @param search search users by firstName, lastName, username, or email (2 or more characters)
     * @param twoFactor filter by two-factor authentication status
     * @param limit maximum number of items to retrieve (default 25)
     * @param offset starting offset in the collection (default 0)
     * @param orderBy list of OrderByField
     * @return list of users
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.users.getMany" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<User> listUsers(Status status, String search, TwoFactor twoFactor, Integer limit, Integer offset, List<OrderByField> orderBy) throws HttpException, HttpBadRequestException {
        Map<String, Optional<Object>> queryParams = HttpRequestConfig.buildUrlParams(
                "status", Optional.ofNullable(status),
                "search", Optional.ofNullable(search),
                "twoFactor", Optional.ofNullable(twoFactor),
                "limit", Optional.ofNullable(limit),
                "offset", Optional.ofNullable(offset),
                "orderBy", Optional.ofNullable(OrderByField.generateSortParam(orderBy))
        );
        UserResponseList userResponseList = this.httpClient.get(this.url + "/users", new HttpRequestConfig(queryParams), UserResponseList.class);
        return UserResponseList.to(userResponseList);
    }

    /**
     * @param params ListUsersParams
     * @return list of teams
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.users.getMany" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<User> listUsers(ListUsersParams params) throws HttpException, HttpBadRequestException {
        ListUsersParams query = Optional.ofNullable(params).orElse(new ListUsersParams());

        Map<String, Optional<Object>> queryParams = HttpRequestConfig.buildUrlParams(
                "status", Optional.ofNullable(query.getStatus()),
                "search", Optional.ofNullable(query.getSearch()),
                "twoFactor", Optional.ofNullable(query.getTwoFactor()),
                "limit", Optional.ofNullable(query.getLimit()),
                "offset", Optional.ofNullable(query.getOffset()),
                "orderBy", Optional.ofNullable(OrderByField.generateSortParam(query.getOrderBy())),
                "organizationRoles", Optional.ofNullable(
                        query.getOrganizationRoles() == null ? null : query.getOrganizationRoles().stream()
                                .map(organizationRole -> organizationRole.to(organizationRole))
                                .collect(Collectors.joining(","))
                ),
                "teamId", Optional.ofNullable(query.getTeamId()),
                "projectIds", Optional.ofNullable(
                        query.getProjectIds() == null ? null : query.getProjectIds().stream()
                                .map(String::valueOf)
                                .collect(Collectors.joining(","))
                ),
                "projectRoles", Optional.ofNullable(
                        query.getProjectRoles() == null ? null : query.getProjectRoles().stream()
                                .map(projectRole -> projectRole.to(projectRole))
                                .collect(Collectors.joining(","))
                ),
                "languageIds", Optional.ofNullable(
                        query.getLanguageIds() == null ? null : String.join(",", query.getLanguageIds())
                ),
                "groupIds", Optional.ofNullable(
                        query.getGroupIds() == null ? null : query.getGroupIds().stream()
                                .map(String::valueOf)
                                .collect(Collectors.joining(","))
                ),
                "lastSeenFrom", Optional.ofNullable(query.getLastSeenFrom()),
                "lastSeenTo", Optional.ofNullable(query.getLastSeenTo())
        );
        UserResponseList userResponseList = this.httpClient.get(this.url + "/users", new HttpRequestConfig(queryParams), UserResponseList.class);
        return UserResponseList.to(userResponseList);
    }

    /**
     * @param request request object
     * @return invited user
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.users.post" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseObject<User> inviteUser(InviteUserRequest request) throws HttpException, HttpBadRequestException {
        UserResponseObject invitedUserResponseObject = this.httpClient.post(this.url + "/users", request, new HttpRequestConfig(), UserResponseObject.class);
        return ResponseObject.of(invitedUserResponseObject.getData());
    }

    /**
     * @param userId user identifier
     * @return user
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.users.getById" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseObject<User> getUser(Long userId) throws HttpException, HttpBadRequestException {
        UserResponseObject languageResponseObject = this.httpClient.get(this.url + "/users/" + userId, new HttpRequestConfig(), UserResponseObject.class);
        return ResponseObject.of(languageResponseObject.getData());
    }

    /**
     * @param userId user identifier
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.users.delete" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public void deleteUser(Long userId) throws HttpException, HttpBadRequestException{
        this.httpClient.delete(this.url + "/users/" + userId, new HttpRequestConfig(), Void.class);
    }

    /**
     * @param userId  user identifier
     * @param request request object
     * @return updated user
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.users.patch" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseObject<User> editUser(Long userId, List<PatchRequest> request) throws HttpException, HttpBadRequestException {
        UserResponseObject editedUserResponseObject = this.httpClient.patch(this.url + "/users/" + userId, request, new HttpRequestConfig(), UserResponseObject.class);
        return ResponseObject.of(editedUserResponseObject.getData());
    }

    /**
     * @return current authenticated user
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/api/v2/#operation/api.user.get" target="_blank"><b>API Documentation</b></a></li>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.user.get" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseObject<User> getAuthenticatedUser() throws HttpException, HttpBadRequestException {
        UserResponseObject languageResponseObject = this.httpClient.get(this.url + "/user", new HttpRequestConfig(), UserResponseObject.class);
        return ResponseObject.of(languageResponseObject.getData());
    }

    /**
     * Edit authenticated user. For Crowdin only
     * @param request request object (supported paths: /username, /fullName, /timezone, /avatarStorageId)
     * @return updated authenticated user
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/api/v2/#operation/api.user.patch" target="_blank"><b>API Documentation</b></a></li>
     * </ul>
     */
    public ResponseObject<User> editAuthenticatedUser(List<PatchRequest> request) throws HttpException, HttpBadRequestException {
        UserResponseObject userResponseObject = this.httpClient.patch(this.url + "/user", request, new HttpRequestConfig(), UserResponseObject.class);
        return ResponseObject.of(userResponseObject.getData());
    }

    /**
     * List user project permissions. For Crowdin Enterprise only
     * @param userId user identifier
     * @param limit maximum number of items to retrieve (default 25)
     * @param offset starting offset in the collection (default 0)
     * @return list of user project permissions
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.users.projects.permissions.getMany" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<ProjectPermissions> listUserProjectPermissions(Long userId, Integer limit, Integer offset) throws HttpException, HttpBadRequestException {
        Map<String, Optional<Object>> queryParams = HttpRequestConfig.buildUrlParams(
                "limit", Optional.ofNullable(limit),
                "offset", Optional.ofNullable(offset)
        );
        ProjectPermissionsResponseList response = this.httpClient.get(this.url + "/users/" + userId + "/projects/permissions", new HttpRequestConfig(queryParams), ProjectPermissionsResponseList.class);
        return ProjectPermissionsResponseList.to(response);
    }

    /**
     * Edit user project permissions. For Crowdin Enterprise only
     * @param userId user identifier
     * @param request request object (path format: /{projectId}/roles)
     * @return list of updated user project permissions
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.users.projects.permissions.patch" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<ProjectPermissions> editUserProjectPermissions(Long userId, List<PatchRequest> request) throws HttpException, HttpBadRequestException {
        ProjectPermissionsResponseList response = this.httpClient.patch(this.url + "/users/" + userId + "/projects/permissions", request, new HttpRequestConfig(), ProjectPermissionsResponseList.class);
        return ProjectPermissionsResponseList.to(response);
    }

    /**
     * List user project contributions. For Crowdin Enterprise only
     * @param userId user identifier
     * @param limit maximum number of items to retrieve (default 25)
     * @param offset starting offset in the collection (default 0)
     * @return list of user project contributions
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/enterprise/api/v2/#operation/api.users.projects.contributions.getMany" target="_blank"><b>Enterprise API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<UserProjectContribution> listUserProjectContributions(Long userId, Integer limit, Integer offset) throws HttpException, HttpBadRequestException {
        Map<String, Optional<Object>> queryParams = HttpRequestConfig.buildUrlParams(
                "limit", Optional.ofNullable(limit),
                "offset", Optional.ofNullable(offset)
        );
        UserProjectContributionResponseList response = this.httpClient.get(this.url + "/users/" + userId + "/projects/contributions", new HttpRequestConfig(queryParams), UserProjectContributionResponseList.class);
        return UserProjectContributionResponseList.to(response);
    }

    /**
     * @param projectId project identifier
     * @param search search users by firstName, lastName, username, or email (2 or more characters)
     * @param limit maximum number of items to retrieve (default 25)
     * @param offset starting offset in the collection (default 0)
     * @return list of team members
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/api/v2/#operation/api.projects.members.getMany" target="_blank"><b>API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<TeamMember> listProjectMembers(Long projectId, String search, Integer limit, Integer offset) throws HttpException, HttpBadRequestException {
        Map<String, Optional<Object>> queryParams = HttpRequestConfig.buildUrlParams(
                "search", Optional.ofNullable(search),
                "limit", Optional.ofNullable(limit),
                "offset", Optional.ofNullable(offset)
        );
        TeamMemberResponseList teamMemberResponseList = this.httpClient.get(this.url + "/projects/" + projectId + "/members", new HttpRequestConfig(queryParams), TeamMemberResponseList.class);
        return TeamMemberResponseList.to(teamMemberResponseList);
    }

    /**
     * @param projectId project identifier
     * @param search search users by firstName, lastName, username, or email (2 or more characters)
     * @param limit maximum number of items to retrieve (default 25)
     * @param offset starting offset in the collection (default 0)
     * @param orderBy list of OrderByField
     * @return list of team members
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/api/v2/#operation/api.projects.members.getMany" target="_blank"><b>API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<TeamMember> listProjectMembers(Long projectId, String search, Integer limit, Integer offset, List<OrderByField> orderBy) throws HttpException, HttpBadRequestException {
        Map<String, Optional<Object>> queryParams = HttpRequestConfig.buildUrlParams(
                "search", Optional.ofNullable(search),
                "limit", Optional.ofNullable(limit),
                "offset", Optional.ofNullable(offset),
                "orderBy", Optional.ofNullable(OrderByField.generateSortParam(orderBy))
        );
        TeamMemberResponseList teamMemberResponseList = this.httpClient.get(this.url + "/projects/" + projectId + "/members", new HttpRequestConfig(queryParams), TeamMemberResponseList.class);
        return TeamMemberResponseList.to(teamMemberResponseList);
    }

    /**
     * List project members. For Crowdin only
     * @param projectId project identifier
     * @param params query parameters (search, role, languageId, orderBy, limit, offset)
     * @return list of team members
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/api/v2/#operation/api.projects.members.getMany" target="_blank"><b>API Documentation</b></a></li>
     * </ul>
     */
    public ResponseList<TeamMember> listProjectMembers(Long projectId, ListProjectMembersParams params) throws HttpException, HttpBadRequestException {
        ListProjectMembersParams query = Optional.ofNullable(params).orElse(new ListProjectMembersParams());
        Map<String, Optional<Object>> queryParams = HttpRequestConfig.buildUrlParams(
                "search", Optional.ofNullable(query.getSearch()),
                "role", Optional.ofNullable(query.getRole()),
                "languageId", Optional.ofNullable(query.getLanguageId()),
                "orderBy", Optional.ofNullable(OrderByField.generateSortParam(query.getOrderBy())),
                "limit", Optional.ofNullable(query.getLimit()),
                "offset", Optional.ofNullable(query.getOffset())
        );
        TeamMemberResponseList teamMemberResponseList = this.httpClient.get(this.url + "/projects/" + projectId + "/members", new HttpRequestConfig(queryParams), TeamMemberResponseList.class);
        return TeamMemberResponseList.to(teamMemberResponseList);
    }

    /**
     * @param projectId project identifier
     * @param memberId member identifier
     * @return team member
     * @see <ul>
     * <li><a href="https://developer.crowdin.com/api/v2/#operation/api.projects.members.get" target="_blank"><b>API Documentation</b></a></li>
     * </ul>
     */
    public ResponseObject<TeamMember> getMemberInfo(Long projectId, Long memberId) throws HttpException, HttpBadRequestException {
        TeamMemberResponseObject teamMemberResponseObject = this.httpClient.get(this.url + "/projects/" + projectId + "/members/" + memberId, new HttpRequestConfig(), TeamMemberResponseObject.class);
        return ResponseObject.of(teamMemberResponseObject.getData());
    }

    private static String joinIds(List<Long> ids) {
        return ids == null ? null : ids.stream().map(String::valueOf).collect(Collectors.joining(","));
    }
}
