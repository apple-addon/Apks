.class public LO9/g;
.super LO9/o;
.source "SourceFile"

# interfaces
.implements LN9/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "LN9/j<",
        "TT;>;>",
        "LO9/o;",
        "LN9/j<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LO9/o;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, LO9/o;-><init>(Ljava/util/Map;)V

    return-void
.end method


# virtual methods
.method public C()Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "zip"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO9/o;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LR9/h;->C(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const-string v0, "calg"

    .line 14
    .line 15
    invoke-virtual {p0, v0}, LO9/o;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_0
    return-object v0
.end method

.method public H2(Ljava/lang/String;)LN9/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 1
    const-string v0, "typ"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LO9/o;->B(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public e3(Ljava/lang/String;)LN9/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 1
    const-string v0, "zip"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LO9/o;->B(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public getContentType()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "cty"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO9/o;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "typ"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO9/o;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public setContentType(Ljava/lang/String;)LN9/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 1
    const-string v0, "cty"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LO9/o;->B(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
