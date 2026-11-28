.class public Lx8/j$d;
.super Lx8/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx8/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lx8/j<",
        "Lx8/f;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lx8/j;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic g(I)[Lx8/i;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lx8/j$d;->k(I)[Lx8/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic h()Lx8/i;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lx8/j$d;->l()Lx8/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k(I)[Lx8/f;
    .locals 0

    .line 1
    new-array p1, p1, [Lx8/f;

    .line 2
    .line 3
    return-object p1
.end method

.method public l()Lx8/f;
    .locals 1

    .line 1
    new-instance v0, Lx8/f;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/f;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
