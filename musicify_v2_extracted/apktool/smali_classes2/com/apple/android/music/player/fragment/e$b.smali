.class public final Lcom/apple/android/music/player/fragment/e$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/e;->r1(Landroid/os/Message;)Landroid/util/SparseArray;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/e$b;->a:Lcom/apple/android/music/player/fragment/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/e$b;->a:Lcom/apple/android/music/player/fragment/e;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->S1()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/high16 v1, 0x3f800000    # 1.0f

    .line 12
    .line 13
    cmpl-float v0, v0, v1

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    new-array v0, v0, [I

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/player/fragment/e;->N1(I[I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
