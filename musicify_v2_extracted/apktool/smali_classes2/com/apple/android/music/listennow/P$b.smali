.class public final Lcom/apple/android/music/listennow/P$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/P;->a(Lcom/airbnb/epoxy/o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowRoomFragment;

.field public final synthetic b:J


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowRoomFragment;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/P$b;->a:Lcom/apple/android/music/listennow/ListenNowRoomFragment;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/android/music/listennow/P$b;->b:J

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
    iget-object p1, p0, Lcom/apple/android/music/listennow/P$b;->a:Lcom/apple/android/music/listennow/ListenNowRoomFragment;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    new-instance p3, Lcom/apple/android/music/listennow/P$a;

    .line 11
    .line 12
    invoke-direct {p3, p1}, Lcom/apple/android/music/listennow/P$a;-><init>(Lcom/apple/android/music/listennow/ListenNowRoomFragment;)V

    .line 13
    .line 14
    .line 15
    iget-wide p0, p0, Lcom/apple/android/music/listennow/P$b;->b:J

    .line 16
    .line 17
    invoke-virtual {p2, p3, p0, p1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method
