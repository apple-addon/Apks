.class public final synthetic Lcom/apple/android/music/listennow/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/h;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/h;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 2
    .line 3
    check-cast p1, Ljava/util/NavigableSet;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->q(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/util/NavigableSet;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
