.class public Lcom/apple/android/music/model/Credits;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"


# instance fields
.field private credits:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;>;"
        }
    .end annotation
.end field

.field private detailTextStyle:Landroid/text/style/TextAppearanceSpan;

.field private title:Ljava/lang/String;

.field private titleTextStyle:Landroid/text/style/TextAppearanceSpan;


# direct methods
.method public constructor <init>(Ljava/util/Map;Ljava/lang/String;Landroid/text/style/TextAppearanceSpan;Landroid/text/style/TextAppearanceSpan;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;>;",
            "Ljava/lang/String;",
            "Landroid/text/style/TextAppearanceSpan;",
            "Landroid/text/style/TextAppearanceSpan;",
            ")V"
        }
    .end annotation

    .line 1
    const/16 v0, 0x1c

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/model/Credits;->credits:Ljava/util/Map;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/model/Credits;->titleTextStyle:Landroid/text/style/TextAppearanceSpan;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/model/Credits;->detailTextStyle:Landroid/text/style/TextAppearanceSpan;

    .line 11
    .line 12
    invoke-virtual {p0, p2}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private static UppercaseFirstLetters(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    array-length v3, p0

    .line 9
    if-ge v2, v3, :cond_2

    .line 10
    .line 11
    aget-char v3, p0, v2

    .line 12
    .line 13
    invoke-static {v3}, Ljava/lang/Character;->isLetter(C)Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    aget-char v0, p0, v2

    .line 22
    .line 23
    invoke-static {v0}, Ljava/lang/Character;->toUpperCase(C)C

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    aput-char v0, p0, v2

    .line 28
    .line 29
    :cond_0
    move v0, v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    aget-char v0, p0, v2

    .line 32
    .line 33
    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    new-instance v0, Ljava/lang/String;

    .line 41
    .line 42
    invoke-direct {v0, p0}, Ljava/lang/String;-><init>([C)V

    .line 43
    .line 44
    .line 45
    return-object v0
.end method

.method private getCastAndCrewSpannable(Z)Landroid/text/SpannableStringBuilder;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Landroid/text/SpannableStringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, v0, Lcom/apple/android/music/model/Credits;->credits:Ljava/util/Map;

    .line 9
    .line 10
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    div-int/lit8 v3, v2, 0x2

    .line 15
    .line 16
    sub-int/2addr v2, v3

    .line 17
    iget-object v3, v0, Lcom/apple/android/music/model/Credits;->credits:Ljava/util/Map;

    .line 18
    .line 19
    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, 0x1

    .line 28
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eqz v5, :cond_4

    .line 33
    .line 34
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    check-cast v5, Ljava/util/Map$Entry;

    .line 39
    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    if-le v4, v2, :cond_2

    .line 43
    .line 44
    goto/16 :goto_3

    .line 45
    .line 46
    :cond_0
    if-gt v4, v2, :cond_2

    .line 47
    .line 48
    :cond_1
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    new-instance v6, Landroid/text/style/TextAppearanceSpan;

    .line 52
    .line 53
    iget-object v7, v0, Lcom/apple/android/music/model/Credits;->titleTextStyle:Landroid/text/style/TextAppearanceSpan;

    .line 54
    .line 55
    invoke-virtual {v7}, Landroid/text/style/TextAppearanceSpan;->getFamily()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    iget-object v8, v0, Lcom/apple/android/music/model/Credits;->titleTextStyle:Landroid/text/style/TextAppearanceSpan;

    .line 60
    .line 61
    invoke-virtual {v8}, Landroid/text/style/TextAppearanceSpan;->getTextStyle()I

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    iget-object v9, v0, Lcom/apple/android/music/model/Credits;->titleTextStyle:Landroid/text/style/TextAppearanceSpan;

    .line 66
    .line 67
    invoke-virtual {v9}, Landroid/text/style/TextAppearanceSpan;->getTextSize()I

    .line 68
    .line 69
    .line 70
    move-result v9

    .line 71
    iget-object v10, v0, Lcom/apple/android/music/model/Credits;->titleTextStyle:Landroid/text/style/TextAppearanceSpan;

    .line 72
    .line 73
    invoke-virtual {v10}, Landroid/text/style/TextAppearanceSpan;->getTextColor()Landroid/content/res/ColorStateList;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    iget-object v11, v0, Lcom/apple/android/music/model/Credits;->titleTextStyle:Landroid/text/style/TextAppearanceSpan;

    .line 78
    .line 79
    invoke-virtual {v11}, Landroid/text/style/TextAppearanceSpan;->getLinkTextColor()Landroid/content/res/ColorStateList;

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    invoke-direct/range {v6 .. v11}, Landroid/text/style/TextAppearanceSpan;-><init>(Ljava/lang/String;IILandroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;)V

    .line 84
    .line 85
    .line 86
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    check-cast v7, Ljava/util/List;

    .line 91
    .line 92
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    if-lez v7, :cond_1

    .line 97
    .line 98
    new-instance v7, Landroid/text/SpannableString;

    .line 99
    .line 100
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    check-cast v8, Ljava/lang/String;

    .line 105
    .line 106
    invoke-static {v8}, Lcom/apple/android/music/model/Credits;->UppercaseFirstLetters(Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    invoke-direct {v7, v8}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v7}, Landroid/text/SpannableString;->length()I

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    const/4 v9, 0x0

    .line 118
    const/16 v10, 0x21

    .line 119
    .line 120
    invoke-virtual {v7, v6, v9, v8, v10}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v6, "\n"

    .line 127
    .line 128
    invoke-virtual {v1, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    check-cast v5, Ljava/util/List;

    .line 136
    .line 137
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v7

    .line 145
    if-eqz v7, :cond_3

    .line 146
    .line 147
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    check-cast v7, Lcom/apple/android/music/model/Link;

    .line 152
    .line 153
    new-instance v11, Landroid/text/style/TextAppearanceSpan;

    .line 154
    .line 155
    iget-object v8, v0, Lcom/apple/android/music/model/Credits;->detailTextStyle:Landroid/text/style/TextAppearanceSpan;

    .line 156
    .line 157
    invoke-virtual {v8}, Landroid/text/style/TextAppearanceSpan;->getFamily()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v12

    .line 161
    iget-object v8, v0, Lcom/apple/android/music/model/Credits;->detailTextStyle:Landroid/text/style/TextAppearanceSpan;

    .line 162
    .line 163
    invoke-virtual {v8}, Landroid/text/style/TextAppearanceSpan;->getTextStyle()I

    .line 164
    .line 165
    .line 166
    move-result v13

    .line 167
    iget-object v8, v0, Lcom/apple/android/music/model/Credits;->detailTextStyle:Landroid/text/style/TextAppearanceSpan;

    .line 168
    .line 169
    invoke-virtual {v8}, Landroid/text/style/TextAppearanceSpan;->getTextSize()I

    .line 170
    .line 171
    .line 172
    move-result v14

    .line 173
    iget-object v8, v0, Lcom/apple/android/music/model/Credits;->detailTextStyle:Landroid/text/style/TextAppearanceSpan;

    .line 174
    .line 175
    invoke-virtual {v8}, Landroid/text/style/TextAppearanceSpan;->getTextColor()Landroid/content/res/ColorStateList;

    .line 176
    .line 177
    .line 178
    move-result-object v15

    .line 179
    iget-object v8, v0, Lcom/apple/android/music/model/Credits;->detailTextStyle:Landroid/text/style/TextAppearanceSpan;

    .line 180
    .line 181
    invoke-virtual {v8}, Landroid/text/style/TextAppearanceSpan;->getLinkTextColor()Landroid/content/res/ColorStateList;

    .line 182
    .line 183
    .line 184
    move-result-object v16

    .line 185
    invoke-direct/range {v11 .. v16}, Landroid/text/style/TextAppearanceSpan;-><init>(Ljava/lang/String;IILandroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;)V

    .line 186
    .line 187
    .line 188
    new-instance v8, Landroid/text/SpannableString;

    .line 189
    .line 190
    invoke-virtual {v7}, Lcom/apple/android/music/model/Link;->getTitle()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    invoke-direct {v8, v7}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v8}, Landroid/text/SpannableString;->length()I

    .line 198
    .line 199
    .line 200
    move-result v7

    .line 201
    invoke-virtual {v8, v11, v9, v7, v10}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v1, v8}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v1, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 208
    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_3
    invoke-virtual {v1, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 212
    .line 213
    .line 214
    goto/16 :goto_1

    .line 215
    .line 216
    :cond_4
    :goto_3
    return-object v1
.end method


# virtual methods
.method public getCaption()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Credits;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLeftCrew()Landroid/text/SpannableStringBuilder;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/Credits;->getCastAndCrewSpannable(Z)Landroid/text/SpannableStringBuilder;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public getRightCrew()Landroid/text/SpannableStringBuilder;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/Credits;->getCastAndCrewSpannable(Z)Landroid/text/SpannableStringBuilder;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/Credits;->getLeftCrew()Landroid/text/SpannableStringBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/text/SpannableStringBuilder;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public isExplicit()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
