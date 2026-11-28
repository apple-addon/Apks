.class public Le6/x$r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le6/x;->A(Landroid/content/Context;LP6/A;Lcom/auraudio/music/online/onlinesource/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;

.field public final synthetic e:LP6/A;


# direct methods
.method public constructor <init>(Landroid/widget/EditText;Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Le6/x$r;->a:Landroid/widget/EditText;

    .line 2
    .line 3
    iput-object p2, p0, Le6/x$r;->b:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Le6/x$r;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Le6/x$r;->d:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;

    .line 8
    .line 9
    iput-object p5, p0, Le6/x$r;->e:LP6/A;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Le6/x$r;->a:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Le6/x$r;->b:Landroid/content/Context;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const v1, 0x7f130338

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    iget-object v0, p0, Le6/x$r;->c:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    iget-object v0, p0, Le6/x$r;->b:Landroid/content/Context;

    .line 43
    .line 44
    invoke-static {v0}, Le6/x;->a0(Landroid/content/Context;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getInstance()Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-object v1, p0, Le6/x$r;->d:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;

    .line 52
    .line 53
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getContentId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    new-instance v2, Le6/x$r$a;

    .line 58
    .line 59
    invoke-direct {v2, p0}, Le6/x$r$a;-><init>(Le6/x$r;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->updatePlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    iget-object p1, p0, Le6/x$r;->e:LP6/A;

    .line 66
    .line 67
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 68
    .line 69
    .line 70
    return-void
.end method
