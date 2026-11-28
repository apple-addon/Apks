.class public final LJ4/z;
.super LK4/d$c;
.source "MusicApp"


# instance fields
.field public final synthetic a:LZf/v;


# direct methods
.method public constructor <init>(LJ4/A;LJ4/r4;Landroid/os/Bundle;LZf/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, LJ4/z;->a:LZf/v;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroid/os/Bundle;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, LJ4/v4;

    .line 10
    .line 11
    const/4 p2, -0x1

    .line 12
    invoke-direct {p1, p2, v0}, LJ4/v4;-><init>(ILandroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, LJ4/z;->a:LZf/v;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, LZf/b;->l(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method
