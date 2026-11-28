.class public Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;
.super Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;
.source "_"


# static fields
.field public static final synthetic q:I


# instance fields
.field public l:Lׅ/zn0;

.field public m:Z

.field public final n:Lׅ/ao0;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/t0;

    .line 5
    .line 6
    const/16 v1, 0xb

    .line 7
    .line 8
    invoke-direct {v0, v1, p0}, Lׅ/t0;-><init>(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lׅ/ao0;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p0, v1}, Lׅ/ao0;-><init>(Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->n:Lׅ/ao0;

    .line 18
    .line 19
    return-void
.end method

.method public static р(I)Lׅ/zn0;
    .locals 1

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    new-instance p0, Lׅ/eu0;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0, v0}, Lׅ/eu0;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    return-object p0

    .line 14
    :pswitch_0
    new-instance p0, Lׅ/bi;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-direct {p0, v0}, Lׅ/bi;-><init>(I)V

    .line 18
    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_1
    new-instance p0, Lׅ/bi;

    .line 22
    .line 23
    const/4 v0, 0x5

    .line 24
    invoke-direct {p0, v0}, Lׅ/bi;-><init>(I)V

    .line 25
    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_2
    new-instance p0, Lׅ/bi;

    .line 29
    .line 30
    const/4 v0, 0x4

    .line 31
    invoke-direct {p0, v0}, Lׅ/bi;-><init>(I)V

    .line 32
    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_3
    new-instance p0, Lׅ/bi;

    .line 36
    .line 37
    const/4 v0, 0x3

    .line 38
    invoke-direct {p0, v0}, Lׅ/bi;-><init>(I)V

    .line 39
    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_4
    new-instance p0, Lׅ/bi;

    .line 43
    .line 44
    const/4 v0, 0x2

    .line 45
    invoke-direct {p0, v0}, Lׅ/bi;-><init>(I)V

    .line 46
    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_5
    new-instance p0, Lׅ/bi;

    .line 50
    .line 51
    const/4 v0, 0x1

    .line 52
    invoke-direct {p0, v0}, Lׅ/bi;-><init>(I)V

    .line 53
    .line 54
    .line 55
    return-object p0

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 4

    .line 1
    const v0, 0x7f0d0096

    .line 2
    .line 3
    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    move-object v0, p5

    .line 7
    check-cast v0, Lׅ/m22;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, v0, Lׅ/m22;->у:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v1, v2}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    iput-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 22
    .line 23
    iget-wide v2, v0, Lׅ/m22;->В:J

    .line 24
    .line 25
    iput-wide v2, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 26
    .line 27
    invoke-static {p0, v1}, Lׅ/ww0;->L(Landroid/content/Context;Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 32
    .line 33
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const v1, 0x7f080399

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/DialogBehavior;->o(I)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->n:Lׅ/ao0;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 48
    .line 49
    .line 50
    const-wide/16 v2, 0xfa

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 53
    .line 54
    .line 55
    :cond_0
    invoke-super/range {p0 .. p5}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0d0234

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_8

    .line 9
    .line 10
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->j:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    goto/16 :goto_2

    .line 15
    .line 16
    :cond_0
    const-string v0, "[\\-_]"

    .line 17
    .line 18
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v2, "lyrics "

    .line 25
    .line 26
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const-string v3, " "

    .line 36
    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    iget-object v2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    :cond_1
    iget-object v2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-nez v2, :cond_3

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-lez v2, :cond_2

    .line 65
    .line 66
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    :cond_2
    iget-object v2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-lez v2, :cond_4

    .line 88
    .line 89
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    :cond_4
    iget-object v2, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 93
    .line 94
    if-eqz v2, :cond_5

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_5
    const-string v2, ""

    .line 98
    .line 99
    :goto_0
    invoke-static {v2}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-static {v2}, Lׅ/vp0;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v0, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    :goto_1
    iget-object v2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 119
    .line 120
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-eqz v2, :cond_7

    .line 125
    .line 126
    iget-object v2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 127
    .line 128
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-nez v2, :cond_7

    .line 133
    .line 134
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-lez v2, :cond_6

    .line 139
    .line 140
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    :cond_6
    iget-object p1, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p1, v3}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    :cond_7
    new-instance p1, Landroid/content/Intent;

    .line 157
    .line 158
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 159
    .line 160
    .line 161
    const-string v0, "android.intent.action.WEB_SEARCH"

    .line 162
    .line 163
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 164
    .line 165
    .line 166
    const/high16 v0, 0x10000000

    .line 167
    .line 168
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 169
    .line 170
    .line 171
    const-string v0, "query"

    .line 172
    .line 173
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-static {p1, v0}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 189
    .line 190
    .line 191
    :cond_8
    :goto_2
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const/16 v0, 0x2000

    .line 2
    .line 3
    iput v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->k:I

    .line 4
    .line 5
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->onCreate(Landroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string v0, "arg1"

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 v0, 0x1

    .line 20
    if-ne p1, v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->m:Z

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    :try_start_0
    sget-object v0, Lׅ/p20;->u1:Lׅ/pt1;

    .line 28
    .line 29
    iget v0, v0, Lׅ/zf0;->А:I

    .line 30
    .line 31
    const/4 v2, -0x1

    .line 32
    if-ne v0, v2, :cond_2

    .line 33
    .line 34
    :cond_1
    move-object v0, p1

    .line 35
    goto :goto_3

    .line 36
    :cond_2
    invoke-static {v0}, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->р(I)Lׅ/zn0;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0, p0}, Lׅ/zn0;->В(Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_3

    .line 45
    .line 46
    invoke-interface {v0, p0}, Lׅ/zn0;->А(Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;)V

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_3
    :goto_1
    const/4 v0, 0x6

    .line 51
    if-gt v1, v0, :cond_1

    .line 52
    .line 53
    sget-object v0, Lׅ/p20;->u1:Lׅ/pt1;

    .line 54
    .line 55
    iget v0, v0, Lׅ/zf0;->А:I

    .line 56
    .line 57
    if-ne v1, v0, :cond_4

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_4
    invoke-static {v1}, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->р(I)Lׅ/zn0;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-interface {v0, p0}, Lׅ/zn0;->В(Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_5

    .line 69
    .line 70
    invoke-interface {v0, p0}, Lׅ/zn0;->А(Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;)V

    .line 71
    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_5
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :goto_3
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->l:Lׅ/zn0;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :catch_0
    move-exception v0

    .line 81
    const-string v1, "LyricsActivity"

    .line 82
    .line 83
    const-string v2, ""

    .line 84
    .line 85
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 86
    .line 87
    .line 88
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->l:Lׅ/zn0;

    .line 89
    .line 90
    :goto_4
    const p1, 0x7f0803ad

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 94
    .line 95
    .line 96
    const p1, 0x7f0d0233

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const/16 v0, 0x8

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 106
    .line 107
    .line 108
    const p1, 0x7f0d0232

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 116
    .line 117
    .line 118
    const p1, 0x7f0d0234

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 126
    .line 127
    const v0, 0x7f08093b

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 134
    .line 135
    .line 136
    return-void
.end method

.method public final p()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->l:Lׅ/zn0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->О()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public final К(Lcom/maxmpz/audioplayer/scanner/TagAndMeta;JLׅ/m22;Ljava/lang/String;Lׅ/ue;Lׅ/ls0;)V
    .locals 0

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    iget-object p2, p4, Lׅ/m22;->P:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p2, p4, Lׅ/m22;->р:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 10
    .line 11
    iget-object p2, p4, Lׅ/m22;->p:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 14
    .line 15
    iget-object p2, p4, Lׅ/m22;->О:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->j:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 20
    .line 21
    iget-object p2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_3

    .line 28
    .line 29
    iget-object p2, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 30
    .line 31
    const-string p3, ""

    .line 32
    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move-object p2, p3

    .line 37
    :goto_0
    invoke-static {p2}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    if-eqz p2, :cond_2

    .line 42
    .line 43
    move-object p3, p2

    .line 44
    :cond_2
    invoke-static {p3}, Lׅ/vp0;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    iput-object p2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 49
    .line 50
    :cond_3
    iget-boolean p2, p0, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->m:Z

    .line 51
    .line 52
    const/4 p3, 0x0

    .line 53
    const/4 p4, 0x1

    .line 54
    if-eqz p2, :cond_5

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->p()Z

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    if-eqz p2, :cond_4

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_4
    const/4 p2, 0x0

    .line 64
    goto :goto_1

    .line 65
    :cond_5
    const/4 p2, 0x1

    .line 66
    :goto_1
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->getUnsyncLyrics()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-eqz p1, :cond_7

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result p5

    .line 76
    const/16 p6, 0x20

    .line 77
    .line 78
    if-ge p5, p6, :cond_6

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_6
    const-string p2, "\r(?!\n)"

    .line 82
    .line 83
    invoke-static {p2, p4}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    const p2, 0x7f0d026c

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, p2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    check-cast p2, Landroid/widget/TextView;

    .line 99
    .line 100
    const-string p5, "\n"

    .line 101
    .line 102
    invoke-virtual {p1, p5}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p2}, Landroid/view/View;->requestLayout()V

    .line 113
    .line 114
    .line 115
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p1, p4}, Lcom/maxmpz/widget/base/DialogBehavior;->о(Z)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_7
    :goto_2
    if-eqz p2, :cond_8

    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->p()Z

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    if-eqz p1, :cond_8

    .line 130
    .line 131
    :goto_3
    return-void

    .line 132
    :cond_8
    const p1, 0x7f080483

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->о(I)V

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method public final Н()V
    .locals 0

    .line 1
    return-void
