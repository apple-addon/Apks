.class public final synthetic LAk/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LAk/k;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LAk/k;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LAk/k;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LAk/k;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, LAk/k;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LAk/k;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lo6/e;

    .line 9
    .line 10
    iget-object v1, p0, LAk/k;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/util/List;

    .line 13
    .line 14
    iget-object p0, p0, LAk/k;->d:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Ljava/util/ArrayList;

    .line 17
    .line 18
    const-string v2, "this$0"

    .line 19
    .line 20
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    monitor-enter v0

    .line 24
    :try_start_0
    iget-object v2, v0, Lo6/e;->g:Lo6/c;

    .line 25
    .line 26
    invoke-virtual {v2}, Landroidx/paging/a;->a()Landroidx/paging/T;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-ne v2, v1, :cond_0

    .line 31
    .line 32
    iget-object v1, v0, Lo6/e;->d:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 35
    .line 36
    .line 37
    iget-object v1, v0, Lo6/e;->d:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    :goto_0
    monitor-exit v0

    .line 46
    return-void

    .line 47
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    throw p0

    .line 49
    :pswitch_0
    iget-object v0, p0, LAk/k;->b:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;

    .line 52
    .line 53
    iget-object v1, p0, LAk/k;->c:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v1, Lcom/google/android/exoplayer2/source/MediaSourceEventListener;

    .line 56
    .line 57
    iget-object p0, p0, LAk/k;->d:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p0, Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 60
    .line 61
    invoke-static {v0, v1, p0}, Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;->e(Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;Lcom/google/android/exoplayer2/source/MediaSourceEventListener;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :pswitch_1
    iget-object v0, p0, LAk/k;->b:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, LAk/l$a$a;

    .line 68
    .line 69
    iget-object v0, v0, LAk/l$a$a;->b:LAk/l$a;

    .line 70
    .line 71
    iget-object v1, p0, LAk/k;->c:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v1, LAk/f;

    .line 74
    .line 75
    iget-object p0, p0, LAk/k;->d:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p0, Ljava/lang/Throwable;

    .line 78
    .line 79
    invoke-interface {v1, v0, p0}, LAk/f;->c(LAk/d;Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
