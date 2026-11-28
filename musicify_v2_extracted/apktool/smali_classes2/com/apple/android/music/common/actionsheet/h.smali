.class public final Lcom/apple/android/music/common/actionsheet/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/h;->a:Lcom/apple/android/music/common/actionsheet/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/h;->a:Lcom/apple/android/music/common/actionsheet/e;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$b;->AddToPlaylistBehaviorAddToPlaylistOnly:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 7
    .line 8
    invoke-static {p0, p1}, Lcom/apple/android/music/common/actionsheet/e;->w0(Lcom/apple/android/music/common/actionsheet/e;Lcom/apple/android/medialibrary/library/MediaLibrary$b;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Lcom/apple/android/music/common/r;->P(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
