.class public final Lx3/b;
.super Lk2/o;
.source "MusicApp"


# instance fields
.field public b:[I

.field public c:Landroid/support/v4/media/session/MediaSessionCompat$Token;


# virtual methods
.method public final b(Lk2/p;)V
    .locals 2

    .line 1
    iget-object p1, p1, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 2
    .line 3
    invoke-static {}, Lx3/a;->a()Landroid/app/Notification$MediaStyle;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lx3/b;->b:[I

    .line 8
    .line 9
    iget-object p0, p0, Lx3/b;->c:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 10
    .line 11
    invoke-static {v0, v1, p0}, Lx3/a;->b(Landroid/app/Notification$MediaStyle;[ILandroid/support/v4/media/session/MediaSessionCompat$Token;)Landroid/app/Notification$MediaStyle;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p1, p0}, Lx3/a;->d(Landroid/app/Notification$Builder;Landroid/app/Notification$MediaStyle;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
