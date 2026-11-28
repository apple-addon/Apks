.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$c0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->cardNeedsVideoPreparation(Ljava/lang/String;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;


# direct methods
.method public constructor <init>(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$c0;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$c0;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMEpoxyVisRegistry$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Lc8/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lc8/c;->a()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
