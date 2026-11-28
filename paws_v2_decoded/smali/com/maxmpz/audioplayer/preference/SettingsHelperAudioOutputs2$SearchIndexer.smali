.class public final Lcom/maxmpz/audioplayer/preference/SettingsHelperAudioOutputs2$SearchIndexer;
.super Lׅ/de;
.source "_"


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/de;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public indexXml(Landroid/content/res/XmlResourceParser;Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;Ljava/lang/String;)V
    .locals 16

    .line 1
    sget-object v0, Lׅ/z10;->Н:Lׅ/z10;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lׅ/z10;->i()Ljava/util/ArrayList;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    :cond_0
    :goto_0
    if-ge v3, v1, :cond_6

    .line 17
    .line 18
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    add-int/lit8 v3, v3, 0x1

    .line 23
    .line 24
    check-cast v4, Ljava/lang/String;

    .line 25
    .line 26
    const/16 v5, 0x5f

    .line 27
    .line 28
    const/4 v6, 0x6

    .line 29
    invoke-static {v4, v5, v2, v6}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    const/4 v6, 0x0

    .line 34
    if-lez v5, :cond_2

    .line 35
    .line 36
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    add-int/lit8 v7, v7, -0x1

    .line 41
    .line 42
    if-ne v5, v7, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    invoke-virtual {v4, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    invoke-static {v7}, Lׅ/cz0;->X(Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    if-gez v7, :cond_3

    .line 54
    .line 55
    :cond_2
    :goto_1
    move-object v12, v6

    .line 56
    goto :goto_2

    .line 57
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 58
    .line 59
    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    if-eqz v7, :cond_4

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_4
    move-object v12, v5

    .line 71
    :goto_2
    if-eqz v12, :cond_0

    .line 72
    .line 73
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-nez v5, :cond_5

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_5
    const-string v5, "profile_"

    .line 81
    .line 82
    invoke-static {v5, v4}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v11

    .line 86
    move-object/from16 v8, p0

    .line 87
    .line 88
    iget-object v4, v8, Lׅ/de;->В:Landroid/content/Context;

    .line 89
    .line 90
    const v5, 0x7f0804b9

    .line 91
    .line 92
    .line 93
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v13

    .line 97
    const/4 v14, 0x0

    .line 98
    const/4 v15, 0x0

    .line 99
    move-object/from16 v9, p2

    .line 100
    .line 101
    move-object/from16 v10, p5

    .line 102
    .line 103
    invoke-virtual/range {v8 .. v15}, Lׅ/de;->insertIndexEntry(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_6
    invoke-super/range {p0 .. p5}, Lׅ/de;->indexXml(Landroid/content/res/XmlResourceParser;Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method
