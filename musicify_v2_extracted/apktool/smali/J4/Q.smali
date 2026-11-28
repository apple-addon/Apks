.class public final synthetic LJ4/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;


# instance fields
.field public final synthetic a:LJ4/e1;

.field public final synthetic b:Lz3/y;


# direct methods
.method public synthetic constructor <init>(LJ4/e1;Lz3/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/Q;->a:LJ4/e1;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/Q;->b:Lz3/y;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final e(LJ4/r;I)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/Q;->a:LJ4/e1;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ4/e1;->x0()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object p0, p0, LJ4/Q;->b:Lz3/y;

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lz3/y;->c(I)Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object v0, v0, LJ4/e1;->c:LJ4/z1;

    .line 14
    .line 15
    invoke-interface {p1, v0, p2, p0}, LJ4/r;->i0(LJ4/q;ILandroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
