.class final Lcom/sun/jersey/api/uri/UriPattern$EmptyStringMatchResult;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/regex/MatchResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/uri/UriPattern;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "EmptyStringMatchResult"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/sun/jersey/api/uri/UriPattern$1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriPattern$EmptyStringMatchResult;-><init>()V

    return-void
.end method


# virtual methods
.method public end()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public end(I)I
    .locals 0

    if-nez p1, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/sun/jersey/api/uri/UriPattern$EmptyStringMatchResult;->end()I

    move-result p1

    return p1

    .line 3
    :cond_0
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p1
.end method

.method public group()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    return-object v0
.end method

.method public group(I)Ljava/lang/String;
    .locals 0

    if-nez p1, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/sun/jersey/api/uri/UriPattern$EmptyStringMatchResult;->group()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p1
.end method

.method public groupCount()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public start()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public start(I)I
    .locals 0

    if-nez p1, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/sun/jersey/api/uri/UriPattern$EmptyStringMatchResult;->start()I

    move-result p1

    return p1

    .line 3
    :cond_0
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p1
.end method
