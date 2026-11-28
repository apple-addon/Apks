.class Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/header/reader/CookiesParser;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "MutableCookie"
.end annotation


# instance fields
.field domain:Ljava/lang/String;

.field name:Ljava/lang/String;

.field path:Ljava/lang/String;

.field value:Ljava/lang/String;

.field version:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->version:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->path:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->domain:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p1, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->name:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p2, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->value:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public getImmutableCookie()Ljavax/ws/rs/core/Cookie;
    .locals 7

    .line 1
    new-instance v6, Ljavax/ws/rs/core/Cookie;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->name:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->value:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->path:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->domain:Ljava/lang/String;

    .line 10
    .line 11
    iget v5, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->version:I

    .line 12
    .line 13
    move-object v0, v6

    .line 14
    invoke-direct/range {v0 .. v5}, Ljavax/ws/rs/core/Cookie;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 15
    .line 16
    .line 17
    return-object v6
.end method
