.class public final synthetic LJ4/F1;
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
    iput p4, p0, LJ4/F1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/F1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LJ4/F1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LJ4/F1;->d:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget v0, p0, LJ4/F1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/F1;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;

    .line 9
    .line 10
    iget-object v1, p0, LJ4/F1;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lcom/google/android/exoplayer2/source/MediaSourceEventListener;

    .line 13
    .line 14
    iget-object p0, p0, LJ4/F1;->d:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/google/android/exoplayer2/source/MediaSourceEventListener$MediaLoadData;

    .line 17
    .line 18
    invoke-static {v0, v1, p0}, Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;->c(Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;Lcom/google/android/exoplayer2/source/MediaSourceEventListener;Lcom/google/android/exoplayer2/source/MediaSourceEventListener$MediaLoadData;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, LJ4/F1;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, LZf/q;

    .line 25
    .line 26
    :try_start_0
    invoke-static {v0}, LZf/m;->i1(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/graphics/Bitmap;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception v0

    .line 34
    const-string v1, "failed to get bitmap"

    .line 35
    .line 36
    invoke-static {v1, v0}, LC3/x;->c(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    :goto_0
    iget-object v1, p0, LJ4/F1;->d:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v1, Lz3/w;

    .line 43
    .line 44
    invoke-static {v1, v0}, LJ4/t;->a(Lz3/w;Landroid/graphics/Bitmap;)LK4/d$h;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object p0, p0, LJ4/F1;->c:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p0, LZf/v;

    .line 51
    .line 52
    invoke-virtual {p0, v0}, LZf/b;->l(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
