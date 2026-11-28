.class public Lcom/auraudio/music/ui/fragment/N0$m;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/N0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "m"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/N0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/N0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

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
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "scanfileing_broadcast"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/N0;->y1(Lcom/auraudio/music/ui/fragment/N0;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/N0;->y1(Lcom/auraudio/music/ui/fragment/N0;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->m()V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_8

    .line 39
    .line 40
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 41
    .line 42
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/N0;->z1(Lcom/auraudio/music/ui/fragment/N0;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-interface {p1, p2, v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->scan_start(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_2

    .line 51
    .line 52
    :cond_1
    sget-object p2, LP6/F1;->M:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-nez p2, :cond_7

    .line 59
    .line 60
    sget-object p2, LP6/F1;->N:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    if-eqz p2, :cond_2

    .line 67
    .line 68
    goto/16 :goto_1

    .line 69
    .line 70
    :cond_2
    sget-object p2, LP6/F1;->J:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-nez p2, :cond_6

    .line 77
    .line 78
    sget-object p2, LP6/F1;->L:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    if-nez p2, :cond_6

    .line 85
    .line 86
    const-string p2, "JNIManager.hi.server.connect"

    .line 87
    .line 88
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    if-nez p2, :cond_6

    .line 93
    .line 94
    const-string p2, "JNIManager.hi.server.disconnect"

    .line 95
    .line 96
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    if-eqz p2, :cond_3

    .line 101
    .line 102
    goto/16 :goto_0

    .line 103
    .line 104
    :cond_3
    sget-object p2, Lcom/auraudio/music/ui/fragment/N0;->V1:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    if-eqz p2, :cond_4

    .line 111
    .line 112
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 113
    .line 114
    const p2, 0x7f130349

    .line 115
    .line 116
    .line 117
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    const/4 v0, 0x7

    .line 122
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/ui/fragment/N0;->X1(Ljava/lang/Integer;I)V

    .line 123
    .line 124
    .line 125
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 126
    .line 127
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/N0;->y1(Lcom/auraudio/music/ui/fragment/N0;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    if-eqz p1, :cond_8

    .line 132
    .line 133
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 134
    .line 135
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/N0;->y1(Lcom/auraudio/music/ui/fragment/N0;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->m()V

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_4
    sget-object p2, Lcom/auraudio/music/ui/fragment/N0;->b2:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result p2

    .line 149
    if-eqz p2, :cond_5

    .line 150
    .line 151
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 152
    .line 153
    const/high16 p2, 0x7f130000

    .line 154
    .line 155
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    const/16 v0, 0xc

    .line 160
    .line 161
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/ui/fragment/N0;->X1(Ljava/lang/Integer;I)V

    .line 162
    .line 163
    .line 164
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 165
    .line 166
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/N0;->y1(Lcom/auraudio/music/ui/fragment/N0;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    if-eqz p1, :cond_8

    .line 171
    .line 172
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 173
    .line 174
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/N0;->y1(Lcom/auraudio/music/ui/fragment/N0;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->m()V

    .line 179
    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_5
    sget-object p2, Lcom/auraudio/music/ui/fragment/N0;->g2:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    if-eqz p1, :cond_8

    .line 189
    .line 190
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 191
    .line 192
    const p2, 0x7f13022d

    .line 193
    .line 194
    .line 195
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    const/16 v0, 0xb

    .line 200
    .line 201
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/ui/fragment/N0;->X1(Ljava/lang/Integer;I)V

    .line 202
    .line 203
    .line 204
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 205
    .line 206
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/N0;->y1(Lcom/auraudio/music/ui/fragment/N0;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    if-eqz p1, :cond_8

    .line 211
    .line 212
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 213
    .line 214
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/N0;->y1(Lcom/auraudio/music/ui/fragment/N0;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->m()V

    .line 219
    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_6
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 223
    .line 224
    const/4 p2, 0x1

    .line 225
    iput-boolean p2, p1, Lcom/auraudio/music/ui/fragment/N0;->H:Z

    .line 226
    .line 227
    goto :goto_2

    .line 228
    :cond_7
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$m;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 229
    .line 230
    invoke-virtual {p1}, Lcom/auraudio/music/ui/fragment/N0;->h2()V

    .line 231
    .line 232
    .line 233
    :cond_8
    :goto_2
    return-void
.end method
