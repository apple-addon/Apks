.class public final synthetic LI3/i0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/h$a;

.field public final synthetic b:Landroid/util/Pair;

.field public final synthetic c:LR3/t;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/h$a;Landroid/util/Pair;LR3/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/i0;->a:Landroidx/media3/exoplayer/h$a;

    .line 5
    .line 6
    iput-object p2, p0, LI3/i0;->b:Landroid/util/Pair;

    .line 7
    .line 8
    iput-object p3, p0, LI3/i0;->c:LR3/t;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LI3/i0;->a:Landroidx/media3/exoplayer/h$a;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 4
    .line 5
    iget-object v0, v0, Landroidx/media3/exoplayer/h;->h:LJ3/a;

    .line 6
    .line 7
    iget-object v1, p0, LI3/i0;->b:Landroid/util/Pair;

    .line 8
    .line 9
    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, LR3/v$b;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, LI3/i0;->c:LR3/t;

    .line 25
    .line 26
    invoke-interface {v0, v2, v1, p0}, LR3/z;->j(ILR3/v$b;LR3/t;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
