.class public abstract Lׅ/de;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public B:Lcom/auris/preference/PrefSearchIndexer;

.field public final А:Landroid/util/TypedValue;

.field public final В:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/TypedValue;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/de;->А:Landroid/util/TypedValue;

    .line 10
    .line 11
    iput-object p1, p0, Lׅ/de;->В:Landroid/content/Context;

    .line 12
    .line 13
    return-void
.end method

.method public static B(Ljava/lang/String;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_4

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x4

    .line 9
    if-ge v1, v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :cond_1
    const-string v2, "%"

    .line 14
    .line 15
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, -0x1

    .line 20
    if-eq v1, v2, :cond_3

    .line 21
    .line 22
    add-int/lit8 v3, v1, 0x1

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-ge v3, v4, :cond_3

    .line 29
    .line 30
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const/16 v4, 0x25

    .line 35
    .line 36
    if-eq v3, v4, :cond_2

    .line 37
    .line 38
    const/16 v4, 0x20

    .line 39
    .line 40
    if-eq v3, v4, :cond_2

    .line 41
    .line 42
    return v0

    .line 43
    :cond_2
    add-int/lit8 v1, v1, 0x2

    .line 44
    .line 45
    if-ne v1, v2, :cond_1

    .line 46
    .line 47
    :cond_3
    const/4 p0, 0x1

    .line 48
    return p0

    .line 49
    :cond_4
    :goto_0
    return v0
.end method

.method public static х(Landroid/content/res/TypedArray;IZ)Z
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return p2

    .line 8
    :cond_0
    iget v0, v0, Landroid/util/TypedValue;->type:I

    .line 9
    .line 10
    const/16 v1, 0x12

    .line 11
    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, p1, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    const-string p1, "uni"

    .line 33
    .line 34
    invoke-static {p0, p1}, Lׅ/hz;->В(Ljava/lang/String;Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_4

    .line 39
    .line 40
    const-string p1, "pa"

    .line 41
    .line 42
    invoke-static {p0, p1}, Lׅ/hz;->В(Ljava/lang/String;Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_3

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 50
    return p0

    .line 51
    :cond_4
    :goto_1
    const/4 p0, 0x1

    .line 52
    return p0
.end method


# virtual methods
.method public final A(Ljava/lang/String;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;Ljava/lang/String;)V
    .locals 11

    .line 1
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    :goto_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x3

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-le v3, v0, :cond_9

    .line 17
    .line 18
    :cond_0
    const/4 v3, 0x1

    .line 19
    if-eq v1, v3, :cond_9

    .line 20
    .line 21
    const/4 v4, 0x2

    .line 22
    if-eq v1, v4, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    :goto_1
    move-object v7, v1

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    const-string v1, ""

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :goto_2
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/4 v5, -0x1

    .line 41
    sparse-switch v1, :sswitch_data_0

    .line 42
    .line 43
    .line 44
    :goto_3
    const/4 v4, -0x1

    .line 45
    goto :goto_4

    .line 46
    :sswitch_0
    const-string v1, "PreferenceCategory"

    .line 47
    .line 48
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_3

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_3
    const/4 v4, 0x3

    .line 56
    goto :goto_4

    .line 57
    :sswitch_1
    const-string v1, "extra"

    .line 58
    .line 59
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-nez v1, :cond_6

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :sswitch_2
    const-string v1, "com.auris.audioplayer.preference.RawTextPreference"

    .line 67
    .line 68
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_4

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    const/4 v4, 0x1

    .line 76
    goto :goto_4

    .line 77
    :sswitch_3
    const-string v1, "intent"

    .line 78
    .line 79
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_5

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_5
    const/4 v4, 0x0

    .line 87
    :cond_6
    :goto_4
    packed-switch v4, :pswitch_data_0

    .line 88
    .line 89
    .line 90
    const/4 v10, 0x0

    .line 91
    move-object v5, p0

    .line 92
    move-object v6, p1

    .line 93
    move-object v8, p3

    .line 94
    move-object v9, p4

    .line 95
    invoke-virtual/range {v5 .. v10}, Lׅ/de;->А(Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;Ljava/lang/String;Z)V

    .line 96
    .line 97
    .line 98
    goto :goto_5

    .line 99
    :pswitch_0
    move-object v6, p1

    .line 100
    move-object v8, p3

    .line 101
    move-object v9, p4

    .line 102
    :goto_5
    invoke-virtual {p0, v6, p2, v8, v9}, Lׅ/de;->A(Ljava/lang/String;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    goto :goto_6

    .line 106
    :pswitch_1
    move-object v6, p1

    .line 107
    move-object v8, p3

    .line 108
    move-object v9, p4

    .line 109
    const/4 v10, 0x1

    .line 110
    move-object v5, p0

    .line 111
    invoke-virtual/range {v5 .. v10}, Lׅ/de;->А(Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;Ljava/lang/String;Z)V

    .line 112
    .line 113
    .line 114
    goto :goto_6

    .line 115
    :pswitch_2
    move-object v6, p1

    .line 116
    move-object v8, p3

    .line 117
    move-object v9, p4

    .line 118
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    :cond_7
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 123
    .line 124
    .line 125
    move-result p3

    .line 126
    if-eq p3, v3, :cond_8

    .line 127
    .line 128
    if-ne p3, v2, :cond_7

    .line 129
    .line 130
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 131
    .line 132
    .line 133
    move-result p3

    .line 134
    if-gt p3, p1, :cond_7

    .line 135
    .line 136
    :cond_8
    :goto_6
    move-object p1, v6

    .line 137
    move-object p3, v8

    .line 138
    move-object p4, v9

    .line 139
    goto/16 :goto_0

    .line 140
    .line 141
    :cond_9
    return-void

    .line 142
    nop

    .line 143
    :sswitch_data_0
    .sparse-switch
        -0x468ec964 -> :sswitch_3
        -0x1febbc1e -> :sswitch_2
        0x5c79410 -> :sswitch_1
        0x79ac8f19 -> :sswitch_0
    .end sparse-switch

    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method

.method public indexXml(Landroid/content/res/XmlResourceParser;Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2, p1, p4, p5}, Lׅ/de;->A(Ljava/lang/String;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public insertIndexEntry(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/de;->B:Lcom/auris/preference/PrefSearchIndexer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move-object v5, p5

    .line 10
    move v6, p6

    .line 11
    move v7, p7

    .line 12
    invoke-virtual/range {v0 .. v7}, Lcom/auris/preference/PrefSearchIndexer;->insertIndexEntry(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public setPartialReindex(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lׅ/de;->A:Z

    .line 2
    .line 3
    return-void
.end method

.method public final А(Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;Ljava/lang/String;Z)V
    .locals 10

    .line 1
    iget-object p2, p0, Lׅ/de;->А:Landroid/util/TypedValue;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/de;->В:Landroid/content/Context;

    .line 4
    .line 5
    sget-object v1, Lׅ/wa1;->E:[I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, p3, v1, v2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    const/16 v0, 0x8

    .line 13
    .line 14
    :try_start_0
    invoke-static {p3, v0, p5}, Lׅ/de;->х(Landroid/content/res/TypedArray;IZ)Z

    .line 15
    .line 16
    .line 17
    move-result p5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    if-eqz p5, :cond_0

    .line 19
    .line 20
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const/4 p5, 0x1

    .line 25
    :try_start_1
    invoke-virtual {p3, p5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    const/4 v0, 0x2

    .line 30
    invoke-virtual {p3, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    invoke-static {v7}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_a

    .line 39
    .line 40
    invoke-static {v6}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    goto/16 :goto_6

    .line 47
    .line 48
    :cond_1
    const/4 v1, 0x5

    .line 49
    invoke-virtual {p3, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const/4 v3, 0x0

    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    const-string v4, "://"

    .line 57
    .line 58
    invoke-virtual {v1, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_2

    .line 63
    .line 64
    move-object v1, v3

    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    move-object p1, v0

    .line 68
    goto/16 :goto_7

    .line 69
    .line 70
    :cond_2
    :goto_0
    const/4 v4, 0x7

    .line 71
    invoke-virtual {p3, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    if-nez v4, :cond_5

    .line 76
    .line 77
    const/4 v4, 0x4

    .line 78
    invoke-virtual {p3, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    const/4 v5, 0x6

    .line 83
    invoke-virtual {p3, v5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-static {v5}, Lׅ/de;->B(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    if-nez v8, :cond_3

    .line 92
    .line 93
    move-object v5, v3

    .line 94
    :cond_3
    invoke-static {v4}, Lׅ/de;->B(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    if-nez v8, :cond_4

    .line 99
    .line 100
    const/4 v4, 0x3

    .line 101
    invoke-virtual {p3, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-static {v4}, Lׅ/de;->B(Ljava/lang/String;)Z

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    if-nez v8, :cond_4

    .line 110
    .line 111
    move-object v4, v5

    .line 112
    goto :goto_1

    .line 113
    :cond_4
    move-object v3, v5

    .line 114
    :goto_1
    if-eqz v4, :cond_5

    .line 115
    .line 116
    if-eqz v3, :cond_5

    .line 117
    .line 118
    new-instance v5, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v4, "\n"

    .line 127
    .line 128
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    :cond_5
    move-object v8, v4

    .line 139
    invoke-virtual {p3, v2, p2}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    if-eqz v3, :cond_8

    .line 144
    .line 145
    iget v3, p2, Landroid/util/TypedValue;->type:I

    .line 146
    .line 147
    if-eq v3, v0, :cond_6

    .line 148
    .line 149
    if-ne v3, p5, :cond_8

    .line 150
    .line 151
    :cond_6
    iget p5, p2, Landroid/util/TypedValue;->resourceId:I

    .line 152
    .line 153
    if-eqz p5, :cond_7

    .line 154
    .line 155
    move v2, p5

    .line 156
    goto :goto_2

    .line 157
    :cond_7
    iget p2, p2, Landroid/util/TypedValue;->data:I

    .line 158
    .line 159
    move v2, p2

    .line 160
    :goto_2
    move v9, v2

    .line 161
    goto :goto_3

    .line 162
    :cond_8
    const/4 v9, 0x0

    .line 163
    :goto_3
    if-eqz v1, :cond_9

    .line 164
    .line 165
    move-object v4, v1

    .line 166
    :goto_4
    move-object v3, p0

    .line 167
    move-object v5, p4

    .line 168
    goto :goto_5

    .line 169
    :cond_9
    move-object v4, p1

    .line 170
    goto :goto_4

    .line 171
    :goto_5
    invoke-virtual/range {v3 .. v9}, Lׅ/de;->В(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 172
    .line 173
    .line 174
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :cond_a
    :goto_6
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 179
    .line 180
    .line 181
    return-void

    .line 182
    :goto_7
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 183
    .line 184
    .line 185
    throw p1
.end method

.method public В(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 8

    .line 1
    const/4 v7, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move v6, p6

    .line 9
    invoke-virtual/range {v0 .. v7}, Lׅ/de;->insertIndexEntry(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
