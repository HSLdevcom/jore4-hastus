package fi.hsl.jore4.hastus.service.importing

import org.springframework.http.HttpStatus
import org.springframework.web.server.ResponseStatusException

class MissingAuthenticatedUserIdException :
    ResponseStatusException(
        HttpStatus.UNAUTHORIZED,
        "Authenticated Hasura user ID is required for timetable import"
    )
