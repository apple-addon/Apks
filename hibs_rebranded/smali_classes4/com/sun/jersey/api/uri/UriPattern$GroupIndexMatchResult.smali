.class final Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/regex/MatchResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/uri/UriPattern;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "GroupIndexMatchResult"
.end annotation


# instance fields
.field private final r:Ljava/util/regex/MatchResult;

.field final synthetic this$0:Lcom/sun/jersey/api/uri/UriPattern;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/uri/UriPattern;Ljava/util/regex/MatchResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->this$0:Lcom/sun/jersey/api/uri/UriPattern;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->r:Ljava/util/regex/MatchResult;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public end()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->r:Ljava/util/regex/MatchResult;

    invoke-interface {v0}, Ljava/util/regex/MatchResult;->end()I

    move-result v0

    return v0
.end method

.method public end(I)I
    .locals 2

    .line 2
    invoke-virtual {p0}, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->groupCount()I

    move-result v0

    if-gt p1, v0, :cond_1

    if-lez p1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->r:Ljava/util/regex/MatchResult;

    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->this$0:Lcom/sun/jersey/api/uri/UriPattern;

    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriPattern;->access$100(Lcom/sun/jersey/api/uri/UriPattern;)[I

    move-result-object v1

    add-int/lit8 p1, p1, -0x1

    aget p1, v1, p1

    invoke-interface {v0, p1}, Ljava/util/regex/MatchResult;->end(I)I

    move-result p1

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->r:Ljava/util/regex/MatchResult;

    invoke-interface {p1}, Ljava/util/regex/MatchResult;->end()I

    move-result p1

    :goto_0
    return p1

    .line 4
    :cond_1
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p1
.end method

.method public group()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->r:Ljava/util/regex/MatchResult;

    invoke-interface {v0}, Ljava/util/regex/MatchResult;->group()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public group(I)Ljava/lang/String;
    .locals 2

    .line 2
    invoke-virtual {p0}, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->groupCount()I

    move-result v0

    if-gt p1, v0, :cond_1

    if-lez p1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->r:Ljava/util/regex/MatchResult;

    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->this$0:Lcom/sun/jersey/api/uri/UriPattern;

    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriPattern;->access$100(Lcom/sun/jersey/api/uri/UriPattern;)[I

    move-result-object v1

    add-int/lit8 p1, p1, -0x1

    aget p1, v1, p1

    invoke-interface {v0, p1}, Ljava/util/regex/MatchResult;->group(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->r:Ljava/util/regex/MatchResult;

    invoke-interface {p1}, Ljava/util/regex/MatchResult;->group()Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1

    .line 4
    :cond_1
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p1
.end method

.method public groupCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->this$0:Lcom/sun/jersey/api/uri/UriPattern;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/sun/jersey/api/uri/UriPattern;->access$100(Lcom/sun/jersey/api/uri/UriPattern;)[I

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    array-length v0, v0

    .line 8
    add-int/lit8 v0, v0, -0x1

    .line 9
    .line 10
    return v0
.end method

.method public start()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->r:Ljava/util/regex/MatchResult;

    invoke-interface {v0}, Ljava/util/regex/MatchResult;->start()I

    move-result v0

    return v0
.end method

.method public start(I)I
    .locals 2

    .line 2
    invoke-virtual {p0}, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->groupCount()I

    move-result v0

    if-gt p1, v0, :cond_1

    if-lez p1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->r:Ljava/util/regex/MatchResult;

    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->this$0:Lcom/sun/jersey/api/uri/UriPattern;

    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriPattern;->access$100(Lcom/sun/jersey/api/uri/UriPattern;)[I

    move-result-object v1

    add-int/lit8 p1, p1, -0x1

    aget p1, v1, p1

    invoke-interface {v0, p1}, Ljava/util/regex/MatchResult;->start(I)I

    move-result p1

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;->r:Ljava/util/regex/MatchResult;

    invoke-interface {p1}, Ljava/util/regex/MatchResult;->start()I

    move-result p1

    :goto_0
    return p1

    .line 4
    :cond_1
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p1
.end method
