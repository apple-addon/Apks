.class public final synthetic LJ4/B0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;


# instance fields
.field public final synthetic a:LJ4/e1;

.field public final synthetic b:Lz3/f;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(LJ4/e1;Lz3/f;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/B0;->a:LJ4/e1;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/B0;->b:Lz3/f;

    .line 7
    .line 8
    iput-boolean p3, p0, LJ4/B0;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final e(LJ4/r;I)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/B0;->a:LJ4/e1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/B0;->b:Lz3/f;

    .line 7
    .line 8
    invoke-virtual {v1}, Lz3/f;->d()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v0, v0, LJ4/e1;->c:LJ4/z1;

    .line 13
    .line 14
    iget-boolean p0, p0, LJ4/B0;->c:Z

    .line 15
    .line 16
    invoke-interface {p1, v0, p2, v1, p0}, LJ4/r;->u1(LJ4/q;ILandroid/os/Bundle;Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
