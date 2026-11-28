.class public LO9/i;
.super LO9/g;
.source "SourceFile"

# interfaces
.implements LN9/n;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LO9/g;-><init>()V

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
    invoke-direct {p0, p1}, LO9/g;-><init>(Ljava/util/Map;)V

    return-void
.end method


# virtual methods
.method public getAlgorithm()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "alg"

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

.method public i0(Ljava/lang/String;)LN9/n;
    .locals 1

    .line 1
    const-string v0, "alg"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LO9/o;->B(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public i3(Ljava/lang/String;)LN9/n;
    .locals 1

    .line 1
    const-string v0, "kid"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LO9/o;->B(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public y0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "kid"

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
