.class public final synthetic LI3/q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/h$a;

.field public final synthetic b:Landroid/util/Pair;

.field public final synthetic c:LR3/q;

.field public final synthetic d:LR3/t;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/h$a;Landroid/util/Pair;LR3/q;LR3/t;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/q0;->a:Landroidx/media3/exoplayer/h$a;

    .line 5
    .line 6
    iput-object p2, p0, LI3/q0;->b:Landroid/util/Pair;

    .line 7
    .line 8
    iput-object p3, p0, LI3/q0;->c:LR3/q;

    .line 9
    .line 10
    iput-object p4, p0, LI3/q0;->d:LR3/t;

    .line 11
    .line 12
    iput p5, p0, LI3/q0;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LI3/q0;->a:Landroidx/media3/exoplayer/h$a;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 4
    .line 5
    iget-object v1, v0, Landroidx/media3/exoplayer/h;->h:LJ3/a;

    .line 6
    .line 7
    iget-object v0, p0, LI3/q0;->b:Landroid/util/Pair;

    .line 8
    .line 9
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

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
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 18
    .line 19
    move-object v3, v0

    .line 20
    check-cast v3, LR3/v$b;

    .line 21
    .line 22
    iget-object v4, p0, LI3/q0;->c:LR3/q;

    .line 23
    .line 24
    iget-object v5, p0, LI3/q0;->d:LR3/t;

    .line 25
    .line 26
    iget v6, p0, LI3/q0;->e:I

    .line 27
    .line 28
    invoke-interface/range {v1 .. v6}, LR3/z;->y(ILR3/v$b;LR3/q;LR3/t;I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
