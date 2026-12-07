package vn.iotstar.controller;

import org.springframework.graphql.data.method.annotation.GraphQlExceptionHandler;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.web.bind.annotation.ControllerAdvice;

import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.schema.DataFetchingEnvironment;

/**
 * Tra loi nghiep vu (IllegalArgumentException) ve client duoi dang GraphQL error co message ro rang
 */
@ControllerAdvice
public class GraphQLExceptionHandler {

	@GraphQlExceptionHandler
	public GraphQLError handleIllegalArgument(IllegalArgumentException ex, DataFetchingEnvironment env) {
		return GraphqlErrorBuilder.newError(env)
				.errorType(ErrorType.BAD_REQUEST)
				.message(ex.getMessage())
				.build();
	}
}
