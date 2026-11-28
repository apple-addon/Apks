.class public final synthetic Lcom/apple/android/music/listennow/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;

.field public final synthetic b:Lq8/Oe;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;Lq8/Oe;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/C;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/C;->b:Lq8/Oe;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/listennow/C;->b:Lq8/Oe;

    .line 2
    .line 3
    iget-object v1, v0, Lq8/Oe;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/widget/TextView;->getLineCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/listennow/C;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;

    .line 14
    .line 15
    iput-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->b:Ljava/lang/Integer;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->a:Ljava/lang/Integer;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->a(Lq8/Oe;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