.end method

.method public final О()V
    .locals 7

    .line 1
    const-string v0, "LyricsActivity"

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    goto :goto_3

    .line 12
    :cond_0
    :try_start_0
    iget-object v2, p0, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->l:Lׅ/zn0;

    .line 13
    .line 14
    if-eqz v2, :cond_3

    .line 15
    .line 16
    iget-object v3, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->j:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 17
    .line 18
    if-eqz v3, :cond_3

    .line 19
    .line 20
    iget-object v4, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v5, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-nez v5, :cond_3

    .line 29
    .line 30
    invoke-static {v4}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-nez v5, :cond_3

    .line 35
    .line 36
    iget-object v5, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_1

    .line 43
    .line 44
    move-object v5, v1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object v5, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 47
    .line 48
    :goto_0
    iget-object v6, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-eqz v6, :cond_2

    .line 55
    .line 56
    move-object v6, v1

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    iget-object v6, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 59
    .line 60
    :goto_1
    :try_start_1
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->getTrack()I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    invoke-interface {v2, v3, v5, v4, v6}, Lׅ/zn0;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :catch_0
    move-exception v2

    .line 69
    :try_start_2
    invoke-static {v0, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 70
    .line 71
    .line 72
    :goto_2
    iget-object v2, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 73
    .line 74
    new-instance v3, Lׅ/ao0;

    .line 75
    .line 76
    const/4 v4, 0x1

    .line 77
    invoke-direct {v3, p0, v4}, Lׅ/ao0;-><init>(Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;I)V

    .line 78
    .line 79
    .line 80
    const-wide/16 v4, 0x3e8

    .line 81
    .line 82
    invoke-virtual {v2, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 83
    .line 84
    .line 85
    :goto_3
    return-void

    .line 86
    :catch_1
    move-exception v2

    .line 87
    invoke-static {v0, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 91
    .line 92
    .line 93
    :cond_3
    const v0, 0x7f08047d

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->о(I)V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public final о(I)V
    .locals 1

    .line 1
    const v0, 0x7f0d026c

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 v0, 0x1

    .line 22
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/DialogBehavior;->о(Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
