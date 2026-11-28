.class public final synthetic Lcom/apple/android/music/listennow/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/listennow/k;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/listennow/k;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/listennow/k;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/listennow/k;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/listennow/k;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/google/android/exoplayer2/video/VideoRendererEventListener$EventDispatcher;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/listennow/k;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Landroid/view/Surface;

    .line 13
    .line 14
    invoke-static {v0, p0}, Lcom/google/android/exoplayer2/video/VideoRendererEventListener$EventDispatcher;->c(Lcom/google/android/exoplayer2/video/VideoRendererEventListener$EventDispatcher;Landroid/view/Surface;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/listennow/k;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lq8/Me;

    .line 21
    .line 22
    iget-object v1, v0, Lq8/Me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/widget/TextView;->getLineCount()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object p0, p0, Lcom/apple/android/music/listennow/k;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;

    .line 35
    .line 36
    iput-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->b:Ljava/lang/Integer;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->a:Ljava/lang/Integer;

    .line 39
    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->a(Lq8/Me;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
