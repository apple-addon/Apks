.class public Lcom/maxmpz/audioplayer/dialogs/InfoActivity;
.super Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;
.source "_"

# interfaces
.implements Lׅ/l02;


# static fields
.field public static v:I


# instance fields
.field public l:I

.field public m:Lcom/maxmpz/widget/base/FastButton;

.field public n:Lcom/maxmpz/widget/base/FastButton;

.field public q:Lcom/maxmpz/widget/base/FastButton;

.field public r:Landroid/net/Uri;

.field public s:Lcom/maxmpz/widget/base/BusActionButton;

.field public t:Z

.field public u:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final K(Landroid/widget/TextView;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 5

    .line 1
    invoke-static {p2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_6

    .line 6
    .line 7
    iget v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 8
    .line 9
    invoke-static {v0}, Lׅ/ww0;->k(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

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
    const v1, 0x7f0d024b

    .line 22
    .line 23
    .line 24
    if-ne v0, v1, :cond_5

    .line 25
    .line 26
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v0}, Lׅ/fk1;->О(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    goto/16 :goto_0

    .line 35
    .line 36
    :cond_1
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 37
    .line 38
    const-wide/16 v2, -0x2

    .line 39
    .line 40
    cmp-long v4, v0, v2

    .line 41
    .line 42
    if-nez v4, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 50
    .line 51
    .line 52
    new-instance p1, Landroid/text/SpannableStringBuilder;

    .line 53
    .line 54
    invoke-direct {p1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-interface {p2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-static {p2}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v1, "/"

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_3

    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    add-int/lit8 v1, v1, -0x1

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    :cond_3
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    const-string v2, "RestLibrary"

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Lׅ/bf1;

    .line 95
    .line 96
    if-eqz v1, :cond_4

    .line 97
    .line 98
    new-instance v2, Landroid/os/Bundle;

    .line 99
    .line 100
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 101
    .line 102
    .line 103
    const-string v3, "name"

    .line 104
    .line 105
    invoke-virtual {v2, v3, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    const-string v3, "uri"

    .line 117
    .line 118
    invoke-virtual {v2, v3, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 119
    .line 120
    .line 121
    new-instance v1, Lׅ/m02;

    .line 122
    .line 123
    invoke-direct {v1, v2}, Lׅ/m02;-><init>(Landroid/os/Bundle;)V

    .line 124
    .line 125
    .line 126
    invoke-static {p1, v0, v1}, Lcom/maxmpz/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    const/16 v0, 0x2f

    .line 130
    .line 131
    invoke-virtual {p1, v0}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-static {p2}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    invoke-virtual {p1, p2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 139
    .line 140
    .line 141
    return-object p1

    .line 142
    :cond_4
    new-instance p1, Ljava/lang/AssertionError;

    .line 143
    .line 144
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 145
    .line 146
    .line 147
    throw p1

    .line 148
    :cond_5
    new-instance p1, Landroid/text/SpannableStringBuilder;

    .line 149
    .line 150
    invoke-direct {p1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 151
    .line 152
    .line 153
    new-instance v0, Landroid/text/style/UnderlineSpan;

    .line 154
    .line 155
    invoke-direct {v0}, Landroid/text/style/UnderlineSpan;-><init>()V

    .line 156
    .line 157
    .line 158
    invoke-static {p1, p2, v0}, Lcom/maxmpz/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    return-object p1

    .line 162
    :cond_6
    :goto_0
    return-object p2
.end method

.method public final P(Ljava/lang/String;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;)V
    .locals 8

    .line 1
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_a

    .line 6
    .line 7
    new-instance v0, Lׅ/dw1;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_8

    .line 24
    .line 25
    new-instance v1, Lׅ/ev0;

    .line 26
    .line 27
    invoke-direct {v1, p3, p4, p5}, Lׅ/ev0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object p3, v1, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p3, Ljava/util/regex/Matcher;

    .line 33
    .line 34
    if-eqz p3, :cond_8

    .line 35
    .line 36
    invoke-virtual {p3, p1}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 37
    .line 38
    .line 39
    iget-boolean p4, v1, Lׅ/ev0;->A:Z

    .line 40
    .line 41
    const/4 p5, 0x0

    .line 42
    const/4 v1, 0x0

    .line 43
    :goto_0
    invoke-virtual {p3}, Ljava/util/regex/Matcher;->find()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_8

    .line 48
    .line 49
    invoke-virtual {p3}, Ljava/util/regex/Matcher;->end()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-virtual {p3}, Ljava/util/regex/Matcher;->start()I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    const/4 v4, -0x1

    .line 58
    const/4 v5, 0x1

    .line 59
    if-eqz p4, :cond_1

    .line 60
    .line 61
    invoke-virtual {p3, v5}, Ljava/util/regex/Matcher;->start(I)I

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    invoke-virtual {p3, v5}, Ljava/util/regex/Matcher;->end(I)I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    if-eq v6, v4, :cond_1

    .line 70
    .line 71
    if-eq v7, v4, :cond_1

    .line 72
    .line 73
    if-le v6, v1, :cond_0

    .line 74
    .line 75
    if-lez v3, :cond_0

    .line 76
    .line 77
    invoke-virtual {v0, p1, v1, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;II)Landroid/text/SpannableStringBuilder;

    .line 78
    .line 79
    .line 80
    :cond_0
    invoke-virtual {p1, v6, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-static {v0, v1, p6}, Lׅ/ya0;->В(Lׅ/dw1;Ljava/lang/String;Landroid/net/Uri;)V

    .line 85
    .line 86
    .line 87
    move v1, v7

    .line 88
    const/4 v6, 0x1

    .line 89
    goto :goto_1

    .line 90
    :cond_1
    const/4 v6, 0x0

    .line 91
    :goto_1
    if-eqz p4, :cond_2

    .line 92
    .line 93
    const/4 v5, 0x2

    .line 94
    :cond_2
    invoke-virtual {p3, v5}, Ljava/util/regex/Matcher;->start(I)I

    .line 95
    .line 96
    .line 97
    move-result v7

    .line 98
    invoke-virtual {p3, v5}, Ljava/util/regex/Matcher;->end(I)I

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    if-eq v7, v4, :cond_6

    .line 103
    .line 104
    if-eq v5, v4, :cond_6

    .line 105
    .line 106
    if-eqz p4, :cond_3

    .line 107
    .line 108
    if-eqz v6, :cond_3

    .line 109
    .line 110
    if-le v2, v1, :cond_5

    .line 111
    .line 112
    invoke-virtual {v0, p1, v1, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;II)Landroid/text/SpannableStringBuilder;

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_3
    if-le v3, v1, :cond_4

    .line 117
    .line 118
    invoke-virtual {p1, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-static {v0, v1, p6}, Lׅ/ya0;->В(Lׅ/dw1;Ljava/lang/String;Landroid/net/Uri;)V

    .line 123
    .line 124
    .line 125
    :cond_4
    invoke-virtual {v0, p1, v3, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;II)Landroid/text/SpannableStringBuilder;

    .line 126
    .line 127
    .line 128
    :cond_5
    :goto_2
    move v1, v2

    .line 129
    goto :goto_0

    .line 130
    :cond_6
    if-eqz v6, :cond_7

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_7
    if-le v3, v1, :cond_8

    .line 134
    .line 135
    invoke-virtual {p1, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p3

    .line 139
    invoke-static {v0, p3, p6}, Lׅ/ya0;->В(Lׅ/dw1;Ljava/lang/String;Landroid/net/Uri;)V

    .line 140
    .line 141
    .line 142
    :cond_8
    :goto_3
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 143
    .line 144
    .line 145
    move-result p3

    .line 146
    if-nez p3, :cond_9

    .line 147
    .line 148
    new-instance p3, Landroid/os/Bundle;

    .line 149
    .line 150
    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    .line 151
    .line 152
    .line 153
    const-string p4, "name"

    .line 154
    .line 155
    invoke-virtual {p3, p4, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    const-string p4, "uri"

    .line 159
    .line 160
    invoke-virtual {p3, p4, p6}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 161
    .line 162
    .line 163
    new-instance p4, Lׅ/m02;

    .line 164
    .line 165
    invoke-direct {p4, p3}, Lׅ/m02;-><init>(Landroid/os/Bundle;)V

    .line 166
    .line 167
    .line 168
    invoke-static {v0, p1, p4}, Lcom/maxmpz/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    :cond_9
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 172
    .line 173
    .line 174
    move-result p3

    .line 175
    if-lez p3, :cond_a

    .line 176
    .line 177
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :cond_a
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 182
    .line 183
    .line 184
    return-void
.end method

.method public handleOnClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->onClick(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    const p4, 0x7f0d0096

    .line 6
    .line 7
    .line 8
    if-ne p2, p4, :cond_0

    .line 9
    .line 10
    iget-boolean p2, p1, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->t:Z

    .line 11
    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    and-int/lit8 p2, p3, 0x1

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->Р()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0d0234

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iput v2, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->l:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const v1, 0x7f0d0233

    .line 18
    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-ne v0, v1, :cond_b

    .line 22
    .line 23
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->j:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 24
    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    goto/16 :goto_9

    .line 28
    .line 29
    :cond_1
    const-string v0, "[\\-_]"

    .line 30
    .line 31
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    iget-object v4, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    const-string v5, " "

    .line 47
    .line 48
    if-nez v4, :cond_2

    .line 49
    .line 50
    iget-object v4, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v4, v5}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    :cond_2
    iget-object v4, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-nez v4, :cond_4

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-lez v2, :cond_3

    .line 76
    .line 77
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    :cond_3
    iget-object v2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2, v5}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_4
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    if-lez v4, :cond_5

    .line 99
    .line 100
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    :cond_5
    iget-object v4, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {v4}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-static {v4}, Lׅ/vp0;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    const/16 v6, 0x2e

    .line 114
    .line 115
    invoke-virtual {v4, v6}, Ljava/lang/String;->lastIndexOf(I)I

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    if-lez v6, :cond_6

    .line 120
    .line 121
    sub-int/2addr v6, v2

    .line 122
    invoke-virtual {v4, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    :cond_6
    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {v2, v5}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    :goto_0
    iget-object v2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 138
    .line 139
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    if-nez v2, :cond_8

    .line 144
    .line 145
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    if-lez v2, :cond_7

    .line 150
    .line 151
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    :cond_7
    iget-object v2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v0, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-virtual {v0, v5}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    :cond_8
    new-instance v0, Landroid/content/Intent;

    .line 168
    .line 169
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 170
    .line 171
    .line 172
    const-string v2, "android.intent.action.MEDIA_SEARCH"

    .line 173
    .line 174
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 175
    .line 176
    .line 177
    const/high16 v2, 0x10000000

    .line 178
    .line 179
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 180
    .line 181
    .line 182
    iget-object v2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 183
    .line 184
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    if-nez v2, :cond_9

    .line 189
    .line 190
    const-string v2, "android.intent.extra.album"

    .line 191
    .line 192
    iget-object v3, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 193
    .line 194
    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 195
    .line 196
    .line 197
    :cond_9
    iget-object v2, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 198
    .line 199
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 200
    .line 201
    .line 202
    move-result v2

    .line 203
    if-nez v2, :cond_a

    .line 204
    .line 205
    const-string v2, "android.intent.extra.artist"

    .line 206
    .line 207
    iget-object p1, p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 208
    .line 209
    invoke-virtual {v0, v2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 210
    .line 211
    .line 212
    :cond_a
    const-string p1, "android.intent.extra.focus"

    .line 213
    .line 214
    const-string v2, "vnd.android.cursor.item/album"

    .line 215
    .line 216
    invoke-virtual {v0, p1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 217
    .line 218
    .line 219
    const-string p1, "query"

    .line 220
    .line 221
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    invoke-virtual {v0, p1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    invoke-static {v0, p1}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 237
    .line 238
    .line 239
    return-void

    .line 240
    :cond_b
    const v1, 0x7f0d02d0

    .line 241
    .line 242
    .line 243
    if-ne v0, v1, :cond_11

    .line 244
    .line 245
    :try_start_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 246
    .line 247
    if-eqz p1, :cond_1b

    .line 248
    .line 249
    invoke-static {p1}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_d

    .line 254
    .line 255
    new-instance v0, Lׅ/gk1;

    .line 256
    .line 257
    invoke-direct {v0}, Lׅ/gk1;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 258
    .line 259
    .line 260
    :try_start_1
    invoke-virtual {v0, p0, p1}, Lׅ/gk1;->K(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    if-eqz v1, :cond_c

    .line 265
    .line 266
    invoke-virtual {v0, p0, v1, v3}, Lׅ/gk1;->P(Landroid/content/Context;Landroid/net/Uri;Z)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 270
    if-eqz v1, :cond_c

    .line 271
    .line 272
    move-object p1, v1

    .line 273
    goto :goto_1

    .line 274
    :catchall_0
    move-exception p1

    .line 275
    goto :goto_2

    .line 276
    :cond_c
    :goto_1
    :try_start_2
    invoke-virtual {v0}, Lׅ/gk1;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 277
    .line 278
    .line 279
    goto :goto_4

    .line 280
    :catchall_1
    move-exception p1

    .line 281
    goto :goto_6

    .line 282
    :goto_2
    :try_start_3
    invoke-virtual {v0}, Lׅ/gk1;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 283
    .line 284
    .line 285
    goto :goto_3

    .line 286
    :catchall_2
    move-exception v0

    .line 287
    :try_start_4
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 288
    .line 289
    .line 290
    :goto_3
    throw p1

    .line 291
    :cond_d
    :goto_4
    new-instance v0, Ljava/io/File;

    .line 292
    .line 293
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    new-instance v0, Landroid/content/Intent;

    .line 301
    .line 302
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 303
    .line 304
    .line 305
    sget-boolean v1, Lׅ/p31;->В:Z

    .line 306
    .line 307
    if-eqz v1, :cond_e

    .line 308
    .line 309
    const-string v1, "samsung.myfiles.intent.action.LAUNCH_MY_FILES"

    .line 310
    .line 311
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 312
    .line 313
    .line 314
    if-eqz p1, :cond_10

    .line 315
    .line 316
    const-string v1, "samsung.myfiles.intent.extra.START_PATH"

    .line 317
    .line 318
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 323
    .line 324
    .line 325
    goto :goto_5

    .line 326
    :cond_e
    sget-boolean v1, Lׅ/p31;->х:Z

    .line 327
    .line 328
    if-eqz v1, :cond_f

    .line 329
    .line 330
    const-string v1, "com.meizu.filemanager"

    .line 331
    .line 332
    const-string v2, "com.meizu.flyme.filemanager.activity.FileManagerActivity"

    .line 333
    .line 334
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 335
    .line 336
    .line 337
    if-eqz p1, :cond_10

    .line 338
    .line 339
    invoke-static {p1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 344
    .line 345
    .line 346
    goto :goto_5

    .line 347
    :cond_f
    sget-boolean v1, Lׅ/p31;->x:Z

    .line 348
    .line 349
    if-eqz v1, :cond_1b

    .line 350
    .line 351
    const-string v1, "com.mi.android.globalFileexplorer"

    .line 352
    .line 353
    const-string v2, "com.android.fileexplorer.FileExplorerTabActivity"

    .line 354
    .line 355
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 356
    .line 357
    .line 358
    if-eqz p1, :cond_10

    .line 359
    .line 360
    invoke-static {p1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 361
    .line 362
    .line 363
    move-result-object p1

    .line 364
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 365
    .line 366
    .line 367
    :cond_10
    :goto_5
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 368
    .line 369
    .line 370
    move-result-object p1

    .line 371
    invoke-virtual {v0, p1}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 372
    .line 373
    .line 374
    move-result-object p1

    .line 375
    if-eqz p1, :cond_1b

    .line 376
    .line 377
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 378
    .line 379
    .line 380
    goto/16 :goto_9

    .line 381
    .line 382
    :goto_6
    const-string v0, "InfoActivity"

    .line 383
    .line 384
    const-string v1, ""

    .line 385
    .line 386
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 387
    .line 388
    .line 389
    goto/16 :goto_9

    .line 390
    .line 391
    :cond_11
    const v1, 0x7f0d0397

    .line 392
    .line 393
    .line 394
    if-ne v0, v1, :cond_12

    .line 395
    .line 396
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->p()V

    .line 397
    .line 398
    .line 399
    return-void

    .line 400
    :cond_12
    const v1, 0x7f0d0252

    .line 401
    .line 402
    .line 403
    const v2, 0x7f0d0258

    .line 404
    .line 405
    .line 406
    if-eq v0, v2, :cond_14

    .line 407
    .line 408
    if-ne v0, v1, :cond_13

    .line 409
    .line 410
    goto :goto_7

    .line 411
    :cond_13
    const p1, 0x7f0d067a

    .line 412
    .line 413
    .line 414
    if-ne v0, p1, :cond_1b

    .line 415
    .line 416
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->р()V

    .line 417
    .line 418
    .line 419
    return-void

    .line 420
    :cond_14
    :goto_7
    check-cast p1, Landroid/widget/TextView;

    .line 421
    .line 422
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 423
    .line 424
    .line 425
    move-result-object p1

    .line 426
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 427
    .line 428
    .line 429
    move-result v3

    .line 430
    if-eqz v3, :cond_1b

    .line 431
    .line 432
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 433
    .line 434
    .line 435
    move-result-object v3

    .line 436
    const-string v4, "RestLibrary"

    .line 437
    .line 438
    invoke-virtual {v3, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v3

    .line 442
    check-cast v3, Lׅ/bf1;

    .line 443
    .line 444
    if-eqz v3, :cond_1a

    .line 445
    .line 446
    if-ne v0, v2, :cond_15

    .line 447
    .line 448
    invoke-virtual {v3}, Lׅ/bf1;->getAlbums()Lׅ/hd1;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    goto :goto_8

    .line 457
    :cond_15
    const v2, 0x7f0d0256

    .line 458
    .line 459
    .line 460
    if-ne v0, v2, :cond_16

    .line 461
    .line 462
    invoke-virtual {v3}, Lׅ/bf1;->getArtists()Lׅ/od1;

    .line 463
    .line 464
    .line 465
    move-result-object v0

    .line 466
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    goto :goto_8

    .line 471
    :cond_16
    const v2, 0x7f0d025a

    .line 472
    .line 473
    .line 474
    if-ne v0, v2, :cond_17

    .line 475
    .line 476
    invoke-virtual {v3}, Lׅ/bf1;->getAlbumArtists()Lׅ/ad1;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    goto :goto_8

    .line 485
    :cond_17
    const v2, 0x7f0d0260

    .line 486
    .line 487
    .line 488
    if-ne v0, v2, :cond_18

    .line 489
    .line 490
    invoke-virtual {v3}, Lׅ/bf1;->getComposers()Lׅ/wd1;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 495
    .line 496
    .line 497
    move-result-object v0

    .line 498
    goto :goto_8

    .line 499
    :cond_18
    if-ne v0, v1, :cond_19

    .line 500
    .line 501
    invoke-virtual {v3}, Lׅ/bf1;->getYears()Lׅ/ki1;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    goto :goto_8

    .line 510
    :cond_19
    const/4 v0, 0x0

    .line 511
    :goto_8
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 512
    .line 513
    .line 514
    move-result v1

    .line 515
    if-eqz v1, :cond_1b

    .line 516
    .line 517
    if-eqz v0, :cond_1b

    .line 518
    .line 519
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    const-string v1, "name"

    .line 524
    .line 525
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object p1

    .line 529
    invoke-virtual {v0, v1, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 530
    .line 531
    .line 532
    move-result-object p1

    .line 533
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 534
    .line 535
    .line 536
    move-result-object p1

    .line 537
    const/4 v0, 0x2

    .line 538
    iput v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->l:I

    .line 539
    .line 540
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->r:Landroid/net/Uri;

    .line 541
    .line 542
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 543
    .line 544
    .line 545
    return-void

    .line 546
    :cond_1a
    new-instance p1, Ljava/lang/AssertionError;

    .line 547
    .line 548
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 549
    .line 550
    .line 551
    throw p1

    .line 552
    :cond_1b
    :goto_9
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const p1, 0x7f08034c

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 15
    .line 16
    .line 17
    const p1, 0x7f0d0234

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->m:Lcom/maxmpz/widget/base/FastButton;

    .line 27
    .line 28
    const v0, 0x7f08023c

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->m:Lcom/maxmpz/widget/base/FastButton;

    .line 35
    .line 36
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 37
    .line 38
    .line 39
    const p1, 0x7f0d0233

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 47
    .line 48
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->n:Lcom/maxmpz/widget/base/FastButton;

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->n:Lcom/maxmpz/widget/base/FastButton;

    .line 55
    .line 56
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->n:Lcom/maxmpz/widget/base/FastButton;

    .line 60
    .line 61
    const v1, 0x7f08093b

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 65
    .line 66
    .line 67
    const p1, 0x7f0d0232

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 75
    .line 76
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->q:Lcom/maxmpz/widget/base/FastButton;

    .line 77
    .line 78
    const/16 v1, 0x8

    .line 79
    .line 80
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    const p1, 0x7f0d02ab

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Lcom/maxmpz/widget/base/BusActionButton;

    .line 91
    .line 92
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->s:Lcom/maxmpz/widget/base/BusActionButton;

    .line 93
    .line 94
    const/4 v1, 0x4

    .line 95
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/base/BusActionButton;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    iget p1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 99
    .line 100
    invoke-static {p1}, Lׅ/ww0;->k(I)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    const/4 v1, 0x1

    .line 105
    if-nez p1, :cond_5

    .line 106
    .line 107
    sget p1, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->v:I

    .line 108
    .line 109
    if-eqz p1, :cond_1

    .line 110
    .line 111
    if-ne p1, v1, :cond_5

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_1
    sget-boolean p1, Lׅ/p31;->В:Z

    .line 115
    .line 116
    if-eqz p1, :cond_2

    .line 117
    .line 118
    new-instance p1, Landroid/content/Intent;

    .line 119
    .line 120
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 121
    .line 122
    .line 123
    const-string v2, "samsung.myfiles.intent.action.LAUNCH_MY_FILES"

    .line 124
    .line 125
    invoke-virtual {p1, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {p1, v2}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    if-eqz p1, :cond_4

    .line 137
    .line 138
    sput v1, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->v:I

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_2
    sget-boolean p1, Lׅ/p31;->х:Z

    .line 142
    .line 143
    if-eqz p1, :cond_3

    .line 144
    .line 145
    new-instance p1, Landroid/content/Intent;

    .line 146
    .line 147
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 148
    .line 149
    .line 150
    const-string v2, "com.meizu.filemanager"

    .line 151
    .line 152
    const-string v3, "com.meizu.flyme.filemanager.activity.FileManagerActivity"

    .line 153
    .line 154
    invoke-virtual {p1, v2, v3}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {p1, v2}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    if-eqz p1, :cond_4

    .line 166
    .line 167
    sput v1, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->v:I

    .line 168
    .line 169
    goto :goto_0

    .line 170
    :cond_3
    sget-boolean p1, Lׅ/p31;->x:Z

    .line 171
    .line 172
    if-eqz p1, :cond_4

    .line 173
    .line 174
    new-instance p1, Landroid/content/Intent;

    .line 175
    .line 176
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 177
    .line 178
    .line 179
    const-string v2, "com.mi.android.globalFileexplorer"

    .line 180
    .line 181
    const-string v3, "com.android.fileexplorer.FileExplorerTabActivity"

    .line 182
    .line 183
    invoke-virtual {p1, v2, v3}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-virtual {p1, v2}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    if-eqz p1, :cond_4

    .line 195
    .line 196
    sput v1, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->v:I

    .line 197
    .line 198
    :goto_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 199
    .line 200
    invoke-static {p1}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 201
    .line 202
    .line 203
    move-result p1

    .line 204
    if-nez p1, :cond_5

    .line 205
    .line 206
    const p1, 0x7f0d02d0

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 217
    .line 218
    .line 219
    goto :goto_1

    .line 220
    :cond_4
    const/4 p1, -0x1

    .line 221
    sput p1, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->v:I

    .line 222
    .line 223
    :cond_5
    :goto_1
    const p1, 0x7f0d0397

    .line 224
    .line 225
    .line 226
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    if-eqz p1, :cond_6

    .line 231
    .line 232
    iget v2, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 233
    .line 234
    invoke-static {v2}, Lׅ/ww0;->k(I)Z

    .line 235
    .line 236
    .line 237
    move-result v2

    .line 238
    if-nez v2, :cond_6

    .line 239
    .line 240
    iget-object v2, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 241
    .line 242
    if-eqz v2, :cond_6

    .line 243
    .line 244
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 248
    .line 249
    .line 250
    :cond_6
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    const-string v2, "arg1"

    .line 255
    .line 256
    invoke-virtual {p1, v2, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 257
    .line 258
    .line 259
    move-result p1

    .line 260
    if-ne p1, v1, :cond_7

    .line 261
    .line 262
    const/4 v0, 0x1

    .line 263
    :cond_7
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->u:Z

    .line 264
    .line 265
    return-void
.end method

.method public onDialogCollapsed(Z)V
    .locals 9

    .line 1
    invoke-super/range {p0 .. p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->onDialogCollapsed(Z)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->l:I

    .line 5
    .line 6
    const v2, 0x7f0d0037

    .line 7
    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-ne v0, v3, :cond_3

    .line 11
    .line 12
    iget v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 13
    .line 14
    invoke-static {v0}, Lׅ/ww0;->k(I)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-wide v4, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 21
    .line 22
    const-wide/16 v6, 0x0

    .line 23
    .line 24
    cmp-long v0, v4, v6

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    new-instance v0, Landroid/os/Bundle;

    .line 29
    .line 30
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 31
    .line 32
    .line 33
    const v2, 0x7f080241

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const-string v4, "dialog_title"

    .line 41
    .line 42
    invoke-virtual {v0, v4, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v2, "dialog_default_text"

    .line 46
    .line 47
    iget-object v4, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v0, v2, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-string v2, "dialog_text_regex"

    .line 53
    .line 54
    const-string v4, "^http[s]?://[\\w\\d.-]{6,}.*"

    .line 55
    .line 56
    invoke-virtual {v0, v2, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string v2, "dialog_check_exists"

    .line 60
    .line 61
    const/4 v4, 0x0

    .line 62
    invoke-virtual {v0, v2, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 63
    .line 64
    .line 65
    const-string v2, "dialog_default_text_versioning"

    .line 66
    .line 67
    invoke-virtual {v0, v2, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 68
    .line 69
    .line 70
    const v2, 0x7f0808bc

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    const-string v5, "dialog_ok_button"

    .line 78
    .line 79
    invoke-virtual {v0, v5, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const-string v2, "dialog_edit_mode"

    .line 83
    .line 84
    invoke-virtual {v0, v2, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    const-string v5, "RestLibrary"

    .line 92
    .line 93
    invoke-virtual {v2, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Lׅ/bf1;

    .line 98
    .line 99
    if-eqz v2, :cond_0

    .line 100
    .line 101
    invoke-virtual {v2}, Lׅ/bf1;->getStreamFiles()Lׅ/gi1;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    const-string v5, "folder_files.name"

    .line 110
    .line 111
    invoke-static {v5}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    if-eqz v5, :cond_2

    .line 116
    .line 117
    const-string v6, "dialog_edit_field"

    .line 118
    .line 119
    invoke-virtual {v0, v6, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    new-instance v5, Landroid/content/ContentValues;

    .line 123
    .line 124
    invoke-direct {v5}, Landroid/content/ContentValues;-><init>()V

    .line 125
    .line 126
    .line 127
    const/4 v6, 0x0

    .line 128
    new-instance v4, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 129
    .line 130
    iget-wide v7, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 131
    .line 132
    new-array v3, v3, [J

    .line 133
    .line 134
    aput-wide v7, v3, v6

    .line 135
    .line 136
    invoke-direct {v4, v2, v3, v5, v0}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;)V

    .line 137
    .line 138
    .line 139
    const/4 v5, 0x0

    .line 140
    const/4 v6, 0x0

    .line 141
    const-string v1, "dialogs.EditNameActivity"

    .line 142
    .line 143
    const/4 v2, 0x0

    .line 144
    const/4 v3, 0x0

    .line 145
    move-object v0, p0

    .line 146
    invoke-static/range {v0 .. v6}, Lcom/maxmpz/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 151
    .line 152
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 153
    .line 154
    .line 155
    throw v0

    .line 156
    :cond_1
    invoke-static {p0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    new-instance v5, Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 161
    .line 162
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 163
    .line 164
    iget-object v4, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 165
    .line 166
    invoke-direct {v5, v4, v2, v3}, Lcom/maxmpz/widget/player/data/IdAndPath;-><init>(Ljava/lang/String;J)V

    .line 167
    .line 168
    .line 169
    const v2, 0x7f0d005f

    .line 170
    .line 171
    .line 172
    const/4 v3, 0x0

    .line 173
    const/4 v4, 0x0

    .line 174
    move-object v1, p0

    .line 175
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 179
    .line 180
    .line 181
    return-void

    .line 182
    :cond_3
    const/4 v3, 0x2

    .line 183
    if-ne v0, v3, :cond_4

    .line 184
    .line 185
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    const/4 v4, 0x0

    .line 194
    iget-object v5, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->r:Landroid/net/Uri;

    .line 195
    .line 196
    const v2, 0x7f0d0312

    .line 197
    .line 198
    .line 199
    const/4 v3, 0x0

    .line 200
    move-object v1, p0

    .line 201
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    :cond_4
    return-void
.end method

.method public onLinkClicked(Lׅ/m02;)V
    .locals 3

    .line 1
    iget-object p1, p1, Lׅ/m02;->B:Landroid/os/Bundle;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const-string v0, "APP"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "1"

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->р()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    const-string v0, "uri"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/net/Uri;

    .line 31
    .line 32
    const-string v1, "name"

    .line 33
    .line 34
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_2

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0, v1, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :cond_2
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->r:Landroid/net/Uri;

    .line 57
    .line 58
    const/4 p1, 0x2

    .line 59
    iput p1, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->l:I

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final p()V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->t:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    :cond_0
    move-object v2, p0

    .line 16
    goto/16 :goto_1

    .line 17
    .line 18
    :cond_1
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->t:Z

    .line 20
    .line 21
    new-instance v1, Lׅ/t9;

    .line 22
    .line 23
    iget-wide v3, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 24
    .line 25
    iget-object v5, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 26
    .line 27
    iget v6, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 28
    .line 29
    move-object v2, p0

    .line 30
    invoke-direct/range {v1 .. v6}, Lׅ/t9;-><init>(Lcom/maxmpz/audioplayer/dialogs/InfoActivity;JLjava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    const v3, 0x7f0d05e4

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-static {v4}, Lׅ/yn1;->y(Landroid/view/View;)Lׅ/mm1;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    if-eqz v5, :cond_5

    .line 45
    .line 46
    iput-object v5, v1, Lׅ/t9;->K:Lׅ/mm1;

    .line 47
    .line 48
    iget-object v4, v1, Lׅ/t9;->y:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 49
    .line 50
    iget v6, v4, Lcom/maxmpz/widget/base/DialogBehavior;->f:I

    .line 51
    .line 52
    const/4 v7, 0x2

    .line 53
    const/4 v8, 0x0

    .line 54
    if-ne v6, v7, :cond_2

    .line 55
    .line 56
    move-object v6, v5

    .line 57
    check-cast v6, Lׅ/rm1;

    .line 58
    .line 59
    iget v7, v6, Lׅ/rm1;->X:I

    .line 60
    .line 61
    const v9, 0x7f0d0156

    .line 62
    .line 63
    .line 64
    if-ne v7, v9, :cond_2

    .line 65
    .line 66
    iget v6, v6, Lׅ/rm1;->B:I

    .line 67
    .line 68
    if-nez v6, :cond_2

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    const/4 v0, 0x0

    .line 72
    :goto_0
    check-cast v5, Lׅ/rm1;

    .line 73
    .line 74
    invoke-virtual {v5, v1}, Lׅ/rm1;->В(Lׅ/em1;)V

    .line 75
    .line 76
    .line 77
    const v5, 0x7f080169

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-virtual {v4, v8, v5, v1}, Lcom/maxmpz/widget/base/DialogBehavior;->О(ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 85
    .line 86
    .line 87
    const v5, 0x7f0800c0

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-virtual {v4, v5}, Lcom/maxmpz/widget/base/DialogBehavior;->C(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    if-eqz v0, :cond_6

    .line 98
    .line 99
    const v0, 0x7f0d0490

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    if-eqz v0, :cond_3

    .line 107
    .line 108
    invoke-virtual {v0, v8}, Landroid/view/View;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    :cond_3
    iget-object v0, v1, Lׅ/t9;->K:Lׅ/mm1;

    .line 112
    .line 113
    if-eqz v0, :cond_4

    .line 114
    .line 115
    check-cast v0, Lׅ/rm1;

    .line 116
    .line 117
    invoke-virtual {v0, v1}, Lׅ/rm1;->l(Lׅ/em1;)V

    .line 118
    .line 119
    .line 120
    :cond_4
    const/4 v0, 0x0

    .line 121
    iput-object v0, v1, Lׅ/t9;->K:Lׅ/mm1;

    .line 122
    .line 123
    invoke-virtual {p0, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    new-instance v3, Lׅ/Н;

    .line 128
    .line 129
    const/16 v4, 0x8

    .line 130
    .line 131
    invoke-direct {v3, v4, v1}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v3}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :cond_5
    new-instance v0, Ljava/lang/AssertionError;

    .line 139
    .line 140
    invoke-direct {v0, v4}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    throw v0

    .line 144
    :cond_6
    :goto_1
    return-void
.end method

.method public final К(Lcom/maxmpz/audioplayer/scanner/TagAndMeta;JLׅ/m22;Ljava/lang/String;Lׅ/ue;Lׅ/ls0;)V
    .locals 13

    .line 1
    move-object/from16 v1, p6

    .line 2
    .line 3
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->t:Z

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-super/range {p0 .. p7}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->К(Lcom/maxmpz/audioplayer/scanner/TagAndMeta;JLׅ/m22;Ljava/lang/String;Lׅ/ue;Lׅ/ls0;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->j:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 12
    .line 13
    iget v2, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 14
    .line 15
    invoke-static {v2}, Lׅ/ww0;->k(I)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const v3, 0x7f0d0262

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Landroid/widget/TextView;

    .line 27
    .line 28
    const/16 v4, 0x8

    .line 29
    .line 30
    const/4 v5, 0x1

    .line 31
    const/4 v6, 0x0

    .line 32
    if-nez v2, :cond_4

    .line 33
    .line 34
    iget-object v7, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v7}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    if-nez v7, :cond_4

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->hasAA()Z

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    if-eqz v7, :cond_3

    .line 47
    .line 48
    new-array v7, v5, [I

    .line 49
    .line 50
    invoke-virtual {p1, v7}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->getAAOpts([I)Landroid/graphics/BitmapFactory$Options;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-object v8, v0, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v8}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    if-nez v8, :cond_1

    .line 61
    .line 62
    iget-object v8, v0, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 63
    .line 64
    const/16 v9, 0x2f

    .line 65
    .line 66
    invoke-virtual {v8, v9}, Ljava/lang/String;->indexOf(I)I

    .line 67
    .line 68
    .line 69
    move-result v8

    .line 70
    const/4 v9, -0x1

    .line 71
    if-eq v8, v9, :cond_1

    .line 72
    .line 73
    iget-object v9, v0, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 74
    .line 75
    add-int/2addr v8, v5

    .line 76
    invoke-virtual {v9, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 81
    .line 82
    invoke-virtual {v8, v9}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    goto :goto_0

    .line 87
    :cond_1
    const-string v8, ""

    .line 88
    .line 89
    :goto_0
    iget v9, v0, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 90
    .line 91
    const-string v10, " "

    .line 92
    .line 93
    if-lez v9, :cond_2

    .line 94
    .line 95
    iget v9, v0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 96
    .line 97
    if-lez v9, :cond_2

    .line 98
    .line 99
    new-instance v9, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 102
    .line 103
    .line 104
    iget v11, v0, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 105
    .line 106
    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v11, "x"

    .line 110
    .line 111
    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    iget v0, v0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 115
    .line 116
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    aget v0, v7, v6

    .line 129
    .line 130
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    new-array v7, v5, [Ljava/lang/Object;

    .line 135
    .line 136
    aput-object v0, v7, v6

    .line 137
    .line 138
    const v0, 0x7f080244

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, v0, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    goto :goto_1

    .line 153
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 154
    .line 155
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 156
    .line 157
    .line 158
    aget v7, v7, v6

    .line 159
    .line 160
    invoke-static {v7}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    new-array v9, v5, [Ljava/lang/Object;

    .line 165
    .line 166
    aput-object v7, v9, v6

    .line 167
    .line 168
    const v7, 0x7f080271

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, v7, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    :goto_1
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 189
    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_3
    const v0, 0x7f08047c

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 200
    .line 201
    .line 202
    goto :goto_2

    .line 203
    :cond_4
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 204
    .line 205
    .line 206
    const v0, 0x7f0d0261

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 214
    .line 215
    .line 216
    :goto_2
    const-wide/16 v7, 0x0

    .line 217
    .line 218
    if-eqz v1, :cond_6

    .line 219
    .line 220
    const v0, 0x7f0d0609

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    check-cast v0, Landroid/widget/TextView;

    .line 228
    .line 229
    iget v3, v1, Lׅ/ue;->А:I

    .line 230
    .line 231
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 236
    .line 237
    .line 238
    iget-wide v3, v1, Lׅ/ue;->B:J

    .line 239
    .line 240
    const v0, 0x7f0d060a

    .line 241
    .line 242
    .line 243
    cmp-long v9, v3, v7

    .line 244
    .line 245
    if-eqz v9, :cond_5

    .line 246
    .line 247
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    check-cast v0, Landroid/widget/TextView;

    .line 252
    .line 253
    iget-wide v3, v1, Lׅ/ue;->B:J

    .line 254
    .line 255
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 256
    .line 257
    .line 258
    move-result-wide v9

    .line 259
    const-wide/16 v11, 0x3e8

    .line 260
    .line 261
    const/high16 v1, 0x40000

    .line 262
    .line 263
    move-wide p1, v3

    .line 264
    move-wide/from16 p3, v9

    .line 265
    .line 266
    move-wide/from16 p5, v11

    .line 267
    .line 268
    const/high16 p7, 0x40000

    .line 269
    .line 270
    invoke-static/range {p1 .. p7}, Landroid/text/format/DateUtils;->getRelativeTimeSpanString(JJJI)Ljava/lang/CharSequence;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 275
    .line 276
    .line 277
    goto :goto_3

    .line 278
    :cond_5
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    check-cast v0, Landroid/widget/TextView;

    .line 283
    .line 284
    const-string v1, "-"

    .line 285
    .line 286
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 287
    .line 288
    .line 289
    goto :goto_3

    .line 290
    :cond_6
    const v0, 0x7f0d0608

    .line 291
    .line 292
    .line 293
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 298
    .line 299
    .line 300
    :goto_3
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->m:Lcom/maxmpz/widget/base/FastButton;

    .line 301
    .line 302
    iget v1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 303
    .line 304
    iget-object v3, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 305
    .line 306
    sget-object v4, Lׅ/z30;->Р:Lׅ/es2;

    .line 307
    .line 308
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    .line 310
    .line 311
    invoke-static {v1}, Lׅ/es2;->X(I)Lׅ/z30;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    if-eqz v1, :cond_7

    .line 316
    .line 317
    iget-boolean v1, v1, Lׅ/z30;->x:Z

    .line 318
    .line 319
    goto :goto_4

    .line 320
    :cond_7
    const/4 v1, 0x0

    .line 321
    :goto_4
    if-eqz v1, :cond_8

    .line 322
    .line 323
    invoke-static {v3}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    if-nez v1, :cond_8

    .line 328
    .line 329
    const/4 v1, 0x1

    .line 330
    goto :goto_5

    .line 331
    :cond_8
    const/4 v1, 0x0

    .line 332
    :goto_5
    if-nez v1, :cond_a

    .line 333
    .line 334
    if-nez v2, :cond_a

    .line 335
    .line 336
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/BaseDialogActivity;->d:Z

    .line 337
    .line 338
    if-eqz v1, :cond_9

    .line 339
    .line 340
    goto :goto_6

    .line 341
    :cond_9
    const/4 v1, 0x0

    .line 342
    goto :goto_7

    .line 343
    :cond_a
    :goto_6
    const/4 v1, 0x1

    .line 344
    :goto_7
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 345
    .line 346
    .line 347
    if-eqz v2, :cond_b

    .line 348
    .line 349
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->m:Lcom/maxmpz/widget/base/FastButton;

    .line 350
    .line 351
    const v1, 0x7f080241

    .line 352
    .line 353
    .line 354
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 355
    .line 356
    .line 357
    :cond_b
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->s:Lcom/maxmpz/widget/base/BusActionButton;

    .line 358
    .line 359
    if-eqz v0, :cond_c

    .line 360
    .line 361
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 362
    .line 363
    cmp-long v3, v1, v7

    .line 364
    .line 365
    if-lez v3, :cond_c

    .line 366
    .line 367
    invoke-virtual {v0, v6}, Lcom/maxmpz/widget/base/BusActionButton;->setVisibility(I)V

    .line 368
    .line 369
    .line 370
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->s:Lcom/maxmpz/widget/base/BusActionButton;

    .line 371
    .line 372
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 373
    .line 374
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    iget-object v0, v0, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 379
    .line 380
    iput-object v1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 381
    .line 382
    :cond_c
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->n:Lcom/maxmpz/widget/base/FastButton;

    .line 383
    .line 384
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 385
    .line 386
    .line 387
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->q:Lcom/maxmpz/widget/base/FastButton;

    .line 388
    .line 389
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 390
    .line 391
    .line 392
    return-void
.end method

.method public final Н()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->t:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->u:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->u:Z

    .line 12
    .line 13
    iget v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 14
    .line 15
    invoke-static {v0}, Lׅ/ww0;->k(I)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/InfoActivity;->p()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x1

    .line 34
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/DialogBehavior;->о(Z)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final р()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-static {v0}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    :try_start_0
    invoke-static {p0, v0}, Lׅ/fk1;->H(Landroid/content/Context;Ljava/lang/String;)Landroid/content/pm/ApplicationInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    new-instance v2, Landroid/content/Intent;

    .line 18
    .line 19
    const-string v3, "android.intent.action.MAIN"

    .line 20
    .line 21
    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, v1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v2, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-string v2, "android.intent.category.LAUNCHER"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    const-string v2, "src"

    .line 36
    .line 37
    const-string v3, "info_tags"

    .line 38
    .line 39
    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    const-string v2, "pak"

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const/4 v3, 0x0

    .line 56
    invoke-virtual {v2, v1, v3}, Landroid/content/pm/PackageManager;->resolveActivity(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    if-eqz v2, :cond_0

    .line 61
    .line 62
    new-instance v3, Landroid/content/ComponentName;

    .line 63
    .line 64
    iget-object v2, v2, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 65
    .line 66
    iget-object v4, v2, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 67
    .line 68
    iget-object v2, v2, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 69
    .line 70
    invoke-direct {v3, v4, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :catchall_0
    move-exception v0

    .line 78
    goto :goto_4

    .line 79
    :cond_0
    :goto_0
    new-instance v2, Lׅ/gk1;

    .line 80
    .line 81
    invoke-direct {v2}, Lׅ/gk1;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    .line 84
    :try_start_1
    invoke-virtual {v2, p0, v0}, Lׅ/gk1;->K(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-eqz v0, :cond_1

    .line 89
    .line 90
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :catchall_1
    move-exception v0

    .line 95
    goto :goto_2

    .line 96
    :cond_1
    :goto_1
    :try_start_2
    invoke-virtual {v2}, Lׅ/gk1;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 97
    .line 98
    .line 99
    :try_start_3
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_3
    .catch Landroid/content/ActivityNotFoundException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 100
    .line 101
    .line 102
    goto :goto_5

    .line 103
    :catch_0
    const/4 v0, 0x0

    .line 104
    :try_start_4
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 108
    .line 109
    .line 110
    goto :goto_5

    .line 111
    :goto_2
    :try_start_5
    invoke-virtual {v2}, Lׅ/gk1;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 112
    .line 113
    .line 114
    goto :goto_3

    .line 115
    :catchall_2
    move-exception v1

    .line 116
    :try_start_6
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 117
    .line 118
    .line 119
    :goto_3
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 120
    :goto_4
    const-string v1, "InfoActivity"

    .line 121
    .line 122
    const-string v2, ""

    .line 123
    .line 124
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 125
    .line 126
    .line 127
    :cond_2
    :goto_5
    return-void
.end method
