.class public LN9/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LN9/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LN9/r<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LN9/o;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN9/o<",
            "LN9/j;",
            "LN9/b;",
            ">;)TT;"
        }
    .end annotation

    .line 1
    new-instance p1, LN9/D;

    .line 2
    .line 3
    const-string v0, "Unsigned Claims JWTs are not supported."

    .line 4
    .line 5
    invoke-direct {p1, v0}, LN9/D;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public b(LN9/o;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN9/o<",
            "LN9/j;",
            "Ljava/lang/String;",
            ">;)TT;"
        }
    .end annotation

    .line 1
    new-instance p1, LN9/D;

    .line 2
    .line 3
    const-string v0, "Unsigned plaintext JWTs are not supported."

    .line 4
    .line 5
    invoke-direct {p1, v0}, LN9/D;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public c(LN9/m;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN9/m<",
            "LN9/b;",
            ">;)TT;"
        }
    .end annotation

    .line 1
    new-instance p1, LN9/D;

    .line 2
    .line 3
    const-string v0, "Signed Claims JWSs are not supported."

    .line 4
    .line 5
    invoke-direct {p1, v0}, LN9/D;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public d(LN9/m;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN9/m<",
            "Ljava/lang/String;",
            ">;)TT;"
        }
    .end annotation

    .line 1
    new-instance p1, LN9/D;

    .line 2
    .line 3
    const-string v0, "Signed plaintext JWSs are not supported."

    .line 4
    .line 5
    invoke-direct {p1, v0}, LN9/D;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method
