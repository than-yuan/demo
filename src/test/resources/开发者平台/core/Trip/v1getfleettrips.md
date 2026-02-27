# Get vehicle trips

<n class="warning">
<nh>
<i class="fa fa-exclamation-circle"></i>
This endpoint is still on our legacy API.
</nh>
</n>

Get historical trips data for specified vehicle. This method returns a set of historical trips data for the specified vehicle in the specified time range.

**Submit Feedback**: Likes, dislikes, and API feature requests should be filed as feedback in our <a href="https://forms.gle/zkD4NCH7HjKb7mm69" target="_blank">API feedback form</a>. If you encountered an issue or noticed inaccuracies in the API documentation, please <a href="https://www.samsara.com/help" target="_blank">submit a case</a> to our support team.

To use this endpoint, select **Read Vehicle Trips** under the Vehicles category when creating or editing an API token. <a href="https://developers.samsara.com/docs/authentication#scopes-for-api-tokens" target="_blank">Learn More.</a>

# OpenAPI definition

````json
{
  "components": {
    "securitySchemes": {
      "AccessTokenHeader": {
        "type": "http",
        "scheme": "bearer"
      }
    }
  },
  "info": {
    "description": "<style type=\"text/css\">\nn {\n    padding: 1em;\n    width: 100%;\n    display: block;\n    margin: 28px 0;\n}\nn.info {\n    background-color: rgba(0, 51, 160, 0.1);\n}\nn.warning {\n    background-color: #fdf6e3;\n}\ni:before {\n    margin-right: 6px;\n}\nnh {\n    font-size: 1.5rem;\n    font-weight: 700;\n    line-height: 1.1;\n    display: block;\n}\nnb {\n    margin-top: 10px;\n    padding-left: 22px;\n    display: block;\n}\n</style>\n\n# Overview\n\n<n class=\"info\">\n<nh>\n<i class=\"fa fa-info-circle\"></i>\nSomething new!\n</nh>\n<nb>\nWelcome Samsara's new and improved API. Check out our FAQ [here](https://developers.samsara.com/docs/introducing-our-next-generation-api) to see what's changed and learn how to get started.<br>\n<br>\nWant to access the legacy API docs? You can find them [here](https://www.samsara.com/api-legacy).<br>\n<br>\n*Note: Because this is a new set of APIs, we have not transitioned all endpoints over to this standard. Endpoints that still use the legacy standards are indicated in the reference documentation. If you can't find an API that you're looking for, we encourage you to look for it in our [legacy API docs](https://www.samsara.com/api-legacy) as we continue to transition all endpoints over. Check back here for updates!*<br>\n<br>\nSubmit your feedback [here](https://forms.gle/r4bs6HQshQAvBuwv6)!\n</nb>\n</n>\n\nSamsara provides API endpoints so that you can build powerful applications and custom solutions with sensor data. Samsara has endpoints available to track and analyze sensors, vehicles, and entire fleets.\n\nThe Samsara API is a [RESTful API](https://en.wikipedia.org/wiki/Representational_state_transfer). It uses standard [HTTP](https://en.wikipedia.org/wiki/Hypertext_Transfer_Protocol) authentication, verbs, and response codes, and it returns [JSON](http://www.json.org/) response bodies. If you're familiar with what you can build with a REST API, then this will be your go-to API reference.\n\nVisit [developers.samsara.com](https://developers.samsara.com) to find getting started guides and an API overview.\n\nIf you have any questions, please visit https://samsara.com/help.\n\n## Endpoints\n\nAll our APIs can be accessed through HTTP requests to URLs like:\n\n```\nhttps://api.samsara.com/<endpoint>\n```\n\nFor EU customers, this URL will be:\n\n```\nhttps://api.eu.samsara.com/<endpoint>\n```\n\n<n class=\"warning\">\n<nh>\n<i class=\"fa fa-exclamation-circle\"></i>\nNote\n</nh>\n<nb>\nLegacy endpoints will have the URL: `https://api.samsara.com/v1/<endpoint>` or `https://api.eu.samsara.com/v1/<endpoint>`\n</nb>\n</n>\n\n## Authentication\n\nTo authenticate your API request you will need to include your secret token. You can manage your API tokens in the [Dashboard](https://cloud.samsara.com). They are visible under `Settings->Organization->API Tokens`.\n\nYour API tokens carry many privileges, so be sure to keep them secure. Do not share your secret API tokens in publicly accessible areas such as GitHub, client-side code, and so on.\n\nAuthentication to the API is performed via Bearer Token in the HTTP Authorization header. Provide your API token as the `access_token` value in an `Authorization: Bearer` header. You do not need to provide a password:\n\n```curl\nAuthorization: Bearer {access_token}\n```\n\nAll API requests must be made over [HTTPS](https://en.wikipedia.org/wiki/HTTPS). Calls made over plain HTTP or without authentication will fail.\n\n### OAuth2\nIf building an application for our marketplace, our API is accessible via. OAuth2 as well.\n\n| Type  | Value |\n| ------------- |:-------------:|\n| Security scheme      | OAuth2                                   |\n| OAuth2 Flow          | accessCode                               |\n| Authorization URL    | https://api.samsara.com/oauth2/authorize |\n| Token URL            | https://api.samsara.com/oauth2/token     |\n\n\n\n## Common Patterns\n\nYou can find more info about request methods, response codes, error codes, versioning, pagination, timestamps, and mini-objects [here](https://developers.samsara.com/docs/common-structures).\n",
    "title": "Samsara API",
    "version": "2025-10-23"
  },
  "openapi": "3.0.1",
  "paths": {
    "/v1/fleet/trips": {
      "get": {
        "description": "<n class=\"warning\">\n<nh>\n<i class=\"fa fa-exclamation-circle\"></i>\nThis endpoint is still on our legacy API.\n</nh>\n</n>\n\nGet historical trips data for specified vehicle. This method returns a set of historical trips data for the specified vehicle in the specified time range. \n\n **Submit Feedback**: Likes, dislikes, and API feature requests should be filed as feedback in our <a href=\"https://forms.gle/zkD4NCH7HjKb7mm69\" target=\"_blank\">API feedback form</a>. If you encountered an issue or noticed inaccuracies in the API documentation, please <a href=\"https://www.samsara.com/help\" target=\"_blank\">submit a case</a> to our support team.\n\nTo use this endpoint, select **Read Vehicle Trips** under the Vehicles category when creating or editing an API token. <a href=\"https://developers.samsara.com/docs/authentication#scopes-for-api-tokens\" target=\"_blank\">Learn More.</a>",
        "operationId": "V1getFleetTrips",
        "parameters": [
          {
            "description": "Vehicle ID to query.",
            "in": "query",
            "name": "vehicleId",
            "required": true,
            "schema": {
              "format": "int64",
              "type": "integer"
            }
          },
          {
            "description": "Beginning of the time range, specified in milliseconds UNIX time. Limited to a 90 day window with respect to startMs and endMs",
            "in": "query",
            "name": "startMs",
            "required": true,
            "schema": {
              "format": "int64",
              "type": "integer"
            }
          },
          {
            "description": "End of the time range, specified in milliseconds UNIX time.",
            "in": "query",
            "name": "endMs",
            "required": true,
            "schema": {
              "format": "int64",
              "type": "integer"
            }
          }
        ],
        "responses": {
          "200": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Contains the trips for the vehicle in the requested timeframe. A trip is represented as an object that contains startMs, startLocation, startAddress, startCoordinates, endMs, endLocation, endAddress and endCoordinates. Ongoing trips will be returned with 9223372036854775807 as their endMs.",
                  "properties": {
                    "trips": {
                      "items": {
                        "properties": {
                          "assetIds": {
                            "description": "List of associated asset IDs",
                            "example": [
                              122
                            ],
                            "items": {
                              "format": "int64",
                              "type": "integer"
                            },
                            "type": "array"
                          },
                          "codriverIds": {
                            "description": "List of codriver IDs",
                            "example": [
                              122
                            ],
                            "items": {
                              "format": "int64",
                              "type": "integer"
                            },
                            "type": "array"
                          },
                          "distanceMeters": {
                            "description": "Length of the trip in meters. This value is calculated from the GPS data collected by the Samsara Vehicle Gateway.",
                            "example": 2500,
                            "type": "integer"
                          },
                          "driverId": {
                            "description": "ID of the driver.",
                            "example": 719,
                            "type": "integer"
                          },
                          "endAddress": {
                            "description": "Text representation of nearest identifiable location to the end (latitude, longitude) coordinates.",
                            "properties": {
                              "address": {
                                "description": "The formatted address",
                                "example": "123 Main St, Sunnyvale, CA 94089",
                                "type": "string"
                              },
                              "id": {
                                "description": "The ID of the address",
                                "example": 581,
                                "format": "int64",
                                "type": "number"
                              },
                              "name": {
                                "description": "The name of the address",
                                "example": "Ramen Tatsunoya",
                                "type": "string"
                              }
                            },
                            "type": "object",
                            "x-readme-ref-name": "V1TripResponse_endAddress"
                          },
                          "endCoordinates": {
                            "description": "End (latitude, longitude) in decimal degrees.",
                            "properties": {
                              "latitude": {
                                "example": 23.413702345,
                                "format": "double",
                                "type": "number"
                              },
                              "longitude": {
                                "example": -91.502888123,
                                "format": "double",
                                "type": "number"
                              }
                            },
                            "type": "object",
                            "x-readme-ref-name": "V1TripResponse_endCoordinates"
                          },
                          "endLocation": {
                            "description": "Geocoded street address of start (latitude, longitude) coordinates.",
                            "example": "571 S Lake Ave, Pasadena, CA 91101",
                            "type": "string"
                          },
                          "endMs": {
                            "description": "End of the trip in UNIX milliseconds. Ongoing trips are indicated by an endMs value of 9223372036854775807.",
                            "example": 1462881998034,
                            "type": "integer"
                          },
                          "endOdometer": {
                            "description": "Odometer reading (in meters) at the end of the trip. This is read from the vehicle's on-board diagnostics. If Samsara cannot read the vehicle's odometer values from on-board diagnostics, this value will be 0.",
                            "example": 210430500,
                            "type": "integer"
                          },
                          "fuelConsumedMl": {
                            "description": "Amount in milliliters of fuel consumed on this trip.",
                            "example": 75700,
                            "type": "integer"
                          },
                          "startAddress": {
                            "description": "Text representation of nearest identifiable location to the start (latitude, longitude) coordinates.",
                            "properties": {
                              "address": {
                                "description": "The formatted address",
                                "example": "123 Main St, Sunnyvale, CA 94089",
                                "type": "string"
                              },
                              "id": {
                                "description": "The ID of the address",
                                "example": 581,
                                "format": "int64",
                                "type": "number"
                              },
                              "name": {
                                "description": "The name of the address",
                                "example": "Ramen Tatsunoya",
                                "type": "string"
                              }
                            },
                            "type": "object",
                            "x-readme-ref-name": "V1TripResponse_startAddress"
                          },
                          "startCoordinates": {
                            "description": "Start (latitude, longitude) in decimal degrees.",
                            "properties": {
                              "latitude": {
                                "example": 29.443702345,
                                "format": "double",
                                "type": "number"
                              },
                              "longitude": {
                                "example": -98.502888123,
                                "format": "double",
                                "type": "number"
                              }
                            },
                            "type": "object",
                            "x-readme-ref-name": "V1TripResponse_startCoordinates"
                          },
                          "startLocation": {
                            "description": "Geocoded street address of start (latitude, longitude) coordinates.",
                            "example": "16 N Fair Oaks Ave, Pasadena, CA 91103",
                            "type": "string"
                          },
                          "startMs": {
                            "description": "Beginning of the trip in UNIX milliseconds.",
                            "example": 1462878398034,
                            "type": "integer"
                          },
                          "startOdometer": {
                            "description": "Odometer reading (in meters) at the beginning of the trip. This is read from the vehicle's on-board diagnostics. If Samsara cannot read the vehicle's odometer values from on-board diagnostics, this value will be 0.",
                            "example": 210430450,
                            "type": "integer"
                          },
                          "tollMeters": {
                            "description": "Length in meters trip spent on toll roads.",
                            "example": 32000,
                            "type": "integer"
                          }
                        },
                        "type": "object",
                        "x-readme-ref-name": "V1TripResponse_trips"
                      },
                      "type": "array"
                    }
                  },
                  "type": "object",
                  "x-readme-ref-name": "V1TripResponse"
                }
              }
            },
            "description": "List of trips taken by the requested vehicle within the specified timeframe. Ongoing trips will be returned with 9223372036854775807 as their endMs."
          },
          "default": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Error message describing why the request failed.",
                  "type": "string",
                  "x-readme-ref-name": "V1ErrorResponse"
                }
              }
            },
            "description": "Unexpected error."
          }
        },
        "summary": "Get vehicle trips",
        "tags": [
          "Trips"
        ]
      }
    }
  },
  "security": [
    {
      "AccessTokenHeader": []
    }
  ],
  "servers": [
    {
      "url": "https://api.samsara.com"
    },
    {
      "url": "https://api.eu.samsara.com"
    },
    {
      "url": "https://api.ca.samsara.com"
    }
  ],
  "tags": [
    {
      "name": "Trips"
    }
  ],
  "x-original-swagger-version": "2.0"
}
````
