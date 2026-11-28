.class public final LI/j0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI/A;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LI/A<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0}, LI/j0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, LI/j0;->a:I

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(LI/S0;)LI/j1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI/j0;->a(LI/S0;)LI/n1;

    move-result-object p0

    return-object p0
.end method

.method public final a(LI/S0;)LI/n1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "LI/s;",
            ">(",
            "LI/S0<",
            "TT;TV;>;)",
            "LI/n1<",
            "TV;>;"
        }
    .end annotation

    .line 2
    new-instance p1, LI/v1;

    iget p0, p0, LI/j0;->a:I

    invoke-direct {p1, p0}, LI/v1;-><init>(I)V

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LI/j0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LI/j0;

    .line 6
    .line 7
    iget p1, p1, LI/j0;->a:I

    .line 8
    .line 9
    iget p0, p0, LI/j0;->a:I

    .line 10
    .line 11
    if-ne p1, p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget p0, p0, LI/j0;->a:I

    .line 2
    .line 3
    return p0
.end method
