.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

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
    const v1, 0x7f0a05f1

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 13
    .line 14
    .line 15
    goto/16 :goto_0

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const v1, 0x7f0a05ff

    .line 22
    .line 23
    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    new-instance p1, Landroid/content/Intent;

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 29
    .line 30
    const-class v1, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

    .line 31
    .line 32
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_0

    .line 46
    .line 47
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    const v1, 0x7f0a079a

    .line 52
    .line 53
    .line 54
    if-ne v0, v1, :cond_2

    .line 55
    .line 56
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-eqz p1, :cond_5

    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 71
    .line 72
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;)Landroid/widget/CheckBox;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    xor-int/lit8 v0, v0, 0x1

    .line 81
    .line 82
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->u(Z)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 86
    .line 87
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;)Landroid/widget/CheckBox;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 92
    .line 93
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;)Landroid/widget/CheckBox;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    xor-int/lit8 v0, v0, 0x1

    .line 102
    .line 103
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 107
    .line 108
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;)Landroid/widget/TextView;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 113
    .line 114
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;)Landroid/widget/CheckBox;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    const v1, 0x7f0a0276

    .line 131
    .line 132
    .line 133
    if-ne v0, v1, :cond_3

    .line 134
    .line 135
    new-instance p1, Landroid/content/Intent;

    .line 136
    .line 137
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 138
    .line 139
    const-class v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;

    .line 140
    .line 141
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 142
    .line 143
    .line 144
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 145
    .line 146
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    const v0, 0x7f0a082f

    .line 155
    .line 156
    .line 157
    if-ne p1, v0, :cond_5

    .line 158
    .line 159
    new-instance p1, Ljava/io/File;

    .line 160
    .line 161
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 162
    .line 163
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->getDownloadPath(Landroid/content/Context;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    if-nez p1, :cond_4

    .line 175
    .line 176
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 177
    .line 178
    const v0, 0x7f130224

    .line 179
    .line 180
    .line 181
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    return-void

    .line 189
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 190
    .line 191
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->x()V

    .line 196
    .line 197
    .line 198
    :cond_5
    :goto_0
    return-void
.end method
