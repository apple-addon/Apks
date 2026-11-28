.class public final LJ4/j4;
.super Lk2/o;
.source "MusicApp"


# instance fields
.field public final b:LJ4/q2;

.field public c:[I


# direct methods
.method public constructor <init>(LJ4/q2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/j4;->b:LJ4/q2;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Lk2/p;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/app/Notification$MediaStyle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/app/Notification$MediaStyle;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/j4;->b:LJ4/q2;

    .line 7
    .line 8
    iget-object v2, v1, LJ4/q2;->a:LJ4/G2;

    .line 9
    .line 10
    invoke-virtual {v2}, LJ4/G2;->j()Landroid/media/session/MediaSession$Token;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v0, v2}, Landroid/app/Notification$MediaStyle;->setMediaSession(Landroid/media/session/MediaSession$Token;)Landroid/app/Notification$MediaStyle;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object p0, p0, LJ4/j4;->c:[I

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Landroid/app/Notification$MediaStyle;->setShowActionsInCompactView([I)Landroid/app/Notification$MediaStyle;

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object p0, p1, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroid/app/Notification$Builder;->setStyle(Landroid/app/Notification$Style;)Landroid/app/Notification$Builder;

    .line 28
    .line 29
    .line 30
    new-instance p1, Landroid/os/Bundle;

    .line 31
    .line 32
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 33
    .line 34
    .line 35
    iget-object v0, v1, LJ4/q2;->a:LJ4/G2;

    .line 36
    .line 37
    iget-object v0, v0, LJ4/G2;->j:LJ4/w4;

    .line 38
    .line 39
    invoke-virtual {v0}, LJ4/w4;->b()Landroid/os/Bundle;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v1, "androidx.media3.session"

    .line 44
    .line 45
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p1}, Landroid/app/Notification$Builder;->addExtras(Landroid/os/Bundle;)Landroid/app/Notification$Builder;

    .line 49
    .line 50
    .line 51
    return-void
.end method
