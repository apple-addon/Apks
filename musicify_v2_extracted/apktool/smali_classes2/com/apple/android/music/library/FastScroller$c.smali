.class public final Lcom/apple/android/music/library/FastScroller$c;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/FastScroller;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/FastScroller;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/FastScroller;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/FastScroller$c;->a:Lcom/apple/android/music/library/FastScroller;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onScroll(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/FastScroller$c;->a:Lcom/apple/android/music/library/FastScroller;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-static {p0, p1}, Lcom/apple/android/music/library/FastScroller;->a(Lcom/apple/android/music/library/FastScroller;F)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {p0, p1}, Lcom/apple/android/music/library/FastScroller;->b(Lcom/apple/android/music/library/FastScroller;F)V

    .line 18
    .line 19
    .line 20
    invoke-static {p0}, Lcom/apple/android/music/library/FastScroller;->c(Lcom/apple/android/music/library/FastScroller;)V

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0
.end method
