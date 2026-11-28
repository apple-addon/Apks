.class public final Lcom/apple/android/music/library/FastScroller$d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/FastScroller$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/FastScroller$d;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/FastScroller$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/FastScroller$d$a;->a:Lcom/apple/android/music/library/FastScroller$d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/FastScroller$d$a;->a:Lcom/apple/android/music/library/FastScroller$d;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/library/FastScroller$d;->d:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-virtual {v1, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, v0, Lcom/apple/android/music/library/FastScroller$d;->b:Lcom/apple/android/music/library/FastScroller;

    .line 9
    .line 10
    const/16 v0, 0x8

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
