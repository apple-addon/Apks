.class public final Lׅ/eq0;
.super Lׅ/dq0;
.source "_"


# instance fields
.field public final synthetic P:Lׅ/kq0;


# direct methods
.method public constructor <init>(Lׅ/kq0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/eq0;->P:Lׅ/kq0;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lׅ/dq0;-><init>(Lׅ/kq0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final Н()Lׅ/ms0;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/eq0;->P:Lׅ/kq0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/kq0;->K:Lׅ/xp0;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/kq0;->X:Lׅ/xp0;

    .line 8
    .line 9
    if-ne v1, v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lׅ/ms0;

    .line 12
    .line 13
    iget-object v1, p0, Lׅ/p01;->X:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Lׅ/zp0;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/service/media/MediaBrowserService;->getCurrentBrowserInfo()Landroid/media/session/MediaSessionManager$RemoteUserInfo;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-direct {v0, v1}, Lׅ/ms0;-><init>(Landroid/media/session/MediaSessionManager$RemoteUserInfo;)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    iget-object v0, v1, Lׅ/xp0;->A:Lׅ/ms0;

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v1, "This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v0
.end method
