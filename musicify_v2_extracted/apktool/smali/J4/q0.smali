.class public final synthetic LJ4/q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;


# instance fields
.field public final synthetic a:LJ4/e1;

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(LJ4/e1;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/q0;->a:LJ4/e1;

    .line 5
    .line 6
    iput p2, p0, LJ4/q0;->b:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final e(LJ4/r;I)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/q0;->a:LJ4/e1;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ4/e1;->x0()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x6

    .line 8
    iget-object v0, v0, LJ4/e1;->c:LJ4/z1;

    .line 9
    .line 10
    if-lt v1, v2, :cond_0

    .line 11
    .line 12
    invoke-interface {p1, v0, p2}, LJ4/r;->b3(LJ4/q;I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget p0, p0, LJ4/q0;->b:F

    .line 17
    .line 18
    invoke-interface {p1, v0, p2, p0}, LJ4/r;->y2(LJ4/q;IF)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
