.class public final Lcom/apple/android/music/player/fragment/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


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
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/b;->a:Lcom/apple/android/music/player/fragment/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/b;->a:Lcom/apple/android/music/player/fragment/e;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->S1()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    new-array v0, p1, [I

    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/player/fragment/e;->N1(I[I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->a2()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
