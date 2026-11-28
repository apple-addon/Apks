.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;
.super LB4/L;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->T3(Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 2
    .line 3
    invoke-direct {p0}, LB4/L;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onStateChanged(Lcom/google/android/material/appbar/AppBarLayout;LB4/L$a;)V
    .locals 3

    .line 1
    sget-object p1, LB4/L$a;->b:LB4/L$a;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Landroid/widget/TextView;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 20
    .line 21
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Landroidx/appcompat/widget/Toolbar;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const v1, 0x7f0603c3

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p2, v1}, Lcom/auraudio/music/skinloader/a;->t0(Landroid/view/View;I)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 36
    .line 37
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Landroid/widget/TextView;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    const v1, 0x7f0603c4

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p2, v1}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 52
    .line 53
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Landroid/widget/ImageButton;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    const v1, 0x7f0804ab

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p2, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 64
    .line 65
    const/4 p2, 0x1

    .line 66
    iput-boolean p2, p1, Lcom/auraudio/music/Activity/BaseActivity;->darkStatus:Z

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    sget-object p1, LB4/L$a;->c:LB4/L$a;

    .line 70
    .line 71
    const v1, 0x7f0804ac

    .line 72
    .line 73
    .line 74
    const/4 v2, 0x4

    .line 75
    if-ne p2, p1, :cond_1

    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Landroid/widget/TextView;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 87
    .line 88
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Landroidx/appcompat/widget/Toolbar;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 96
    .line 97
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Landroid/widget/ImageButton;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 105
    .line 106
    iput-boolean v0, p1, Lcom/auraudio/music/Activity/BaseActivity;->darkStatus:Z

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_1
    sget-object p1, LB4/L$a;->a:LB4/L$a;

    .line 110
    .line 111
    if-ne p2, p1, :cond_2

    .line 112
    .line 113
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 114
    .line 115
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Landroid/widget/TextView;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 123
    .line 124
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Landroidx/appcompat/widget/Toolbar;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 129
    .line 130
    .line 131
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 132
    .line 133
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Landroid/widget/ImageButton;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 138
    .line 139
    .line 140
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 141
    .line 142
    iput-boolean v0, p1, Lcom/auraudio/music/Activity/BaseActivity;->darkStatus:Z

    .line 143
    .line 144
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 145
    .line 146
    invoke-virtual {p1, v0}, Lcom/auraudio/music/Activity/BaseActivity;->updateStatusBar(Z)V

    .line 147
    .line 148
    .line 149
    return-void
.end method
