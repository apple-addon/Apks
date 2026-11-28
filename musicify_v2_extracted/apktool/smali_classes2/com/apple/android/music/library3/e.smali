.class public final synthetic Lcom/apple/android/music/library3/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/library3/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library3/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library3/e;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/library3/e;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lm1/A;

    .line 9
    .line 10
    check-cast v0, Ll0/P0;

    .line 11
    .line 12
    iget-object p0, v0, Ll0/P0;->W:Lm0/q;

    .line 13
    .line 14
    iget-object p0, p0, Lm0/q;->y:Lz0/M;

    .line 15
    .line 16
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, LU0/d;

    .line 21
    .line 22
    if-nez p0, :cond_0

    .line 23
    .line 24
    sget-object p0, LU0/d;->e:LU0/d;

    .line 25
    .line 26
    :cond_0
    iget-object v0, v0, Ll0/P0;->U:Ll0/l1;

    .line 27
    .line 28
    invoke-virtual {v0}, Ll0/l1;->e()Lm1/A;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-static {p0, v0, p1}, Lh0/m;->b(LU0/d;Lm1/A;Lm1/A;)LU0/d;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_1
    const-string p0, "Required value was null."

    .line 40
    .line 41
    invoke-static {p0}, LR/d;->d(Ljava/lang/String;)Ljava/lang/Void;

    .line 42
    .line 43
    .line 44
    new-instance p0, Lai/h;

    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :pswitch_0
    check-cast p1, LG7/a$a;

    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_1
    check-cast p1, Ljava/lang/String;

    .line 56
    .line 57
    const-string p0, "js"

    .line 58
    .line 59
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    check-cast v0, Lcom/apple/android/music/mli/MLIFragment;

    .line 63
    .line 64
    iget-object p0, v0, Lcom/apple/android/music/mli/MLIFragment;->b:Lcom/apple/android/music/mli/k;

    .line 65
    .line 66
    if-eqz p0, :cond_2

    .line 67
    .line 68
    new-instance v0, Lcom/apple/android/music/mli/c;

    .line 69
    .line 70
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, p1, v0}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0

    .line 79
    :pswitch_2
    check-cast p1, Lz0/S;

    .line 80
    .line 81
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 82
    .line 83
    const-string p0, "$this$DisposableEffect"

    .line 84
    .line 85
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    check-cast v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 89
    .line 90
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    if-eqz p0, :cond_4

    .line 95
    .line 96
    sget-object p1, Lcom/apple/android/music/library2/J;->t:Lcom/apple/android/music/library2/J$a;

    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    sget-object p1, Lcom/apple/android/music/library2/J$a;->b:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    const/4 v1, 0x1

    .line 108
    if-ne p0, v1, :cond_4

    .line 109
    .line 110
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    if-eqz p0, :cond_3

    .line 115
    .line 116
    invoke-virtual {p0, p1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    :cond_3
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 120
    .line 121
    .line 122
    move-result p0

    .line 123
    if-eqz p0, :cond_4

    .line 124
    .line 125
    instance-of p0, v0, Lcom/apple/android/music/library3/LibraryDownloadsComposeContentFragment;

    .line 126
    .line 127
    if-nez p0, :cond_4

    .line 128
    .line 129
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 130
    .line 131
    .line 132
    new-instance v4, Landroid/os/Bundle;

    .line 133
    .line 134
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 135
    .line 136
    .line 137
    const-string p0, "intent_key_library_downloaded_music"

    .line 138
    .line 139
    invoke-virtual {v4, p0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 147
    .line 148
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    const-string v1, "intent_key_library_detail_title"

    .line 157
    .line 158
    invoke-virtual {v4, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    const-string p0, "intent_key_library_detail_pagetype_position"

    .line 162
    .line 163
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    invoke-virtual {v4, p0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 168
    .line 169
    .line 170
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    const/4 v5, 0x0

    .line 175
    const/4 v6, 0x0

    .line 176
    const v3, 0x7f0a0071

    .line 177
    .line 178
    .line 179
    const/16 v7, 0xc

    .line 180
    .line 181
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 182
    .line 183
    .line 184
    :cond_4
    new-instance p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$g;

    .line 185
    .line 186
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 187
    .line 188
    .line 189
    return-object p0

    .line 190
    nop

    .line 191
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
