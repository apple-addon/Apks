.class public final Lcom/apple/android/music/player/fragment/n;
.super LN4/m$a;
.source "MusicApp"


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Landroidx/mediarouter/app/c;

.field public final synthetic c:Lcom/apple/android/music/player/fragment/m;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/m;Landroid/content/Context;Landroidx/mediarouter/app/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/n;->c:Lcom/apple/android/music/player/fragment/m;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/n;->a:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/n;->b:Landroidx/mediarouter/app/c;

    .line 6
    .line 7
    invoke-direct {p0}, LN4/m$a;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onProviderChanged(LN4/m;LN4/m$f;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, LN4/m$a;->onProviderChanged(LN4/m;LN4/m$f;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/n;->c:Lcom/apple/android/music/player/fragment/m;

    .line 5
    .line 6
    iget-object p2, p1, Lcom/apple/android/music/player/fragment/m;->d:LN4/m;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/n;->a:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {v0}, Lce/b;->e(Landroid/content/Context;)Lce/b;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lce/b;->b()LN4/l;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-static {v0, p2}, LN4/m;->i(LN4/l;I)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v1, 0x4

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-boolean p1, p1, Lcom/apple/android/music/player/fragment/m;->M:Z

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    :cond_0
    move p2, v1

    .line 34
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/n;->b:Landroidx/mediarouter/app/c;

    .line 35
    .line 36
    invoke-virtual {p0, p2}, Landroidx/mediarouter/app/c;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
