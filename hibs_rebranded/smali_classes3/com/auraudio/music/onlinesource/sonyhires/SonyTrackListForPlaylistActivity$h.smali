.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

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
    .locals 3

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 28
    .line 29
    const-class v1, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

    .line 30
    .line 31
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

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
    if-ne p1, v0, :cond_3

    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->O3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 63
    .line 64
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-eqz p1, :cond_3

    .line 69
    .line 70
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 71
    .line 72
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-gtz p1, :cond_2

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 84
    .line 85
    const/4 v0, 0x0

    .line 86
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;I)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 90
    .line 91
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->O3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 100
    .line 101
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 106
    .line 107
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h$a;

    .line 112
    .line 113
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$h;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/c;->J(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 117
    .line 118
    .line 119
    nop

    .line 120
    :cond_3
    :goto_0
    return-void
.end method
