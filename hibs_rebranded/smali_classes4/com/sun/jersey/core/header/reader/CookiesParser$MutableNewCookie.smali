.class Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/header/reader/CookiesParser;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "MutableNewCookie"
.end annotation


# instance fields
.field comment:Ljava/lang/String;

.field domain:Ljava/lang/String;

.field maxAge:I

.field name:Ljava/lang/String;

.field path:Ljava/lang/String;

.field secure:Z

.field value:Ljava/lang/String;

.field version:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->path:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->domain:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    iput v1, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->version:I

    .line 11
    .line 12
    iput-object v0, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->comment:Ljava/lang/String;

    .line 13
    .line 14
    const/4 v0, -0x1

    .line 15
    iput v0, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->maxAge:I

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->secure:Z

    .line 19
    .line 20
    iput-object p1, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->name:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p2, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->value:Ljava/lang/String;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public getImmutableNewCookie()Ljavax/ws/rs/core/NewCookie;
    .locals 10

    .line 1
    new-instance v9, Ljavax/ws/rs/core/NewCookie;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->name:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->value:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->path:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->domain:Ljava/lang/String;

    .line 10
    .line 11
    iget v5, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->version:I

    .line 12
    .line 13
    iget-object v6, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->comment:Ljava/lang/String;

    .line 14
    .line 15
    iget v7, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->maxAge:I

    .line 16
    .line 17
    iget-boolean v8, p0, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->secure:Z

    .line 18
    .line 19
    move-object v0, v9

    .line 20
    invoke-direct/range {v0 .. v8}, Ljavax/ws/rs/core/NewCookie;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IZ)V

    .line 21
    .line 22
    .line 23
    return-object v9
.end method
