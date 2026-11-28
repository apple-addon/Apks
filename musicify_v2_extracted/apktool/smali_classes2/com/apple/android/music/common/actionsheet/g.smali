.class public final Lcom/apple/android/music/common/actionsheet/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Lcom/apple/android/music/common/actionsheet/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/e;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/g;->b:Lcom/apple/android/music/common/actionsheet/e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/g;->a:Landroid/view/View;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/g;->b:Lcom/apple/android/music/common/actionsheet/e;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$b;->AddToPlaylistBehaviorAddToPlaylistOnly:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/apple/android/music/common/actionsheet/e;->w0(Lcom/apple/android/music/common/actionsheet/e;Lcom/apple/android/medialibrary/library/MediaLibrary$b;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/g;->a:Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/actionsheet/e;->z0(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {p0}, Lcom/apple/android/music/common/r;->P(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
