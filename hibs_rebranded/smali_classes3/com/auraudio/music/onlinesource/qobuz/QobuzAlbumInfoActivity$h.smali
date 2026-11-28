.class public Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a0122

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const v1, 0x7f0a05ff

    .line 21
    .line 22
    .line 23
    if-ne v0, v1, :cond_1

    .line 24
    .line 25
    new-instance p1, Landroid/content/Intent;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 28
    .line 29
    const-class v1, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

    .line 30
    .line 31
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    const v0, 0x7f0a05fa

    .line 50
    .line 51
    .line 52
    if-ne p1, v0, :cond_2

    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 55
    .line 56
    const/4 v0, 0x1

    .line 57
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->I3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;I)V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_0
    return-void
.end method
