.class public Lcom/auraudio/music/Activity/MainMusicActivity$i;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/MainMusicActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/MainMusicActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$i;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "scanfile_broadcast"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object p2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$i;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 18
    .line 19
    invoke-static {p2}, Lcom/auraudio/music/Activity/MainMusicActivity;->w3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/widget/ImageView;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$i;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/auraudio/music/Activity/MainMusicActivity;->f:LS7/c;

    .line 26
    .line 27
    const-string v1, "drawable://2131230884"

    .line 28
    .line 29
    invoke-virtual {p1, v1, p2, v0}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_0

    .line 33
    .line 34
    :cond_0
    const-string p2, "viewpager_broadcast"

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-eqz p2, :cond_1

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$i;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 43
    .line 44
    const/4 p2, 0x1

    .line 45
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/MainMusicActivity;->I3(Lcom/auraudio/music/Activity/MainMusicActivity;Z)Z

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$i;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 49
    .line 50
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->J3(Lcom/auraudio/music/Activity/MainMusicActivity;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_4

    .line 55
    .line 56
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$i;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 57
    .line 58
    const/4 p2, 0x0

    .line 59
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/MainMusicActivity;->I3(Lcom/auraudio/music/Activity/MainMusicActivity;Z)Z

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$i;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 63
    .line 64
    const-wide/16 v0, 0x0

    .line 65
    .line 66
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/Activity/MainMusicActivity;->L3(Lcom/auraudio/music/Activity/MainMusicActivity;J)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    sget-object p2, LP6/F1;->J:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-eqz p2, :cond_2

    .line 77
    .line 78
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$i;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 79
    .line 80
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->D3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    if-eqz p1, :cond_4

    .line 85
    .line 86
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$i;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 87
    .line 88
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->D3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->h()Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_4

    .line 97
    .line 98
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$i;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 99
    .line 100
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->D3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->s()V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$i;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 108
    .line 109
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->M3(Lcom/auraudio/music/Activity/MainMusicActivity;)V

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_2
    sget-object p2, LP6/F1;->L:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    if-eqz p2, :cond_3

    .line 120
    .line 121
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clearAllSmartLink()V

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_3
    const-string p2, "data_reset"

    .line 126
    .line 127
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-eqz p1, :cond_4

    .line 132
    .line 133
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    new-instance p2, LH4/D;

    .line 138
    .line 139
    sget-object v0, LH4/D;->g:Ljava/lang/String;

    .line 140
    .line 141
    const/16 v1, 0x16

    .line 142
    .line 143
    invoke-direct {p2, v0, v1}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    :cond_4
    :goto_0
    return-void
.end method
