.class public final Lcom/apple/android/music/library/fragments/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/Y;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/Y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/X;->a:Lcom/apple/android/music/library/fragments/Y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/X;->a:Lcom/apple/android/music/library/fragments/Y;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->UserInitiatedPoll:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 16
    .line 17
    new-instance v2, LA6/i;

    .line 18
    .line 19
    const/4 v3, 0x4

    .line 20
    invoke-direct {v2, p0, v3}, LA6/i;-><init>(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    new-instance v3, LA6/j;

    .line 24
    .line 25
    invoke-direct {v3, p0}, LA6/j;-><init>(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1, v2, v3}, Lcom/apple/android/music/AppleMusicApplication;->l(Lcom/apple/android/medialibrary/library/MediaLibrary$g;LDh/e;LDh/e;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget-object p0, v0, Lcom/apple/android/music/library/fragments/Y;->L:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-virtual {p0, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
