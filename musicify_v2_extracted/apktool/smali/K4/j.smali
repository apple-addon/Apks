.class public final LK4/j;
.super LK4/g$g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK4/g$g<",
        "Landroid/os/Bundle;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic f:Ld/b;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ld/b;)V
    .locals 0

    .line 1
    iput-object p2, p0, LK4/j;->f:Ld/b;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LK4/g$g;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 2

    .line 1
    iget-object p0, p0, LK4/j;->f:Ld/b;

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-virtual {p0, v0, v1}, Ld/b;->b(ILandroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final d(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Landroid/os/Bundle;

    .line 2
    .line 3
    iget-object p0, p0, LK4/j;->f:Ld/b;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0, p1}, Ld/b;->b(ILandroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
