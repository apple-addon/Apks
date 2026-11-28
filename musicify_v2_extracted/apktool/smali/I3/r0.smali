.class public final synthetic LI3/r0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/io/IOException;

.field public final synthetic c:Z

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/io/IOException;ZI)V
    .locals 0

    .line 1
    iput p7, p0, LI3/r0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI3/r0;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LI3/r0;->e:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LI3/r0;->f:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, LI3/r0;->g:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p5, p0, LI3/r0;->b:Ljava/io/IOException;

    .line 12
    .line 13
    iput-boolean p6, p0, LI3/r0;->c:Z

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, LI3/r0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI3/r0;->d:Ljava/lang/Object;

    .line 7
    .line 8
    move-object v1, v0

    .line 9
    check-cast v1, Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;

    .line 10
    .line 11
    iget-object v0, p0, LI3/r0;->f:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v3, v0

    .line 14
    check-cast v3, Lcom/google/android/exoplayer2/source/MediaSourceEventListener$LoadEventInfo;

    .line 15
    .line 16
    iget-object v0, p0, LI3/r0;->g:Ljava/lang/Object;

    .line 17
    .line 18
    move-object v4, v0

    .line 19
    check-cast v4, Lcom/google/android/exoplayer2/source/MediaSourceEventListener$MediaLoadData;

    .line 20
    .line 21
    iget-object v0, p0, LI3/r0;->e:Ljava/lang/Object;

    .line 22
    .line 23
    move-object v2, v0

    .line 24
    check-cast v2, Lcom/google/android/exoplayer2/source/MediaSourceEventListener;

    .line 25
    .line 26
    iget-object v5, p0, LI3/r0;->b:Ljava/io/IOException;

    .line 27
    .line 28
    iget-boolean v6, p0, LI3/r0;->c:Z

    .line 29
    .line 30
    invoke-static/range {v1 .. v6}, Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;->i(Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;Lcom/google/android/exoplayer2/source/MediaSourceEventListener;Lcom/google/android/exoplayer2/source/MediaSourceEventListener$LoadEventInfo;Lcom/google/android/exoplayer2/source/MediaSourceEventListener$MediaLoadData;Ljava/io/IOException;Z)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_0
    iget-object v0, p0, LI3/r0;->d:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Landroidx/media3/exoplayer/h$a;

    .line 37
    .line 38
    iget-object v0, v0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 39
    .line 40
    iget-object v1, v0, Landroidx/media3/exoplayer/h;->h:LJ3/a;

    .line 41
    .line 42
    iget-object v0, p0, LI3/r0;->e:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Landroid/util/Pair;

    .line 45
    .line 46
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v2, Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 55
    .line 56
    move-object v3, v0

    .line 57
    check-cast v3, LR3/v$b;

    .line 58
    .line 59
    iget-object v0, p0, LI3/r0;->f:Ljava/lang/Object;

    .line 60
    .line 61
    move-object v4, v0

    .line 62
    check-cast v4, LR3/q;

    .line 63
    .line 64
    iget-object v0, p0, LI3/r0;->g:Ljava/lang/Object;

    .line 65
    .line 66
    move-object v5, v0

    .line 67
    check-cast v5, LR3/t;

    .line 68
    .line 69
    iget-object v6, p0, LI3/r0;->b:Ljava/io/IOException;

    .line 70
    .line 71
    iget-boolean v7, p0, LI3/r0;->c:Z

    .line 72
    .line 73
    invoke-interface/range {v1 .. v7}, LR3/z;->u(ILR3/v$b;LR3/q;LR3/t;Ljava/io/IOException;Z)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
