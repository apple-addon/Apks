.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->cardNeedsVideoPreparation(Ljava/lang/String;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/TextureView$SurfaceTextureListener;

.field public final synthetic b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;


# direct methods
.method public constructor <init>(Landroid/view/TextureView$SurfaceTextureListener;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$b0;->a:Landroid/view/TextureView$SurfaceTextureListener;

    .line 5
    .line 6
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$b0;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$b0;->a:Landroid/view/TextureView$SurfaceTextureListener;

    .line 8
    .line 9
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$b0;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMEpoxyVisRegistry$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Lc8/c;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Lc8/c;->a()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
