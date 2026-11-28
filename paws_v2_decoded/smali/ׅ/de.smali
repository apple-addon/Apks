.class public abstract Lׅ/de;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public B:Lcom/maxmpz/preference/PrefSearchIndexer;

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

.method public static Х(ILjava/lang/String;)Z
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    goto/16 :goto_8

    .line 5
    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_e

    .line 12
    .line 13
    const/16 v2, 0x2c

    .line 14
    .line 15
    invoke-virtual {p1, v2, v1}, Ljava/lang/String;->indexOf(II)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-gez v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    :cond_1
    add-int/lit8 v3, v2, 0x1

    .line 26
    .line 27
    :goto_1
    const/16 v4, 0x20

    .line 28
    .line 29
    if-ge v1, v2, :cond_2

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-gt v5, v4, :cond_2

    .line 36
    .line 37
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    :goto_2
    if-le v2, v1, :cond_3

    .line 41
    .line 42
    add-int/lit8 v5, v2, -0x1

    .line 43
    .line 44
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-gt v5, v4, :cond_3

    .line 49
    .line 50
    add-int/lit8 v2, v2, -0x1

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_3
    if-ne v1, v2, :cond_4

    .line 54
    .line 55
    goto :goto_7

    .line 56
    :cond_4
    add-int/lit8 v4, v2, -0x1

    .line 57
    .line 58
    invoke-virtual {p1, v4}, Ljava/lang/String;->charAt(I)C

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    const/16 v5, 0x2d

    .line 63
    .line 64
    const/16 v6, 0x2b

    .line 65
    .line 66
    if-eq v4, v6, :cond_5

    .line 67
    .line 68
    if-ne v4, v5, :cond_6

    .line 69
    .line 70
    :cond_5
    add-int/lit8 v2, v2, -0x1

    .line 71
    .line 72
    :cond_6
    const/4 v7, 0x1

    .line 73
    if-ge v1, v2, :cond_7

    .line 74
    .line 75
    const/4 v8, 0x1

    .line 76
    goto :goto_3

    .line 77
    :cond_7
    const/4 v8, 0x0

    .line 78
    :goto_3
    const/4 v9, 0x0

    .line 79
    :goto_4
    if-ge v1, v2, :cond_a

    .line 80
    .line 81
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    add-int/lit8 v10, v10, -0x30

    .line 86
    .line 87
    if-ltz v10, :cond_9

    .line 88
    .line 89
    const/16 v11, 0x9

    .line 90
    .line 91
    if-gt v10, v11, :cond_9

    .line 92
    .line 93
    const v11, 0x7fffffff

    .line 94
    .line 95
    .line 96
    sub-int/2addr v11, v10

    .line 97
    div-int/lit8 v11, v11, 0xa

    .line 98
    .line 99
    if-le v9, v11, :cond_8

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_8
    mul-int/lit8 v9, v9, 0xa

    .line 103
    .line 104
    add-int/2addr v9, v10

    .line 105
    add-int/lit8 v1, v1, 0x1

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_9
    :goto_5
    const/4 v8, 0x0

    .line 109
    :cond_a
    if-eqz v8, :cond_d

    .line 110
    .line 111
    if-lez v9, :cond_d

    .line 112
    .line 113
    if-ne v4, v6, :cond_b

    .line 114
    .line 115
    if-lt p0, v9, :cond_d

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_b
    if-ne v4, v5, :cond_c

    .line 119
    .line 120
    if-gt p0, v9, :cond_d

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_c
    if-ne p0, v9, :cond_d

    .line 124
    .line 125
    :goto_6
    return v7

    .line 126
    :cond_d
    :goto_7
    move v1, v3

    .line 127
    goto :goto_0

    .line 128
    :cond_e
    :goto_8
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
    invoke-static {p0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    invoke-static {p0, p1}, Lׅ/ux;->В(Ljava/lang/String;Ljava/lang/String;)Z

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
    invoke-static {p0, p1}, Lׅ/ux;->В(Ljava/lang/String;Ljava/lang/String;)Z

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
    const-string v1, "com.maxmpz.audioplayer.preference.RawTextPreference"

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
    iget-object v0, p0, Lׅ/de;->B:Lcom/maxmpz/preference/PrefSearchIndexer;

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
    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/preference/PrefSearchIndexer;->insertIndexEntry(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V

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
    sget-object v1, Lׅ/m91;->G:[I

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

    .line 18
    if-nez p5, :cond_b

    .line 19
    .line 20
    const/16 p5, 0x9

    .line 21
    .line 22
    invoke-virtual {p3, p5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p5

    .line 26
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 27
    .line 28
    invoke-static {v0, p5}, Lׅ/de;->Х(ILjava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result p5

    .line 32
    if-eqz p5, :cond_0

    .line 33
    .line 34
    goto/16 :goto_7

    .line 35
    .line 36
    :cond_0
    const/4 p5, 0x1

    .line 37
    invoke-virtual {p3, p5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    const/4 v0, 0x2

    .line 42
    invoke-virtual {p3, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_a

    .line 51
    .line 52
    invoke-static {v6}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    goto/16 :goto_6

    .line 59
    .line 60
    :cond_1
    const/4 v1, 0x5

    .line 61
    invoke-virtual {p3, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const/4 v3, 0x0

    .line 66
    if-eqz v1, :cond_2

    .line 67
    .line 68
    const-string v4, "://"

    .line 69
    .line 70
    invoke-virtual {v1, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-eqz v4, :cond_2

    .line 75
    .line 76
    move-object v1, v3

    .line 77
    goto :goto_0

    .line 78
    :catchall_0
    move-exception v0

    .line 79
    move-object p1, v0

    .line 80
    goto/16 :goto_8

    .line 81
    .line 82
    :cond_2
    :goto_0
    const/4 v4, 0x7

    .line 83
    invoke-virtual {p3, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    if-nez v4, :cond_5

    .line 88
    .line 89
    const/4 v4, 0x4

    .line 90
    invoke-virtual {p3, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    const/4 v5, 0x6

    .line 95
    invoke-virtual {p3, v5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    invoke-static {v5}, Lׅ/de;->B(Ljava/lang/String;)Z

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    if-nez v8, :cond_3

    .line 104
    .line 105
    move-object v5, v3

    .line 106
    :cond_3
    invoke-static {v4}, Lׅ/de;->B(Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    if-nez v8, :cond_4

    .line 111
    .line 112
    const/4 v4, 0x3

    .line 113
    invoke-virtual {p3, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    invoke-static {v4}, Lׅ/de;->B(Ljava/lang/String;)Z

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    if-nez v8, :cond_4

    .line 122
    .line 123
    move-object v4, v5

    .line 124
    goto :goto_1

    .line 125
    :cond_4
    move-object v3, v5

    .line 126
    :goto_1
    if-eqz v4, :cond_5

    .line 127
    .line 128
    if-eqz v3, :cond_5

    .line 129
    .line 130
    new-instance v5, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string v4, "\n"

    .line 139
    .line 140
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    :cond_5
    move-object v8, v4

    .line 151
    invoke-virtual {p3, v2, p2}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    if-eqz v3, :cond_8

    .line 156
    .line 157
    iget v3, p2, Landroid/util/TypedValue;->type:I

    .line 158
    .line 159
    if-eq v3, v0, :cond_6

    .line 160
    .line 161
    if-ne v3, p5, :cond_8

    .line 162
    .line 163
    :cond_6
    iget p5, p2, Landroid/util/TypedValue;->resourceId:I

    .line 164
    .line 165
    if-eqz p5, :cond_7

    .line 166
    .line 167
    move v2, p5

    .line 168
    goto :goto_2

    .line 169
    :cond_7
    iget p2, p2, Landroid/util/TypedValue;->data:I

    .line 170
    .line 171
    move v2, p2

    .line 172
    :goto_2
    move v9, v2

    .line 173
    goto :goto_3

    .line 174
    :cond_8
    const/4 v9, 0x0

    .line 175
    :goto_3
    if-eqz v1, :cond_9

    .line 176
    .line 177
    move-object v4, v1

    .line 178
    :goto_4
    move-object v3, p0

    .line 179
    move-object v5, p4

    .line 180
    goto :goto_5

    .line 181
    :cond_9
    move-object v4, p1

    .line 182
    goto :goto_4

    .line 183
    :goto_5
    invoke-virtual/range {v3 .. v9}, Lׅ/de;->В(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 184
    .line 185
    .line 186
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :cond_a
    :goto_6
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    :cond_b
    :goto_7
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :goto_8
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 199
    .line 200
    .line 201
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
