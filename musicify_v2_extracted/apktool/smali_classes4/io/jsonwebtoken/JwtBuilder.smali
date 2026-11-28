.class public interface abstract Lio/jsonwebtoken/JwtBuilder;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loh/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loh/b<",
        "Lio/jsonwebtoken/JwtBuilder;",
        ">;"
    }
.end annotation


# virtual methods
.method public abstract addClaims(Ljava/util/Map;)Lio/jsonwebtoken/JwtBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lio/jsonwebtoken/JwtBuilder;"
        }
    .end annotation
.end method

.method public abstract base64UrlEncodeWith(Lth/g;)Lio/jsonwebtoken/JwtBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lth/g<",
            "[B",
            "Ljava/lang/String;",
            ">;)",
            "Lio/jsonwebtoken/JwtBuilder;"
        }
    .end annotation
.end method

.method public abstract claim(Ljava/lang/String;Ljava/lang/Object;)Lio/jsonwebtoken/JwtBuilder;
.end method

.method public abstract compact()Ljava/lang/String;
.end method

.method public abstract compressWith(Loh/c;)Lio/jsonwebtoken/JwtBuilder;
.end method

.method public abstract serializeToJsonWith(Lth/n;)Lio/jsonwebtoken/JwtBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lth/n<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "*>;>;)",
            "Lio/jsonwebtoken/JwtBuilder;"
        }
    .end annotation
.end method

.method public abstract setAudience(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;
.end method

.method public abstract synthetic setAudience(Ljava/lang/String;)Loh/b;
.end method

.method public abstract setClaims(Ljava/util/Map;)Lio/jsonwebtoken/JwtBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "*>;)",
            "Lio/jsonwebtoken/JwtBuilder;"
        }
    .end annotation
.end method

.method public abstract setClaims(Loh/a;)Lio/jsonwebtoken/JwtBuilder;
.end method

.method public abstract setExpiration(Ljava/util/Date;)Lio/jsonwebtoken/JwtBuilder;
.end method

.method public abstract synthetic setExpiration(Ljava/util/Date;)Loh/b;
.end method

.method public abstract setHeader(Ljava/util/Map;)Lio/jsonwebtoken/JwtBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lio/jsonwebtoken/JwtBuilder;"
        }
    .end annotation
.end method

.method public abstract setHeader(Loh/e;)Lio/jsonwebtoken/JwtBuilder;
.end method

.method public abstract setHeaderParam(Ljava/lang/String;Ljava/lang/Object;)Lio/jsonwebtoken/JwtBuilder;
.end method

.method public abstract setHeaderParams(Ljava/util/Map;)Lio/jsonwebtoken/JwtBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lio/jsonwebtoken/JwtBuilder;"
        }
    .end annotation
.end method

.method public abstract setId(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;
.end method

.method public abstract synthetic setId(Ljava/lang/String;)Loh/b;
.end method

.method public abstract setIssuedAt(Ljava/util/Date;)Lio/jsonwebtoken/JwtBuilder;
.end method

.method public abstract synthetic setIssuedAt(Ljava/util/Date;)Loh/b;
.end method

.method public abstract setIssuer(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;
.end method

.method public abstract synthetic setIssuer(Ljava/lang/String;)Loh/b;
.end method

.method public abstract setNotBefore(Ljava/util/Date;)Lio/jsonwebtoken/JwtBuilder;
.end method

.method public abstract synthetic setNotBefore(Ljava/util/Date;)Loh/b;
.end method

.method public abstract setPayload(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;
.end method

.method public abstract setSubject(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;
.end method

.method public abstract synthetic setSubject(Ljava/lang/String;)Loh/b;
.end method

.method public abstract signWith(Ljava/security/Key;)Lio/jsonwebtoken/JwtBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lwh/a;
        }
    .end annotation
.end method

.method public abstract signWith(Ljava/security/Key;Loh/h;)Lio/jsonwebtoken/JwtBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lwh/a;
        }
    .end annotation
.end method

.method public abstract signWith(Loh/h;Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lwh/a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract signWith(Loh/h;Ljava/security/Key;)Lio/jsonwebtoken/JwtBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lwh/a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract signWith(Loh/h;[B)Lio/jsonwebtoken/JwtBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lwh/a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method
