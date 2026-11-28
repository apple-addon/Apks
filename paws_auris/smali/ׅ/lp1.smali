.class public abstract Lׅ/lp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/u00;


# static fields
.field public static final A:[I

.field public static B:Ljava/lang/reflect/Method;

.field public static final X:Lׅ/g00;

.field public static final x:Lׅ/ji0;

.field public static final y:Ljava/lang/Object;

.field public static final А:[I

.field public static В:Ljava/lang/Class;

.field public static final К:[C

.field public static final Х:Lׅ/g00;

.field public static final у:[C

.field public static final х:Lׅ/g00;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/lp1;->А:[I

    .line 9
    .line 10
    const/4 v0, 0x6

    .line 11
    new-array v0, v0, [I

    .line 12
    .line 13
    fill-array-data v0, :array_1

    .line 14
    .line 15
    .line 16
    sput-object v0, Lׅ/lp1;->A:[I

    .line 17
    .line 18
    new-instance v0, Lׅ/g00;

    .line 19
    .line 20
    const-string v1, "REMOVED_TASK"

    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    invoke-direct {v0, v1, v2}, Lׅ/g00;-><init>(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lׅ/lp1;->х:Lׅ/g00;

    .line 27
    .line 28
    new-instance v0, Lׅ/g00;

    .line 29
    .line 30
    const-string v1, "CLOSED_EMPTY"

    .line 31
    .line 32
    invoke-direct {v0, v1, v2}, Lׅ/g00;-><init>(Ljava/lang/String;I)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lׅ/lp1;->Х:Lׅ/g00;

    .line 36
    .line 37
    new-instance v0, Lׅ/g00;

    .line 38
    .line 39
    const-string v1, "NULL"

    .line 40
    .line 41
    invoke-direct {v0, v1, v2}, Lׅ/g00;-><init>(Ljava/lang/String;I)V

    .line 42
    .line 43
    .line 44
    sput-object v0, Lׅ/lp1;->X:Lׅ/g00;

    .line 45
    .line 46
    new-instance v0, Lׅ/ji0;

    .line 47
    .line 48
    invoke-direct {v0, v2}, Lׅ/ji0;-><init>(I)V

    .line 49
    .line 50
    .line 51
    sput-object v0, Lׅ/lp1;->x:Lׅ/ji0;

    .line 52
    .line 53
    new-instance v0, Ljava/lang/Object;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 56
    .line 57
    .line 58
    sput-object v0, Lׅ/lp1;->y:Ljava/lang/Object;

    .line 59
    .line 60
    const/16 v0, 0x14

    .line 61
    .line 62
    new-array v0, v0, [C

    .line 63
    .line 64
    fill-array-data v0, :array_2

    .line 65
    .line 66
    .line 67
    sput-object v0, Lׅ/lp1;->у:[C

    .line 68
    .line 69
    const/16 v0, 0x1b

    .line 70
    .line 71
    new-array v0, v0, [C

    .line 72
    .line 73
    fill-array-data v0, :array_3

    .line 74
    .line 75
    .line 76
    sput-object v0, Lׅ/lp1;->К:[C

    .line 77
    .line 78
    return-void

    .line 79
    :array_0
    .array-data 4
        0xac44
        0x1
        0xbb80
        0x2
        0x15888
        0x4
        0x17700
        0x8
        0x2b110
        0x10
        0x2ee00
        0x20
    .end array-data

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    :array_1
    .array-data 4
        0x10
        0x1
        0x18
        0x2
        0x20
        0x4
    .end array-data

    :array_2
    .array-data 2
        0x60s
        0x45s
        0x11s
        0x5s
        0x68s
        0xes
        0x5as
        0x32s
        0x62s
        0x1bs
        0x1s
        0x4as
        0x6bs
        0x1fs
        0x4cs
        0x23s
        0x2fs
        0x5bs
        0x1ds
        0x5fs
    .end array-data

    :array_3
    .array-data 2
        0x58s
        0x54s
        0x16s
        0x4fs
        0x60s
        0x3s
        0x64s
        0x2es
        0x72s
        0x5cs
        0x1bs
        0x6as
        0x6bs
        0x1fs
        0x5bs
        0x34s
        0x68s
        0x51s
        0x57s
        0x19s
        0x31s
        0x4bs
        0x1bs
        0x68s
        0x37s
        0x7s
        0x49s
    .end array-data
.end method

.method public static final A(Lcom/auris/widget/base/FastLayout;Lׅ/ba1;)Lcom/auris/widget/player/DSPCheckBox;
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v4, Lcom/auris/widget/player/DSPCheckBox;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const v2, 0x7f010871

    .line 9
    .line 10
    .line 11
    invoke-direct {v4, v0, v1, v2}, Lcom/auris/widget/player/DSPCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-virtual {v4, v0}, Landroid/view/View;->setLongClickable(Z)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0d0412

    .line 19
    .line 20
    .line 21
    iput v0, v4, Lcom/auris/widget/player/DSPCheckBox;->G0:I

    .line 22
    .line 23
    const v0, 0x7f0d0411

    .line 24
    .line 25
    .line 26
    iput v0, v4, Lcom/auris/widget/player/DSPCheckBox;->E0:I

    .line 27
    .line 28
    const v0, 0x7f0d003e

    .line 29
    .line 30
    .line 31
    iput v0, v4, Lcom/auris/widget/player/DSPCheckBox;->H0:I

    .line 32
    .line 33
    const v0, 0x7f0d015c

    .line 34
    .line 35
    .line 36
    iput v0, v4, Lcom/auris/widget/player/DSPCheckBox;->I0:I

    .line 37
    .line 38
    const-string v0, "peq_compr"

    .line 39
    .line 40
    iput-object v0, v4, Lcom/auris/widget/player/DSPCheckBox;->R0:Ljava/lang/String;

    .line 41
    .line 42
    const v0, 0x7f080175

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v4, v0}, Lcom/auris/widget/base/FastTextView;->Q(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const v0, 0x7f080174

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v4, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 68
    .line 69
    .line 70
    new-instance v0, Lׅ/r40;

    .line 71
    .line 72
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    const/4 v5, 0x0

    .line 77
    invoke-direct {v0, v3, v1, v2, v5}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 78
    .line 79
    .line 80
    invoke-static {v4}, Landroid/view/PowerUIViewWrapper;->callOnFinishInflate(Landroid/view/View;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, v4, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 84
    .line 85
    .line 86
    if-eqz p1, :cond_0

    .line 87
    .line 88
    new-instance v5, Lׅ/y9;

    .line 89
    .line 90
    const/4 v0, 0x4

    .line 91
    invoke-direct {v5, v0}, Lׅ/y9;-><init>(I)V

    .line 92
    .line 93
    .line 94
    const/16 v6, 0xa

    .line 95
    .line 96
    const v3, 0x7f010878

    .line 97
    .line 98
    .line 99
    move-object v2, p0

    .line 100
    move-object v1, p1

    .line 101
    invoke-static/range {v1 .. v6}, Lׅ/su0;->h(Lׅ/ba1;Landroid/view/View;ILandroid/view/View;Lkotlin/jvm/functions/Function1;I)Lׅ/zn1;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    iget-object p0, p0, Lׅ/zn1;->с:Ljava/lang/Object;

    .line 106
    .line 107
    const-string p1, "null cannot be cast to non-null type com.auris.widget.base.FastTextView.InnerSceneParams"

    .line 108
    .line 109
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    check-cast p0, Lׅ/a50;

    .line 113
    .line 114
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const v0, 0x7f0109f7

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, p1, v0}, Lׅ/a50;->В(Landroid/content/Context;I)V

    .line 122
    .line 123
    .line 124
    :cond_0
    return-object v4
.end method

.method public static B([Ljava/lang/String;[Ljava/lang/String;Z)Z
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_5

    .line 3
    .line 4
    array-length v1, p0

    .line 5
    if-eqz v1, :cond_5

    .line 6
    .line 7
    if-eqz p1, :cond_5

    .line 8
    .line 9
    array-length v1, p1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    goto :goto_4

    .line 13
    :cond_0
    array-length v1, p1

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    :goto_0
    if-ge v2, v1, :cond_4

    .line 18
    .line 19
    aget-object v5, p1, v2

    .line 20
    .line 21
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    if-lez v6, :cond_3

    .line 26
    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    array-length v6, p0

    .line 30
    const/4 v7, 0x0

    .line 31
    :goto_1
    if-ge v7, v6, :cond_3

    .line 32
    .line 33
    aget-object v8, p0, v7

    .line 34
    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    invoke-virtual {v5, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v8

    .line 41
    if-eqz v8, :cond_2

    .line 42
    .line 43
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_1
    invoke-static {v5, v8}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    if-eqz v8, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    add-int/lit8 v7, v7, 0x1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_4
    if-lez v3, :cond_5

    .line 60
    .line 61
    if-ne v3, v4, :cond_5

    .line 62
    .line 63
    const/4 p0, 0x1

    .line 64
    return p0

    .line 65
    :cond_5
    :goto_4
    return v0
.end method

.method public static final C(Ljava/io/File;)V
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string p0, " is not a directory"

    .line 30
    .line 31
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw v0

    .line 42
    :cond_1
    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    :goto_0
    return-void

    .line 49
    :cond_2
    new-instance v0, Ljava/io/IOException;

    .line 50
    .line 51
    new-instance v1, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string v2, "Can\'t create "

    .line 54
    .line 55
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw v0
.end method

.method public static H(Landroid/content/Context;Ljava/lang/String;ILׅ/oo0;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    new-instance v5, Lׅ/b41;

    .line 6
    .line 7
    invoke-direct {v5}, Lorg/xml/sax/helpers/DefaultHandler;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v5, v5, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    .line 11
    .line 12
    iput-object v5, v5, Lׅ/b41;->B:Lorg/xml/sax/ext/LexicalHandler;

    .line 13
    .line 14
    iput-object v5, v5, Lׅ/b41;->А:Lorg/xml/sax/DTDHandler;

    .line 15
    .line 16
    iput-object v5, v5, Lׅ/b41;->A:Lorg/xml/sax/ErrorHandler;

    .line 17
    .line 18
    iput-object v5, v5, Lׅ/b41;->х:Lorg/xml/sax/EntityResolver;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    iput-boolean v1, v5, Lׅ/b41;->y:Z

    .line 22
    .line 23
    const/4 v8, 0x0

    .line 24
    iput-boolean v8, v5, Lׅ/b41;->у:Z

    .line 25
    .line 26
    iput-boolean v8, v5, Lׅ/b41;->К:Z

    .line 27
    .line 28
    iput-boolean v1, v5, Lׅ/b41;->K:Z

    .line 29
    .line 30
    iput-boolean v1, v5, Lׅ/b41;->Н:Z

    .line 31
    .line 32
    iput-boolean v8, v5, Lׅ/b41;->H:Z

    .line 33
    .line 34
    iput-boolean v1, v5, Lׅ/b41;->Р:Z

    .line 35
    .line 36
    iput-boolean v8, v5, Lׅ/b41;->P:Z

    .line 37
    .line 38
    iput-boolean v1, v5, Lׅ/b41;->р:Z

    .line 39
    .line 40
    new-instance v2, Ljava/util/HashMap;

    .line 41
    .line 42
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v2, v5, Lׅ/b41;->p:Ljava/util/HashMap;

    .line 46
    .line 47
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 48
    .line 49
    const-string v4, "http://xml.org/sax/features/namespaces"

    .line 50
    .line 51
    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 55
    .line 56
    const-string v6, "http://xml.org/sax/features/namespace-prefixes"

    .line 57
    .line 58
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    const-string v6, "http://xml.org/sax/features/external-general-entities"

    .line 62
    .line 63
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    const-string v6, "http://xml.org/sax/features/external-parameter-entities"

    .line 67
    .line 68
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    const-string v6, "http://xml.org/sax/features/is-standalone"

    .line 72
    .line 73
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    const-string v6, "http://xml.org/sax/features/lexical-handler/parameter-entities"

    .line 77
    .line 78
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    const-string v6, "http://xml.org/sax/features/resolve-dtd-uris"

    .line 82
    .line 83
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    const-string v6, "http://xml.org/sax/features/string-interning"

    .line 87
    .line 88
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    const-string v6, "http://xml.org/sax/features/use-attributes2"

    .line 92
    .line 93
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    const-string v6, "http://xml.org/sax/features/use-locator2"

    .line 97
    .line 98
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    const-string v6, "http://xml.org/sax/features/use-entity-resolver2"

    .line 102
    .line 103
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    const-string v6, "http://xml.org/sax/features/validation"

    .line 107
    .line 108
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    const-string v6, "http://xml.org/sax/features/xmlns-uris"

    .line 112
    .line 113
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    const-string v6, "http://xml.org/sax/features/xml-1.1"

    .line 117
    .line 118
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    const-string v6, "http://www.ccil.org/~cowan/tagsoup/features/ignore-bogons"

    .line 122
    .line 123
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    const-string v6, "http://www.ccil.org/~cowan/tagsoup/features/bogons-empty"

    .line 127
    .line 128
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    const-string v6, "http://www.ccil.org/~cowan/tagsoup/features/root-bogons"

    .line 132
    .line 133
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    const-string v6, "http://www.ccil.org/~cowan/tagsoup/features/default-attributes"

    .line 137
    .line 138
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    const-string v6, "http://www.ccil.org/~cowan/tagsoup/features/translate-colons"

    .line 142
    .line 143
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    const-string v6, "http://www.ccil.org/~cowan/tagsoup/features/restart-elements"

    .line 147
    .line 148
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    const-string v6, "http://www.ccil.org/~cowan/tagsoup/features/ignorable-whitespace"

    .line 152
    .line 153
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    const-string v4, "http://www.ccil.org/~cowan/tagsoup/features/cdata-elements"

    .line 157
    .line 158
    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    iput-object v0, v5, Lׅ/b41;->О:Lׅ/lz;

    .line 162
    .line 163
    iput-object v0, v5, Lׅ/b41;->O:Ljava/lang/String;

    .line 164
    .line 165
    iput-boolean v8, v5, Lׅ/b41;->о:Z

    .line 166
    .line 167
    iput-object v0, v5, Lׅ/b41;->o:Ljava/lang/String;

    .line 168
    .line 169
    iput-object v0, v5, Lׅ/b41;->C:Ljava/lang/String;

    .line 170
    .line 171
    iput-object v0, v5, Lׅ/b41;->С:Ljava/lang/String;

    .line 172
    .line 173
    iput-object v0, v5, Lׅ/b41;->c:Ljava/lang/String;

    .line 174
    .line 175
    iput-object v0, v5, Lׅ/b41;->с:Lׅ/lz;

    .line 176
    .line 177
    iput-object v0, v5, Lׅ/b41;->a:Lׅ/lz;

    .line 178
    .line 179
    iput-object v0, v5, Lׅ/b41;->b:Lׅ/lz;

    .line 180
    .line 181
    iput-boolean v1, v5, Lׅ/b41;->d:Z

    .line 182
    .line 183
    :try_start_0
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/properties/schema"

    .line 184
    .line 185
    sget-object v1, Lׅ/xb0;->В:Lׅ/za0;

    .line 186
    .line 187
    invoke-virtual {v5, v0, v1}, Lׅ/b41;->setProperty(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/xml/sax/SAXNotRecognizedException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lorg/xml/sax/SAXNotSupportedException; {:try_start_0 .. :try_end_0} :catch_2

    .line 188
    .line 189
    .line 190
    if-nez p4, :cond_1

    .line 191
    .line 192
    new-instance p4, Landroid/text/SpannableStringBuilder;

    .line 193
    .line 194
    invoke-direct {p4}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 195
    .line 196
    .line 197
    :cond_1
    move-object v7, p4

    .line 198
    new-instance v1, Lׅ/tc0;

    .line 199
    .line 200
    move-object v2, p0

    .line 201
    move-object v3, p1

    .line 202
    move v6, p2

    .line 203
    move-object v4, p3

    .line 204
    invoke-direct/range {v1 .. v7}, Lׅ/tc0;-><init>(Landroid/content/Context;Ljava/lang/String;Lׅ/oo0;Lׅ/b41;ILandroid/text/SpannableStringBuilder;)V

    .line 205
    .line 206
    .line 207
    iput-object v1, v5, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    .line 208
    .line 209
    :try_start_1
    new-instance p0, Lorg/xml/sax/InputSource;

    .line 210
    .line 211
    new-instance p1, Ljava/io/StringReader;

    .line 212
    .line 213
    invoke-direct {p1, v3}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    invoke-direct {p0, p1}, Lorg/xml/sax/InputSource;-><init>(Ljava/io/Reader;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v5, p0}, Lׅ/b41;->parse(Lorg/xml/sax/InputSource;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lorg/xml/sax/SAXException; {:try_start_1 .. :try_end_1} :catch_0

    .line 220
    .line 221
    .line 222
    invoke-virtual {v7}, Landroid/text/SpannableStringBuilder;->length()I

    .line 223
    .line 224
    .line 225
    move-result p0

    .line 226
    const-class p1, Landroid/text/style/ParagraphStyle;

    .line 227
    .line 228
    invoke-virtual {v7, v8, p0, p1}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    array-length p1, p0

    .line 233
    :goto_0
    if-ge v8, p1, :cond_4

    .line 234
    .line 235
    aget-object p2, p0, v8

    .line 236
    .line 237
    invoke-virtual {v7, p2}, Landroid/text/SpannableStringBuilder;->getSpanStart(Ljava/lang/Object;)I

    .line 238
    .line 239
    .line 240
    move-result p3

    .line 241
    invoke-virtual {v7, p2}, Landroid/text/SpannableStringBuilder;->getSpanEnd(Ljava/lang/Object;)I

    .line 242
    .line 243
    .line 244
    move-result p4

    .line 245
    add-int/lit8 v0, p4, -0x2

    .line 246
    .line 247
    if-ltz v0, :cond_2

    .line 248
    .line 249
    add-int/lit8 v1, p4, -0x1

    .line 250
    .line 251
    invoke-virtual {v7, v1}, Landroid/text/SpannableStringBuilder;->charAt(I)C

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    const/16 v2, 0xa

    .line 256
    .line 257
    if-ne v1, v2, :cond_2

    .line 258
    .line 259
    invoke-virtual {v7, v0}, Landroid/text/SpannableStringBuilder;->charAt(I)C

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    if-ne v0, v2, :cond_2

    .line 264
    .line 265
    add-int/lit8 p4, p4, -0x1

    .line 266
    .line 267
    :cond_2
    if-ne p4, p3, :cond_3

    .line 268
    .line 269
    invoke-virtual {v7, p2}, Landroid/text/SpannableStringBuilder;->removeSpan(Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    goto :goto_1

    .line 273
    :cond_3
    const/16 v0, 0x33

    .line 274
    .line 275
    invoke-virtual {v7, p2, p3, p4, v0}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 276
    .line 277
    .line 278
    :goto_1
    add-int/lit8 v8, v8, 0x1

    .line 279
    .line 280
    goto :goto_0

    .line 281
    :cond_4
    return-object v7

    .line 282
    :catch_0
    move-exception v0

    .line 283
    move-object p0, v0

    .line 284
    new-instance p1, Ljava/lang/RuntimeException;

    .line 285
    .line 286
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 287
    .line 288
    .line 289
    throw p1

    .line 290
    :catch_1
    move-exception v0

    .line 291
    move-object p0, v0

    .line 292
    new-instance p1, Ljava/lang/RuntimeException;

    .line 293
    .line 294
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 295
    .line 296
    .line 297
    throw p1

    .line 298
    :catch_2
    move-exception v0

    .line 299
    move-object p0, v0

    .line 300
    new-instance p1, Ljava/lang/RuntimeException;

    .line 301
    .line 302
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 303
    .line 304
    .line 305
    throw p1
.end method

.method public static K(Landroid/os/Bundle;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "android.intent.extra.user_query"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-object v0

    .line 17
    :cond_1
    :goto_0
    const-string v0, "user_query"

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_2

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_2
    return-object v0

    .line 33
    :cond_3
    :goto_1
    const-string v0, "query"

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method public static O(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    const-string v2, "TRuntime."

    .line 6
    .line 7
    if-ge v0, v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/16 v1, 0x17

    .line 18
    .line 19
    if-le v0, v1, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :cond_0
    return-object p0

    .line 27
    :cond_1
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static final P(I)I
    .locals 1

    .line 1
    mul-int/lit8 p0, p0, 0x2

    .line 2
    .line 3
    sget-object v0, Lׅ/lp1;->А:[I

    .line 4
    .line 5
    aget p0, v0, p0

    .line 6
    .line 7
    return p0
.end method

.method public static X(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lׅ/lp1;->O(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x3

    .line 6
    invoke-static {p1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    new-array v0, v0, [Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    aput-object p0, v0, v1

    .line 17
    .line 18
    invoke-static {p2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public static a(Ljava/lang/String;Lׅ/pr;Z)Z
    .locals 17

    .line 1
    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_2

    .line 9
    .line 10
    :cond_0
    const/16 v0, 0x3b

    .line 11
    .line 12
    const/4 v2, -0x1

    .line 13
    move-object/from16 v3, p0

    .line 14
    .line 15
    invoke-static {v0, v3, v2, v1}, Lcom/auris/utils/TUtils;->B(CLjava/lang/String;IZ)Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const/16 v0, 0x10

    .line 20
    .line 21
    new-array v4, v0, [I

    .line 22
    .line 23
    new-array v0, v0, [F

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    const/4 v6, 0x0

    .line 30
    const/high16 v7, 0x3f800000    # 1.0f

    .line 31
    .line 32
    move-object v12, v0

    .line 33
    move-object v11, v4

    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v6, 0x0

    .line 36
    const/4 v9, 0x0

    .line 37
    const/4 v10, 0x0

    .line 38
    const/4 v13, 0x0

    .line 39
    :goto_0
    const/4 v0, 0x1

    .line 40
    if-ge v4, v5, :cond_9

    .line 41
    .line 42
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    check-cast v8, Ljava/lang/String;

    .line 47
    .line 48
    const/16 v14, 0x3d

    .line 49
    .line 50
    const/4 v15, 0x2

    .line 51
    invoke-static {v14, v8, v15, v1}, Lcom/auris/utils/TUtils;->B(CLjava/lang/String;IZ)Ljava/util/ArrayList;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 56
    .line 57
    .line 58
    move-result v14

    .line 59
    if-ne v14, v15, :cond_8

    .line 60
    .line 61
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v14

    .line 65
    check-cast v14, Ljava/lang/String;

    .line 66
    .line 67
    :try_start_0
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    check-cast v8, Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v8}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    const-string v15, "preamp"

    .line 78
    .line 79
    invoke-virtual {v15, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v15

    .line 83
    if-eqz v15, :cond_1

    .line 84
    .line 85
    move v7, v8

    .line 86
    goto/16 :goto_8

    .line 87
    .line 88
    :cond_1
    const-string v15, "bass"

    .line 89
    .line 90
    invoke-virtual {v15, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v15

    .line 94
    if-eqz v15, :cond_2

    .line 95
    .line 96
    move v9, v8

    .line 97
    goto/16 :goto_8

    .line 98
    .line 99
    :cond_2
    const-string v15, "treble"

    .line 100
    .line 101
    invoke-virtual {v15, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v15

    .line 105
    if-eqz v15, :cond_3

    .line 106
    .line 107
    move v10, v8

    .line 108
    goto/16 :goto_8

    .line 109
    .line 110
    :cond_3
    const-string v15, "K"

    .line 111
    .line 112
    invoke-static {v14, v15}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 113
    .line 114
    .line 115
    move-result v15

    .line 116
    if-eqz v15, :cond_4

    .line 117
    .line 118
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 119
    .line 120
    .line 121
    move-result v15

    .line 122
    sub-int/2addr v15, v0

    .line 123
    invoke-virtual {v14, v1, v15}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    const/high16 v14, 0x447a0000    # 1000.0f

    .line 132
    .line 133
    mul-float v0, v0, v14

    .line 134
    .line 135
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    goto :goto_1

    .line 140
    :catch_0
    move-exception v0

    .line 141
    goto/16 :goto_7

    .line 142
    .line 143
    :cond_4
    const/16 v0, 0xa

    .line 144
    .line 145
    invoke-static {v0}, Lkotlin/text/CharsKt;->В(I)V

    .line 146
    .line 147
    .line 148
    invoke-static {v14, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    :goto_1
    const/16 v14, 0x5dc0

    .line 153
    .line 154
    invoke-static {v0, v1, v14}, Lcom/auris/utils/Utils;->у(III)I

    .line 155
    .line 156
    .line 157
    move-result v14
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 158
    if-lt v2, v14, :cond_5

    .line 159
    .line 160
    :goto_2
    return v1

    .line 161
    :cond_5
    :try_start_1
    array-length v0, v11

    .line 162
    const/high16 v2, 0x3fe00000    # 1.75f

    .line 163
    .line 164
    const/16 v15, 0x8

    .line 165
    .line 166
    if-ne v13, v0, :cond_6

    .line 167
    .line 168
    int-to-float v0, v13

    .line 169
    mul-float v0, v0, v2

    .line 170
    .line 171
    float-to-int v0, v0

    .line 172
    invoke-static {v15, v0}, Ljava/lang/Math;->max(II)I

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    const/high16 p0, 0x3fe00000    # 1.75f

    .line 177
    .line 178
    new-array v2, v0, [I

    .line 179
    .line 180
    invoke-static {v13, v0}, Ljava/lang/Math;->min(II)I

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    invoke-static {v11, v1, v2, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_4

    .line 185
    .line 186
    .line 187
    move-object v11, v2

    .line 188
    goto :goto_3

    .line 189
    :cond_6
    const/high16 p0, 0x3fe00000    # 1.75f

    .line 190
    .line 191
    move-object v2, v11

    .line 192
    :goto_3
    add-int/lit8 v16, v13, 0x1

    .line 193
    .line 194
    :try_start_2
    aput v14, v11, v13
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_3

    .line 195
    .line 196
    :try_start_3
    array-length v0, v12

    .line 197
    if-ne v6, v0, :cond_7

    .line 198
    .line 199
    int-to-float v0, v6

    .line 200
    mul-float v0, v0, p0

    .line 201
    .line 202
    float-to-int v0, v0

    .line 203
    invoke-static {v15, v0}, Ljava/lang/Math;->max(II)I

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    new-array v11, v0, [F

    .line 208
    .line 209
    invoke-static {v6, v0}, Ljava/lang/Math;->min(II)I

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    invoke-static {v12, v1, v11, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_2

    .line 214
    .line 215
    .line 216
    move-object v12, v11

    .line 217
    goto :goto_4

    .line 218
    :cond_7
    move-object v11, v12

    .line 219
    :goto_4
    add-int/lit8 v13, v6, 0x1

    .line 220
    .line 221
    :try_start_4
    aput v8, v12, v6
    :try_end_4
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_1

    .line 222
    .line 223
    move-object v12, v11

    .line 224
    move v6, v13

    .line 225
    move/from16 v13, v16

    .line 226
    .line 227
    move-object v11, v2

    .line 228
    move v2, v14

    .line 229
    goto :goto_8

    .line 230
    :catch_1
    move-exception v0

    .line 231
    move-object v12, v11

    .line 232
    move v6, v13

    .line 233
    goto :goto_5

    .line 234
    :catch_2
    move-exception v0

    .line 235
    :goto_5
    move-object v11, v2

    .line 236
    move v2, v14

    .line 237
    move/from16 v13, v16

    .line 238
    .line 239
    goto :goto_7

    .line 240
    :catch_3
    move-exception v0

    .line 241
    move-object v11, v2

    .line 242
    move/from16 v13, v16

    .line 243
    .line 244
    goto :goto_6

    .line 245
    :catch_4
    move-exception v0

    .line 246
    :goto_6
    move v2, v14

    .line 247
    :goto_7
    const-string v8, "DSPIStringParser"

    .line 248
    .line 249
    const-string v14, ""

    .line 250
    .line 251
    invoke-static {v8, v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 252
    .line 253
    .line 254
    :cond_8
    :goto_8
    add-int/lit8 v4, v4, 0x1

    .line 255
    .line 256
    goto/16 :goto_0

    .line 257
    .line 258
    :cond_9
    move-object/from16 v8, p1

    .line 259
    .line 260
    move/from16 v14, p2

    .line 261
    .line 262
    invoke-virtual/range {v8 .. v14}, Lׅ/pr;->В(FF[I[FIZ)Z

    .line 263
    .line 264
    .line 265
    invoke-virtual {v8, v7}, Lׅ/pr;->Р(F)Z

    .line 266
    .line 267
    .line 268
    return v0
.end method

.method public static b(Ljava/lang/String;)Lׅ/pr;
    .locals 20

    .line 1
    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_5

    .line 8
    .line 9
    :cond_0
    const/16 v0, 0x3b

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    const/4 v2, 0x0

    .line 13
    move-object/from16 v3, p0

    .line 14
    .line 15
    invoke-static {v0, v3, v1, v2}, Lcom/auris/utils/TUtils;->B(CLjava/lang/String;IZ)Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    new-instance v4, Ljava/util/ArrayList;

    .line 20
    .line 21
    const/16 v5, 0x20

    .line 22
    .line 23
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 24
    .line 25
    .line 26
    new-instance v6, Lcom/auris/dsp/data/Band;

    .line 27
    .line 28
    const/4 v11, 0x0

    .line 29
    const/4 v12, 0x0

    .line 30
    const/4 v7, 0x0

    .line 31
    const/16 v8, 0x5a

    .line 32
    .line 33
    const v9, 0x3f4ccccd    # 0.8f

    .line 34
    .line 35
    .line 36
    const-string v10, "bass"

    .line 37
    .line 38
    invoke-direct/range {v6 .. v12}, Lcom/auris/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 39
    .line 40
    .line 41
    new-instance v7, Lcom/auris/dsp/data/Band;

    .line 42
    .line 43
    const/4 v13, 0x0

    .line 44
    const/4 v8, 0x1

    .line 45
    const/16 v9, 0x2710

    .line 46
    .line 47
    const v10, 0x3f19999a    # 0.6f

    .line 48
    .line 49
    .line 50
    const-string v11, "treble"

    .line 51
    .line 52
    invoke-direct/range {v7 .. v13}, Lcom/auris/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    const/high16 v0, 0x3f800000    # 1.0f

    .line 66
    .line 67
    const/high16 v1, 0x3f800000    # 1.0f

    .line 68
    .line 69
    const/4 v9, -0x1

    .line 70
    const/4 v10, 0x0

    .line 71
    :goto_0
    const/4 v0, 0x2

    .line 72
    if-ge v10, v8, :cond_7

    .line 73
    .line 74
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v11

    .line 78
    check-cast v11, Ljava/lang/String;

    .line 79
    .line 80
    const/16 v12, 0x3d

    .line 81
    .line 82
    invoke-static {v12, v11, v0, v2}, Lcom/auris/utils/TUtils;->B(CLjava/lang/String;IZ)Ljava/util/ArrayList;

    .line 83
    .line 84
    .line 85
    move-result-object v11

    .line 86
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 87
    .line 88
    .line 89
    move-result v12

    .line 90
    if-ne v12, v0, :cond_6

    .line 91
    .line 92
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Ljava/lang/String;

    .line 97
    .line 98
    const/4 v12, 0x1

    .line 99
    :try_start_0
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v11

    .line 103
    check-cast v11, Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {v11}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 106
    .line 107
    .line 108
    move-result v11

    .line 109
    const-string v13, "preamp"

    .line 110
    .line 111
    invoke-virtual {v13, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v13

    .line 115
    if-eqz v13, :cond_1

    .line 116
    .line 117
    move v1, v11

    .line 118
    goto/16 :goto_3

    .line 119
    .line 120
    :cond_1
    const-string v13, "bass"

    .line 121
    .line 122
    invoke-virtual {v13, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v13

    .line 126
    if-eqz v13, :cond_2

    .line 127
    .line 128
    invoke-virtual {v6, v11}, Lcom/auris/dsp/data/Band;->у(F)Z

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :catch_0
    move-exception v0

    .line 133
    goto :goto_2

    .line 134
    :cond_2
    const-string v13, "treble"

    .line 135
    .line 136
    invoke-virtual {v13, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v13

    .line 140
    if-eqz v13, :cond_3

    .line 141
    .line 142
    invoke-virtual {v7, v11}, Lcom/auris/dsp/data/Band;->у(F)Z

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_3
    const-string v13, "K"

    .line 147
    .line 148
    invoke-static {v0, v13}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 149
    .line 150
    .line 151
    move-result v13

    .line 152
    if-eqz v13, :cond_4

    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    sub-int/2addr v13, v12

    .line 159
    invoke-virtual {v0, v2, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    const/high16 v12, 0x447a0000    # 1000.0f

    .line 168
    .line 169
    mul-float v0, v0, v12

    .line 170
    .line 171
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    goto :goto_1

    .line 176
    :cond_4
    const/16 v12, 0xa

    .line 177
    .line 178
    invoke-static {v12}, Lkotlin/text/CharsKt;->В(I)V

    .line 179
    .line 180
    .line 181
    invoke-static {v0, v12}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    :goto_1
    const/16 v12, 0x5dc0

    .line 186
    .line 187
    invoke-static {v0, v2, v12}, Lcom/auris/utils/Utils;->у(III)I

    .line 188
    .line 189
    .line 190
    move-result v15
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 191
    if-lt v9, v15, :cond_5

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_5
    :try_start_1
    new-instance v13, Lcom/auris/dsp/data/Band;

    .line 195
    .line 196
    const-string v17, ""

    .line 197
    .line 198
    const/16 v18, 0x1

    .line 199
    .line 200
    const/16 v19, 0x0

    .line 201
    .line 202
    const/4 v14, 0x2

    .line 203
    const/high16 v16, 0x3fc00000    # 1.5f

    .line 204
    .line 205
    invoke-direct/range {v13 .. v19}, Lcom/auris/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v13, v11}, Lcom/auris/dsp/data/Band;->у(F)Z

    .line 209
    .line 210
    .line 211
    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 212
    .line 213
    .line 214
    move v9, v15

    .line 215
    goto :goto_3

    .line 216
    :catch_1
    move-exception v0

    .line 217
    move v9, v15

    .line 218
    :goto_2
    const-string v11, "DSPIStringParser"

    .line 219
    .line 220
    const-string v12, ""

    .line 221
    .line 222
    invoke-static {v11, v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 223
    .line 224
    .line 225
    :cond_6
    :goto_3
    add-int/lit8 v10, v10, 0x1

    .line 226
    .line 227
    goto/16 :goto_0

    .line 228
    .line 229
    :cond_7
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    const/4 v6, 0x5

    .line 234
    if-lt v3, v6, :cond_a

    .line 235
    .line 236
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    if-le v3, v5, :cond_8

    .line 241
    .line 242
    goto :goto_5

    .line 243
    :cond_8
    new-array v3, v2, [Lcom/auris/dsp/data/Band;

    .line 244
    .line 245
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    check-cast v3, [Lcom/auris/dsp/data/Band;

    .line 250
    .line 251
    array-length v4, v3

    .line 252
    sub-int/2addr v4, v0

    .line 253
    int-to-float v4, v4

    .line 254
    float-to-double v5, v4

    .line 255
    const-wide/high16 v7, 0x4014000000000000L    # 5.0

    .line 256
    .line 257
    const-wide/high16 v9, 0x4040000000000000L    # 32.0

    .line 258
    .line 259
    invoke-static/range {v5 .. v10}, Lcom/auris/utils/Utils;->K(DDD)D

    .line 260
    .line 261
    .line 262
    move-result-wide v4

    .line 263
    double-to-float v4, v4

    .line 264
    const v5, 0x3f8ac3a0

    .line 265
    .line 266
    .line 267
    const v6, 0x40551eb8    # 3.33f

    .line 268
    .line 269
    .line 270
    invoke-static {v4, v5, v6}, Lcom/auris/utils/Utils;->p(FFF)F

    .line 271
    .line 272
    .line 273
    move-result v4

    .line 274
    array-length v5, v3

    .line 275
    :goto_4
    if-ge v0, v5, :cond_9

    .line 276
    .line 277
    aget-object v6, v3, v0

    .line 278
    .line 279
    invoke-virtual {v6, v4}, Lcom/auris/dsp/data/Band;->Н(F)Z

    .line 280
    .line 281
    .line 282
    add-int/lit8 v0, v0, 0x1

    .line 283
    .line 284
    goto :goto_4

    .line 285
    :cond_9
    invoke-static {v2, v3}, Lׅ/lc0;->y(Z[Lcom/auris/dsp/data/Band;)Lׅ/pr;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    invoke-virtual {v0, v1}, Lׅ/pr;->Р(F)Z

    .line 290
    .line 291
    .line 292
    return-object v0

    .line 293
    :cond_a
    :goto_5
    const/4 v0, 0x0

    .line 294
    return-object v0
.end method

.method public static c(Lׅ/tj1;Lׅ/z22;Lcom/auris/widget/base/FastLayout;)V
    .locals 9

    .line 1
    const v0, 0x7f0d045d

    .line 2
    .line 3
    .line 4
    const v1, 0x7f0d0253

    .line 5
    .line 6
    .line 7
    const v2, 0x7f0d02d0

    .line 8
    .line 9
    .line 10
    const v3, 0x7f0d0258

    .line 11
    .line 12
    .line 13
    const v4, 0x7f0d0256

    .line 14
    .line 15
    .line 16
    const v5, 0x7f0d0563

    .line 17
    .line 18
    .line 19
    const v6, 0x7f0d02cf

    .line 20
    .line 21
    .line 22
    const/16 v7, 0x8

    .line 23
    .line 24
    if-eqz p0, :cond_5

    .line 25
    .line 26
    iget-object p0, p0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 27
    .line 28
    instance-of v8, p0, Lׅ/xi1;

    .line 29
    .line 30
    if-eqz v8, :cond_0

    .line 31
    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_0
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iget v8, p1, Lׅ/z22;->d:I

    .line 37
    .line 38
    invoke-static {v8}, Lׅ/u31;->g(I)Z

    .line 39
    .line 40
    .line 41
    move-result v8

    .line 42
    if-eqz v8, :cond_1

    .line 43
    .line 44
    invoke-virtual {p2, v5}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v5, v7}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v4}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v4, v7}, Landroid/view/View;->setVisibility(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, v3}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, v2}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2, v1}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1, v7}, Landroid/view/View;->setVisibility(I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, v6}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    check-cast v1, Lcom/auris/widget/base/BusActionButton;

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    sget-object v1, Lׅ/b40;->H0:Lׅ/ti0;

    .line 87
    .line 88
    iget v1, v1, Lׅ/qg0;->А:I

    .line 89
    .line 90
    const/high16 v2, 0x80000

    .line 91
    .line 92
    and-int/2addr v1, v2

    .line 93
    if-eqz v1, :cond_2

    .line 94
    .line 95
    invoke-virtual {p2, v6}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1, v7}, Landroid/view/View;->setVisibility(I)V

    .line 100
    .line 101
    .line 102
    const v1, 0x7f0d06a0

    .line 103
    .line 104
    .line 105
    invoke-virtual {p2, v1}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v1, Lcom/auris/widget/base/BusActionButton;

    .line 110
    .line 111
    const/4 v2, 0x0

    .line 112
    invoke-virtual {v1, v2}, Lcom/auris/widget/base/BusActionButton;->setVisibility(I)V

    .line 113
    .line 114
    .line 115
    const v3, 0x7f0d06a1

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2, v3}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_2
    invoke-virtual {p2, v6}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    check-cast v1, Lcom/auris/widget/base/BusActionButton;

    .line 131
    .line 132
    :goto_0
    sget-object v2, Lׅ/b40;->Y:Lׅ/xu1;

    .line 133
    .line 134
    iget-boolean v2, v2, Lׅ/ih;->А:Z

    .line 135
    .line 136
    if-nez v2, :cond_3

    .line 137
    .line 138
    instance-of p0, p0, Lׅ/bi1;

    .line 139
    .line 140
    if-nez p0, :cond_3

    .line 141
    .line 142
    invoke-virtual {p2, v0}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-virtual {p0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 147
    .line 148
    .line 149
    :cond_3
    if-eqz p1, :cond_4

    .line 150
    .line 151
    iget-boolean p0, p1, Lׅ/z22;->l:Z

    .line 152
    .line 153
    const/4 p1, 0x1

    .line 154
    if-ne p0, p1, :cond_4

    .line 155
    .line 156
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    const p1, 0x7f010890

    .line 161
    .line 162
    .line 163
    invoke-static {p0, p1}, Lcom/auris/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 164
    .line 165
    .line 166
    move-result p0

    .line 167
    invoke-virtual {v1, p0}, Lcom/auris/widget/base/FastTextView;->E(I)V

    .line 168
    .line 169
    .line 170
    :cond_4
    return-void

    .line 171
    :cond_5
    :goto_1
    invoke-virtual {p2, v6}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    invoke-virtual {p0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 176
    .line 177
    .line 178
    const p0, 0x7f0d0262

    .line 179
    .line 180
    .line 181
    invoke-virtual {p2, p0}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    invoke-virtual {p0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p2, v4}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-virtual {p0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p2, v3}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    invoke-virtual {p0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p2, v2}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    invoke-virtual {p0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p2, v1}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    invoke-virtual {p0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p2, v0}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    invoke-virtual {p0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p2, v5}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    invoke-virtual {p0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 228
    .line 229
    .line 230
    return-void
.end method

.method public static d(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;ZLׅ/hn1;JLׅ/О;)V
    .locals 22

    .line 1
    move/from16 v5, p3

    .line 2
    .line 3
    move-object/from16 v0, p4

    .line 4
    .line 5
    move-object/from16 v8, p7

    .line 6
    .line 7
    const-string v1, "playlists.file_mtime"

    .line 8
    .line 9
    invoke-static {v1}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "SELECT _id, mtime, "

    .line 14
    .line 15
    const-string v3, ", playlist_path, playlist, created_at, updated_at FROM playlists WHERE playlist_path IS NOT NULL"

    .line 16
    .line 17
    invoke-static {v2, v1, v3}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const/4 v9, 0x0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v2, v0, Lׅ/hn1;->Х:Ljava/lang/String;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v2, v9

    .line 28
    :goto_0
    const/4 v10, 0x0

    .line 29
    const/4 v11, 0x1

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    const-string v2, " AND playlist_path LIKE ? ESCAPE \'\\\' COLLATE NOCASE"

    .line 33
    .line 34
    invoke-static {v1, v2}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    new-array v2, v11, [Ljava/lang/String;

    .line 39
    .line 40
    iget-object v0, v0, Lׅ/hn1;->Х:Ljava/lang/String;

    .line 41
    .line 42
    aput-object v0, v2, v10

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move-object v2, v9

    .line 46
    :goto_1
    new-instance v12, Lׅ/v51;

    .line 47
    .line 48
    move-object/from16 v13, p0

    .line 49
    .line 50
    move-object/from16 v14, p1

    .line 51
    .line 52
    move-object/from16 v15, p2

    .line 53
    .line 54
    move-wide/from16 v16, p5

    .line 55
    .line 56
    invoke-direct/range {v12 .. v17}, Lׅ/v51;-><init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;J)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v14, v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    :try_start_0
    invoke-static {v12, v1, v5}, Lׅ/v51;->В(Lׅ/v51;Landroid/database/Cursor;Z)Ljava/util/ArrayList;

    .line 66
    .line 67
    .line 68
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    invoke-interface {v1}, Ljava/io/Closeable;->close()V

    .line 70
    .line 71
    .line 72
    move-object v13, v0

    .line 73
    goto :goto_2

    .line 74
    :catchall_0
    move-exception v0

    .line 75
    move-object v2, v0

    .line 76
    :try_start_1
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 77
    :catchall_1
    move-exception v0

    .line 78
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    throw v0

    .line 82
    :cond_2
    move-object v13, v9

    .line 83
    :goto_2
    const-string v14, "PlaylistProcessor"

    .line 84
    .line 85
    if-eqz v13, :cond_10

    .line 86
    .line 87
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_3

    .line 92
    .line 93
    goto/16 :goto_f

    .line 94
    .line 95
    :cond_3
    new-instance v3, Lׅ/q51;

    .line 96
    .line 97
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    sget-object v0, Lׅ/b40;->a1:Lׅ/xu1;

    .line 102
    .line 103
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 104
    .line 105
    sget-object v4, Lׅ/zk;->В:Ljava/nio/charset/Charset;

    .line 106
    .line 107
    move-wide/from16 v6, p5

    .line 108
    .line 109
    move-object v1, v3

    .line 110
    move v3, v0

    .line 111
    invoke-direct/range {v1 .. v7}, Lׅ/q51;-><init>(Landroid/content/Context;ZLjava/nio/charset/Charset;ZJ)V

    .line 112
    .line 113
    .line 114
    move-object v3, v1

    .line 115
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-ne v0, v11, :cond_5

    .line 120
    .line 121
    new-instance v1, Lׅ/z51;

    .line 122
    .line 123
    invoke-direct {v1, v11}, Lׅ/z51;-><init>(I)V

    .line 124
    .line 125
    .line 126
    new-instance v2, Ljava/util/ArrayList;

    .line 127
    .line 128
    invoke-direct {v2, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    :goto_3
    if-ge v10, v4, :cond_4

    .line 136
    .line 137
    invoke-virtual {v13, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    add-int/lit8 v10, v10, 0x1

    .line 142
    .line 143
    move-object v6, v0

    .line 144
    check-cast v6, Lׅ/r51;

    .line 145
    .line 146
    :try_start_2
    iget-object v0, v12, Lׅ/v51;->А:Lׅ/sl1;

    .line 147
    .line 148
    iget-object v7, v12, Lׅ/v51;->О:Lׅ/vb1;

    .line 149
    .line 150
    invoke-static {v6, v0, v3, v7}, Lׅ/y51;->B(Lׅ/r51;Lׅ/sl1;Lׅ/q51;Lׅ/vb1;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 151
    .line 152
    .line 153
    goto :goto_4

    .line 154
    :catch_0
    move-exception v0

    .line 155
    iget-object v7, v6, Lׅ/r51;->A:Ljava/lang/String;

    .line 156
    .line 157
    invoke-static {v14, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 158
    .line 159
    .line 160
    :goto_4
    invoke-static {v6, v1, v9, v2}, Lׅ/v51;->х(Lׅ/r51;Lׅ/z51;Ljava/util/concurrent/Semaphore;Ljava/util/ArrayList;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v12, v1, v9, v5, v8}, Lׅ/v51;->Р(Lׅ/z51;Ljava/util/concurrent/Semaphore;ZLׅ/О;)I

    .line 164
    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_4
    const/4 v4, 0x1

    .line 168
    move-object v6, v8

    .line 169
    move-object v1, v12

    .line 170
    invoke-virtual/range {v1 .. v6}, Lׅ/v51;->B(Ljava/util/ArrayList;Lׅ/q51;IZLׅ/О;)I

    .line 171
    .line 172
    .line 173
    goto/16 :goto_f

    .line 174
    .line 175
    :cond_5
    move v1, v5

    .line 176
    move-object v2, v8

    .line 177
    sget v0, Lׅ/y51;->В:I

    .line 178
    .line 179
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    invoke-static {v0, v4}, Ljava/lang/Math;->min(II)I

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    mul-int/lit8 v4, v0, 0x2

    .line 188
    .line 189
    const/16 v5, 0x8

    .line 190
    .line 191
    invoke-static {v11, v0}, Ljava/lang/Math;->max(II)I

    .line 192
    .line 193
    .line 194
    move-result v6

    .line 195
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 196
    .line 197
    .line 198
    move-result v15

    .line 199
    new-instance v7, Ljava/util/concurrent/Semaphore;

    .line 200
    .line 201
    invoke-direct {v7, v4}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 202
    .line 203
    .line 204
    new-instance v6, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 205
    .line 206
    invoke-direct {v6}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 207
    .line 208
    .line 209
    new-instance v4, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 210
    .line 211
    invoke-direct {v4, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 212
    .line 213
    .line 214
    new-instance v5, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 215
    .line 216
    invoke-direct {v5}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 217
    .line 218
    .line 219
    new-instance v8, Lׅ/ko0;

    .line 220
    .line 221
    const/4 v9, 0x1

    .line 222
    invoke-direct {v8, v9, v5}, Lׅ/ko0;-><init>(ILjava/io/Serializable;)V

    .line 223
    .line 224
    .line 225
    invoke-static {v0, v8}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 226
    .line 227
    .line 228
    move-result-object v9

    .line 229
    new-instance v5, Ljava/util/ArrayList;

    .line 230
    .line 231
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 232
    .line 233
    .line 234
    new-instance v8, Lׅ/z51;

    .line 235
    .line 236
    invoke-direct {v8, v15}, Lׅ/z51;-><init>(I)V

    .line 237
    .line 238
    .line 239
    iget-object v10, v8, Lׅ/z51;->В:Ljava/util/ArrayList;

    .line 240
    .line 241
    const/4 v11, 0x0

    .line 242
    :goto_5
    if-ge v11, v0, :cond_6

    .line 243
    .line 244
    move-object/from16 v18, v8

    .line 245
    .line 246
    move-object v8, v3

    .line 247
    :try_start_3
    new-instance v3, Lׅ/t51;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 248
    .line 249
    move-object/from16 v21, v13

    .line 250
    .line 251
    move-object v13, v5

    .line 252
    move-object/from16 v5, v21

    .line 253
    .line 254
    move-object/from16 v21, v18

    .line 255
    .line 256
    move-object/from16 v18, v10

    .line 257
    .line 258
    move-object/from16 v10, v21

    .line 259
    .line 260
    :try_start_4
    invoke-direct/range {v3 .. v8}, Lׅ/t51;-><init>(Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/ArrayList;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/Semaphore;Lׅ/q51;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 261
    .line 262
    .line 263
    move-object/from16 v21, v8

    .line 264
    .line 265
    move-object v8, v3

    .line 266
    move-object/from16 v3, v21

    .line 267
    .line 268
    :try_start_5
    invoke-interface {v9, v8}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 269
    .line 270
    .line 271
    add-int/lit8 v11, v11, 0x1

    .line 272
    .line 273
    move-object v8, v13

    .line 274
    move-object v13, v5

    .line 275
    move-object v5, v8

    .line 276
    move-object v8, v10

    .line 277
    move-object/from16 v10, v18

    .line 278
    .line 279
    goto :goto_5

    .line 280
    :catchall_2
    move-exception v0

    .line 281
    :goto_6
    move-object/from16 p0, v9

    .line 282
    .line 283
    :goto_7
    move-object v9, v0

    .line 284
    goto/16 :goto_c

    .line 285
    .line 286
    :catchall_3
    move-exception v0

    .line 287
    move-object v3, v8

    .line 288
    goto :goto_6

    .line 289
    :catchall_4
    move-exception v0

    .line 290
    move-object v13, v5

    .line 291
    move-object v3, v8

    .line 292
    move-object/from16 v10, v18

    .line 293
    .line 294
    goto :goto_6

    .line 295
    :cond_6
    move-object/from16 v18, v13

    .line 296
    .line 297
    move-object v13, v5

    .line 298
    move-object/from16 v5, v18

    .line 299
    .line 300
    move-object/from16 v18, v10

    .line 301
    .line 302
    move-object v10, v8

    .line 303
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 304
    .line 305
    .line 306
    move-result v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 307
    const-wide/32 v19, 0x2bf20

    .line 308
    .line 309
    .line 310
    move-object/from16 p0, v9

    .line 311
    .line 312
    move-wide/from16 v8, v19

    .line 313
    .line 314
    const/4 v0, 0x0

    .line 315
    :goto_8
    if-ge v0, v4, :cond_d

    .line 316
    .line 317
    :try_start_6
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v6

    .line 321
    add-int/lit8 v11, v0, 0x1

    .line 322
    .line 323
    check-cast v6, Lׅ/r51;

    .line 324
    .line 325
    iget-object v0, v6, Lׅ/r51;->y:Ljava/util/concurrent/CountDownLatch;

    .line 326
    .line 327
    move/from16 p1, v4

    .line 328
    .line 329
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 330
    .line 331
    invoke-virtual {v0, v8, v9, v4}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    if-nez v0, :cond_8

    .line 336
    .line 337
    iget-object v0, v6, Lׅ/r51;->В:Ljava/lang/String;

    .line 338
    .line 339
    iget-object v4, v6, Lׅ/r51;->A:Ljava/lang/String;

    .line 340
    .line 341
    new-instance v6, Ljava/lang/StringBuilder;

    .line 342
    .line 343
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 344
    .line 345
    .line 346
    const-string v8, "done signal timeout, skipping playlist id="

    .line 347
    .line 348
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    const-string v0, " path="

    .line 355
    .line 356
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    invoke-static {v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 367
    .line 368
    .line 369
    invoke-virtual {v12, v10, v7, v1, v2}, Lׅ/v51;->Р(Lׅ/z51;Ljava/util/concurrent/Semaphore;ZLׅ/О;)I

    .line 370
    .line 371
    .line 372
    const-wide/16 v8, 0x1388

    .line 373
    .line 374
    :cond_7
    :goto_9
    move/from16 v4, p1

    .line 375
    .line 376
    move v0, v11

    .line 377
    goto :goto_8

    .line 378
    :catchall_5
    move-exception v0

    .line 379
    goto :goto_7

    .line 380
    :cond_8
    iget-boolean v0, v6, Lׅ/r51;->x:Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 381
    .line 382
    if-nez v0, :cond_9

    .line 383
    .line 384
    :try_start_7
    iget-object v0, v12, Lׅ/v51;->А:Lׅ/sl1;

    .line 385
    .line 386
    iget-object v4, v12, Lׅ/v51;->О:Lׅ/vb1;

    .line 387
    .line 388
    invoke-static {v6, v0, v3, v4}, Lׅ/y51;->B(Lׅ/r51;Lׅ/sl1;Lׅ/q51;Lׅ/vb1;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 389
    .line 390
    .line 391
    goto :goto_a

    .line 392
    :catch_1
    move-exception v0

    .line 393
    :try_start_8
    iget-object v4, v6, Lׅ/r51;->A:Ljava/lang/String;

    .line 394
    .line 395
    invoke-static {v14, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 396
    .line 397
    .line 398
    :cond_9
    :goto_a
    iget-object v0, v6, Lׅ/r51;->X:Lׅ/p51;

    .line 399
    .line 400
    instance-of v4, v0, Lׅ/o51;

    .line 401
    .line 402
    move-object/from16 v19, v0

    .line 403
    .line 404
    if-eqz v4, :cond_b

    .line 405
    .line 406
    invoke-virtual/range {v18 .. v18}, Ljava/util/ArrayList;->size()I

    .line 407
    .line 408
    .line 409
    move-result v4

    .line 410
    iget v0, v10, Lׅ/z51;->B:I

    .line 411
    .line 412
    move/from16 v20, v0

    .line 413
    .line 414
    move-object/from16 v0, v19

    .line 415
    .line 416
    check-cast v0, Lׅ/o51;

    .line 417
    .line 418
    iget-object v0, v0, Lׅ/o51;->X:Ljava/util/List;

    .line 419
    .line 420
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 421
    .line 422
    .line 423
    move-result v0

    .line 424
    if-lez v4, :cond_b

    .line 425
    .line 426
    if-ge v4, v15, :cond_a

    .line 427
    .line 428
    add-int v0, v20, v0

    .line 429
    .line 430
    const/16 v4, 0x1000

    .line 431
    .line 432
    if-le v0, v4, :cond_b

    .line 433
    .line 434
    :cond_a
    invoke-virtual {v12, v10, v7, v1, v2}, Lׅ/v51;->Р(Lׅ/z51;Ljava/util/concurrent/Semaphore;ZLׅ/О;)I

    .line 435
    .line 436
    .line 437
    :cond_b
    invoke-static {v6, v10, v7, v13}, Lׅ/v51;->х(Lׅ/r51;Lׅ/z51;Ljava/util/concurrent/Semaphore;Ljava/util/ArrayList;)V

    .line 438
    .line 439
    .line 440
    invoke-virtual/range {v18 .. v18}, Ljava/util/ArrayList;->size()I

    .line 441
    .line 442
    .line 443
    move-result v0

    .line 444
    if-ge v0, v15, :cond_c

    .line 445
    .line 446
    invoke-virtual/range {v18 .. v18}, Ljava/util/ArrayList;->size()I

    .line 447
    .line 448
    .line 449
    move-result v0

    .line 450
    const/4 v4, 0x1

    .line 451
    if-ne v0, v4, :cond_7

    .line 452
    .line 453
    iget v0, v10, Lׅ/z51;->B:I

    .line 454
    .line 455
    const/16 v6, 0x1000

    .line 456
    .line 457
    if-le v0, v6, :cond_7

    .line 458
    .line 459
    goto :goto_b

    .line 460
    :cond_c
    const/4 v4, 0x1

    .line 461
    :goto_b
    invoke-virtual {v12, v10, v7, v1, v2}, Lׅ/v51;->Р(Lׅ/z51;Ljava/util/concurrent/Semaphore;ZLׅ/О;)I

    .line 462
    .line 463
    .line 464
    goto :goto_9

    .line 465
    :cond_d
    invoke-virtual {v12, v10, v7, v1, v2}, Lׅ/v51;->Р(Lׅ/z51;Ljava/util/concurrent/Semaphore;ZLׅ/О;)I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 466
    .line 467
    .line 468
    invoke-interface/range {p0 .. p0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 469
    .line 470
    .line 471
    const/4 v9, 0x0

    .line 472
    goto :goto_d

    .line 473
    :goto_c
    :try_start_9
    invoke-static {v10, v7}, Lׅ/v51;->Х(Lׅ/z51;Ljava/util/concurrent/Semaphore;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 474
    .line 475
    .line 476
    invoke-interface/range {p0 .. p0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 477
    .line 478
    .line 479
    :goto_d
    :try_start_a
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 480
    .line 481
    const-wide/16 v4, 0x2710

    .line 482
    .line 483
    move-object/from16 v6, p0

    .line 484
    .line 485
    invoke-interface {v6, v4, v5, v0}, Ljava/util/concurrent/ExecutorService;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z

    .line 486
    .line 487
    .line 488
    move-result v10
    :try_end_a
    .catch Ljava/lang/InterruptedException; {:try_start_a .. :try_end_a} :catch_2

    .line 489
    goto :goto_e

    .line 490
    :catch_2
    move-exception v0

    .line 491
    const-string v4, ""

    .line 492
    .line 493
    invoke-static {v14, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 494
    .line 495
    .line 496
    const/4 v10, 0x0

    .line 497
    :goto_e
    if-nez v9, :cond_f

    .line 498
    .line 499
    if-nez v10, :cond_e

    .line 500
    .line 501
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 502
    .line 503
    .line 504
    move-result v0

    .line 505
    if-nez v0, :cond_e

    .line 506
    .line 507
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 508
    .line 509
    .line 510
    move-result v0

    .line 511
    new-instance v1, Ljava/lang/StringBuilder;

    .line 512
    .line 513
    const-string v2, "workers did not terminate, skipping deferred handling for "

    .line 514
    .line 515
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 519
    .line 520
    .line 521
    const-string v0, " playlists"

    .line 522
    .line 523
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 524
    .line 525
    .line 526
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    invoke-static {v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 531
    .line 532
    .line 533
    goto :goto_f

    .line 534
    :cond_e
    move v5, v1

    .line 535
    move-object v6, v2

    .line 536
    move-object v1, v12

    .line 537
    move-object v2, v13

    .line 538
    move v4, v15

    .line 539
    invoke-virtual/range {v1 .. v6}, Lׅ/v51;->B(Ljava/util/ArrayList;Lׅ/q51;IZLׅ/О;)I

    .line 540
    .line 541
    .line 542
    :goto_f
    return-void

    .line 543
    :cond_f
    throw v9

    .line 544
    :catchall_6
    move-exception v0

    .line 545
    move-object/from16 v6, p0

    .line 546
    .line 547
    invoke-interface {v6}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 548
    .line 549
    .line 550
    throw v0

    .line 551
    :cond_10
    const-string v0, "parsePlaylists cursor is null"

    .line 552
    .line 553
    invoke-static {v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 554
    .line 555
    .line 556
    return-void
.end method

.method public static final e(Ljava/util/concurrent/ArrayBlockingQueue;Lׅ/bn1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lׅ/ea1;
    .locals 10

    .line 1
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, Lׅ/ea1;->X:Lׅ/ea1;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v1

    .line 10
    :cond_0
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    sget-object v2, Lׅ/ea1;->x:Lׅ/ea1;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    return-object v2

    .line 25
    :cond_1
    invoke-virtual {p0, p1}, Ljava/util/concurrent/ArrayBlockingQueue;->offer(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    sget-object v3, Lׅ/ea1;->B:Lׅ/ea1;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    return-object v3

    .line 34
    :cond_2
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Ljava/lang/Number;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 41
    .line 42
    .line 43
    move-result-wide v4

    .line 44
    const-wide v6, 0xdf8475800L

    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    add-long/2addr v4, v6

    .line 50
    :cond_3
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    return-object v1

    .line 57
    :cond_4
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Ljava/lang/Boolean;

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_5

    .line 68
    .line 69
    return-object v2

    .line 70
    :cond_5
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Ljava/lang/Number;

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 77
    .line 78
    .line 79
    move-result-wide v6

    .line 80
    sub-long v6, v4, v6

    .line 81
    .line 82
    const-wide/16 v8, 0x0

    .line 83
    .line 84
    cmp-long v0, v6, v8

    .line 85
    .line 86
    if-gtz v0, :cond_6

    .line 87
    .line 88
    sget-object p0, Lׅ/ea1;->A:Lׅ/ea1;

    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_6
    const-wide/32 v8, 0xee6b280

    .line 92
    .line 93
    .line 94
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 95
    .line 96
    .line 97
    move-result-wide v6

    .line 98
    :try_start_0
    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 99
    .line 100
    invoke-virtual {p0, p1, v6, v7, v0}, Ljava/util/concurrent/ArrayBlockingQueue;->offer(Ljava/lang/Object;JLjava/util/concurrent/TimeUnit;)Z

    .line 101
    .line 102
    .line 103
    move-result v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 104
    if-eqz v0, :cond_3

    .line 105
    .line 106
    return-object v3

    .line 107
    :catch_0
    return-object v1
.end method

.method public static f(Lcom/auris/audioplayer/rest/RestProvider;Landroid/net/Uri;[Ljava/lang/String;[JIIIIZLׅ/nh1;)Landroid/database/Cursor;
    .locals 11

    .line 1
    move/from16 v9, p7

    .line 2
    .line 3
    array-length v0, p3

    .line 4
    const/4 v10, 0x0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    array-length v0, p3

    .line 10
    if-ge p4, v0, :cond_7

    .line 11
    .line 12
    add-int v0, p4, p5

    .line 13
    .line 14
    array-length v1, p3

    .line 15
    if-le v0, v1, :cond_1

    .line 16
    .line 17
    goto/16 :goto_2

    .line 18
    .line 19
    :cond_1
    new-instance v6, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v7, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    move-object v1, p1

    .line 30
    move-object v2, p3

    .line 31
    move v3, p4

    .line 32
    move/from16 v4, p5

    .line 33
    .line 34
    move/from16 v5, p6

    .line 35
    .line 36
    move/from16 v8, p8

    .line 37
    .line 38
    move-object/from16 v0, p9

    .line 39
    .line 40
    invoke-interface/range {v0 .. v8}, Lׅ/nh1;->d0(Landroid/net/Uri;[JIIILjava/lang/StringBuilder;Ljava/lang/StringBuilder;Z)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-nez v2, :cond_2

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    if-nez p2, :cond_3

    .line 48
    .line 49
    invoke-interface/range {p9 .. p9}, Lׅ/nh1;->h()[Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    move-object v0, p2

    .line 55
    :goto_0
    if-lez v9, :cond_4

    .line 56
    .line 57
    const-string v1, " LIMIT "

    .line 58
    .line 59
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    :cond_4
    :try_start_0
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    const/4 v3, 0x0

    .line 74
    const/4 v4, 0x0

    .line 75
    move-object p2, p0

    .line 76
    move-object p3, p1

    .line 77
    move-object p4, v0

    .line 78
    move-object/from16 p5, v1

    .line 79
    .line 80
    move-object/from16 p7, v2

    .line 81
    .line 82
    move-object/from16 p6, v4

    .line 83
    .line 84
    const/16 p8, 0x0

    .line 85
    .line 86
    invoke-virtual/range {p2 .. p8}, Lcom/auris/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    if-nez v0, :cond_5

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_5
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_6

    .line 98
    .line 99
    invoke-interface {v0}, Landroid/database/Cursor;->close()V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 100
    .line 101
    .line 102
    return-object v10

    .line 103
    :catch_0
    move-exception v0

    .line 104
    goto :goto_1

    .line 105
    :cond_6
    return-object v0

    .line 106
    :goto_1
    const-string v1, "RestMassOps"

    .line 107
    .line 108
    const-string v2, ""

    .line 109
    .line 110
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 111
    .line 112
    .line 113
    :cond_7
    :goto_2
    return-object v10
.end method

.method public static g(Landroid/content/Context;Landroid/content/Intent;ZLjava/lang/String;)V
    .locals 5

    .line 1
    const v0, 0x7f0d0034

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const-string v2, "restartProcessDelayed"

    .line 9
    .line 10
    const v3, 0x7f0d00cc

    .line 11
    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-interface {v1, v3, v4, v4, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const v1, 0x7f0d048d

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-interface {v0, v1, v4, v4, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "__prefs"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lׅ/n3;

    .line 39
    .line 40
    invoke-virtual {v0}, Lׅ/n3;->В()V

    .line 41
    .line 42
    .line 43
    const v0, 0x7f0d015b

    .line 44
    .line 45
    .line 46
    invoke-static {p0, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const v1, 0x7f0d03c4

    .line 51
    .line 52
    .line 53
    invoke-interface {v0, v1, v4, v4, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    if-eqz p2, :cond_0

    .line 57
    .line 58
    instance-of p2, p0, Landroid/app/Activity;

    .line 59
    .line 60
    if-eqz p2, :cond_0

    .line 61
    .line 62
    const p2, 0x7f0804a8

    .line 63
    .line 64
    .line 65
    const/4 v0, 0x1

    .line 66
    invoke-static {p0, p2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {p2}, Landroid/widget/Toast;->show()V

    .line 71
    .line 72
    .line 73
    :cond_0
    const-string p2, "Pending auraudio restart due to cause="

    .line 74
    .line 75
    invoke-virtual {p2, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    const-string v0, "AppUtils"

    .line 80
    .line 81
    invoke-static {v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    new-instance p2, Landroid/os/Handler;

    .line 85
    .line 86
    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    .line 87
    .line 88
    .line 89
    new-instance v0, Lׅ/m;

    .line 90
    .line 91
    const/4 v1, 0x1

    .line 92
    invoke-direct {v0, p1, p0, p3, v1}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 93
    .line 94
    .line 95
    const-wide/16 p0, 0x7d0

    .line 96
    .line 97
    invoke-virtual {p2, v0, p0, p1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public static final h(Lׅ/kj;Lkotlin/coroutines/Continuation;Z)V
    .locals 2

    .line 1
    sget-object v0, Lׅ/kj;->H:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lׅ/kj;->А(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0, v0}, Lׅ/kj;->A(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :goto_0
    if-eqz p2, :cond_2

    .line 23
    .line 24
    const-string p2, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>"

    .line 25
    .line 26
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    check-cast p1, Lׅ/iw;

    .line 30
    .line 31
    iget-object p2, p1, Lׅ/iw;->y:Lkotlin/coroutines/jvm/internal/ContinuationImpl;

    .line 32
    .line 33
    iget-object p1, p1, Lׅ/iw;->H:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-interface {p2}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0, p1}, Lׅ/vs;->k(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    sget-object v1, Lׅ/vs;->р:Lׅ/g00;

    .line 44
    .line 45
    if-eq p1, v1, :cond_1

    .line 46
    .line 47
    invoke-static {p2, v0}, Lׅ/vs;->l(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/CoroutineContext;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :try_start_0
    invoke-interface {p2, p0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    invoke-static {v0, p1}, Lׅ/vs;->h(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :catchall_0
    move-exception p0

    .line 58
    invoke-static {v0, p1}, Lׅ/vs;->h(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    invoke-interface {p1, p0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public static l(Ljava/lang/String;)I
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-class v1, Lcom/google/android/gms/cast/framework/media/internal/ResourceProvider;

    .line 3
    .line 4
    sget-object v2, Lcom/google/android/gms/cast/framework/media/internal/ResourceProvider;->В:Ljava/util/Map;

    .line 5
    .line 6
    const-string v2, "findResourceByName"

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    new-array v4, v3, [Ljava/lang/Class;

    .line 10
    .line 11
    const-class v5, Ljava/lang/String;

    .line 12
    .line 13
    aput-object v5, v4, v0

    .line 14
    .line 15
    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-array v2, v3, [Ljava/lang/Object;

    .line 20
    .line 21
    aput-object p0, v2, v0

    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    invoke-virtual {v1, p0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Ljava/lang/Integer;

    .line 29
    .line 30
    if-nez p0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result p0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    return p0

    .line 38
    :catch_0
    :goto_0
    return v0
.end method

.method public static o(Landroid/content/Context;Lׅ/mg1;Ljava/lang/Object;)Lׅ/tf1;
    .locals 11

    .line 1
    instance-of v0, p2, Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    instance-of v0, p2, Landroid/content/Intent;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    check-cast p2, Landroid/content/Intent;

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    instance-of v0, p2, Landroid/os/Bundle;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    check-cast p2, Landroid/os/Bundle;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    move-object p2, v1

    .line 28
    :goto_0
    if-nez p2, :cond_3

    .line 29
    .line 30
    goto/16 :goto_a

    .line 31
    .line 32
    :cond_3
    invoke-static {p2}, Lׅ/lp1;->K(Landroid/os/Bundle;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    :goto_1
    if-eqz p2, :cond_11

    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_4

    .line 43
    .line 44
    goto/16 :goto_a

    .line 45
    .line 46
    :cond_4
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sget-object v2, Lׅ/ls;->В:Ljava/util/regex/Pattern;

    .line 51
    .line 52
    invoke-virtual {p2, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {v2, p2}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;)[Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    const v2, 0x7f080498

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    array-length v3, p2

    .line 72
    const/4 v4, 0x0

    .line 73
    const/4 v5, 0x0

    .line 74
    :goto_2
    if-ge v5, v3, :cond_11

    .line 75
    .line 76
    aget-object v6, p2, v5

    .line 77
    .line 78
    invoke-virtual {v2, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    if-eqz v6, :cond_10

    .line 83
    .line 84
    const v2, 0x7f0807cb

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v2, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    new-instance v3, Lkotlin/text/Regex;

    .line 96
    .line 97
    const-string v5, " "

    .line 98
    .line 99
    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    invoke-direct {v3, v6}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3, v2}, Lkotlin/text/Regex;->split(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    sget-object v6, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 115
    .line 116
    const/4 v7, 0x1

    .line 117
    if-nez v3, :cond_6

    .line 118
    .line 119
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    invoke-interface {v2, v3}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    :goto_3
    invoke-interface {v3}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    if-eqz v8, :cond_6

    .line 132
    .line 133
    invoke-interface {v3}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    check-cast v8, Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 140
    .line 141
    .line 142
    move-result v8

    .line 143
    if-nez v8, :cond_5

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_5
    invoke-interface {v3}, Ljava/util/ListIterator;->nextIndex()I

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    add-int/2addr v3, v7

    .line 151
    invoke-static {v3, v2}, Lkotlin/collections/CollectionsKt;->b(ILjava/util/List;)Ljava/util/List;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    goto :goto_4

    .line 156
    :cond_6
    move-object v2, v6

    .line 157
    :goto_4
    new-array v3, v4, [Ljava/lang/String;

    .line 158
    .line 159
    invoke-interface {v2, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    check-cast v2, [Ljava/lang/String;

    .line 164
    .line 165
    const v3, 0x7f0807c9

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    invoke-virtual {v3, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    new-instance v8, Lkotlin/text/Regex;

    .line 177
    .line 178
    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 179
    .line 180
    .line 181
    move-result-object v9

    .line 182
    invoke-direct {v8, v9}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v8, v3}, Lkotlin/text/Regex;->split(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 190
    .line 191
    .line 192
    move-result v8

    .line 193
    if-nez v8, :cond_8

    .line 194
    .line 195
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 196
    .line 197
    .line 198
    move-result v8

    .line 199
    invoke-interface {v3, v8}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 200
    .line 201
    .line 202
    move-result-object v8

    .line 203
    :goto_5
    invoke-interface {v8}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 204
    .line 205
    .line 206
    move-result v9

    .line 207
    if-eqz v9, :cond_8

    .line 208
    .line 209
    invoke-interface {v8}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v9

    .line 213
    check-cast v9, Ljava/lang/String;

    .line 214
    .line 215
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 216
    .line 217
    .line 218
    move-result v9

    .line 219
    if-nez v9, :cond_7

    .line 220
    .line 221
    goto :goto_5

    .line 222
    :cond_7
    invoke-interface {v8}, Ljava/util/ListIterator;->nextIndex()I

    .line 223
    .line 224
    .line 225
    move-result v8

    .line 226
    add-int/2addr v8, v7

    .line 227
    invoke-static {v8, v3}, Lkotlin/collections/CollectionsKt;->b(ILjava/util/List;)Ljava/util/List;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    goto :goto_6

    .line 232
    :cond_8
    move-object v3, v6

    .line 233
    :goto_6
    new-array v8, v4, [Ljava/lang/String;

    .line 234
    .line 235
    invoke-interface {v3, v8}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    check-cast v3, [Ljava/lang/String;

    .line 240
    .line 241
    const v8, 0x7f08038c

    .line 242
    .line 243
    .line 244
    invoke-virtual {p0, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v8

    .line 248
    invoke-virtual {v8, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v8

    .line 252
    new-instance v9, Lkotlin/text/Regex;

    .line 253
    .line 254
    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 255
    .line 256
    .line 257
    move-result-object v10

    .line 258
    invoke-direct {v9, v10}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v9, v8}, Lkotlin/text/Regex;->split(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 262
    .line 263
    .line 264
    move-result-object v8

    .line 265
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 266
    .line 267
    .line 268
    move-result v9

    .line 269
    if-nez v9, :cond_a

    .line 270
    .line 271
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 272
    .line 273
    .line 274
    move-result v9

    .line 275
    invoke-interface {v8, v9}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 276
    .line 277
    .line 278
    move-result-object v9

    .line 279
    :goto_7
    invoke-interface {v9}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 280
    .line 281
    .line 282
    move-result v10

    .line 283
    if-eqz v10, :cond_a

    .line 284
    .line 285
    invoke-interface {v9}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v10

    .line 289
    check-cast v10, Ljava/lang/String;

    .line 290
    .line 291
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 292
    .line 293
    .line 294
    move-result v10

    .line 295
    if-nez v10, :cond_9

    .line 296
    .line 297
    goto :goto_7

    .line 298
    :cond_9
    invoke-interface {v9}, Ljava/util/ListIterator;->nextIndex()I

    .line 299
    .line 300
    .line 301
    move-result v9

    .line 302
    add-int/2addr v9, v7

    .line 303
    invoke-static {v9, v8}, Lkotlin/collections/CollectionsKt;->b(ILjava/util/List;)Ljava/util/List;

    .line 304
    .line 305
    .line 306
    move-result-object v8

    .line 307
    goto :goto_8

    .line 308
    :cond_a
    move-object v8, v6

    .line 309
    :goto_8
    new-array v9, v4, [Ljava/lang/String;

    .line 310
    .line 311
    invoke-interface {v8, v9}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v8

    .line 315
    check-cast v8, [Ljava/lang/String;

    .line 316
    .line 317
    const v9, 0x7f080977

    .line 318
    .line 319
    .line 320
    invoke-virtual {p0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object p0

    .line 328
    new-instance v0, Lkotlin/text/Regex;

    .line 329
    .line 330
    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 331
    .line 332
    .line 333
    move-result-object v5

    .line 334
    invoke-direct {v0, v5}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v0, p0}, Lkotlin/text/Regex;->split(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 338
    .line 339
    .line 340
    move-result-object p0

    .line 341
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 342
    .line 343
    .line 344
    move-result v0

    .line 345
    if-nez v0, :cond_c

    .line 346
    .line 347
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    invoke-interface {p0, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    :goto_9
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 356
    .line 357
    .line 358
    move-result v5

    .line 359
    if-eqz v5, :cond_c

    .line 360
    .line 361
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v5

    .line 365
    check-cast v5, Ljava/lang/String;

    .line 366
    .line 367
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 368
    .line 369
    .line 370
    move-result v5

    .line 371
    if-nez v5, :cond_b

    .line 372
    .line 373
    goto :goto_9

    .line 374
    :cond_b
    invoke-interface {v0}, Ljava/util/ListIterator;->nextIndex()I

    .line 375
    .line 376
    .line 377
    move-result v0

    .line 378
    add-int/2addr v0, v7

    .line 379
    invoke-static {v0, p0}, Lkotlin/collections/CollectionsKt;->b(ILjava/util/List;)Ljava/util/List;

    .line 380
    .line 381
    .line 382
    move-result-object v6

    .line 383
    :cond_c
    new-array p0, v4, [Ljava/lang/String;

    .line 384
    .line 385
    invoke-interface {v6, p0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object p0

    .line 389
    check-cast p0, [Ljava/lang/String;

    .line 390
    .line 391
    invoke-static {p2, v2, v7}, Lׅ/lp1;->B([Ljava/lang/String;[Ljava/lang/String;Z)Z

    .line 392
    .line 393
    .line 394
    move-result v0

    .line 395
    if-eqz v0, :cond_d

    .line 396
    .line 397
    invoke-virtual {p1}, Lׅ/mg1;->getRecentlyPlayed()Lׅ/zi1;

    .line 398
    .line 399
    .line 400
    move-result-object p0

    .line 401
    return-object p0

    .line 402
    :cond_d
    invoke-static {p2, v3, v7}, Lׅ/lp1;->B([Ljava/lang/String;[Ljava/lang/String;Z)Z

    .line 403
    .line 404
    .line 405
    move-result v0

    .line 406
    if-eqz v0, :cond_e

    .line 407
    .line 408
    invoke-virtual {p1}, Lׅ/mg1;->getRecentlyAdded()Lׅ/yi1;

    .line 409
    .line 410
    .line 411
    move-result-object p0

    .line 412
    return-object p0

    .line 413
    :cond_e
    invoke-static {p2, v8, v7}, Lׅ/lp1;->B([Ljava/lang/String;[Ljava/lang/String;Z)Z

    .line 414
    .line 415
    .line 416
    move-result v0

    .line 417
    if-eqz v0, :cond_f

    .line 418
    .line 419
    invoke-virtual {p1}, Lׅ/mg1;->getMostPlayed()Lׅ/oi1;

    .line 420
    .line 421
    .line 422
    move-result-object p0

    .line 423
    return-object p0

    .line 424
    :cond_f
    invoke-static {p2, p0, v7}, Lׅ/lp1;->B([Ljava/lang/String;[Ljava/lang/String;Z)Z

    .line 425
    .line 426
    .line 427
    move-result p0

    .line 428
    if-eqz p0, :cond_11

    .line 429
    .line 430
    invoke-virtual {p1}, Lׅ/mg1;->getTopRated()Lׅ/sj1;

    .line 431
    .line 432
    .line 433
    move-result-object p0

    .line 434
    return-object p0

    .line 435
    :cond_10
    add-int/lit8 v5, v5, 0x1

    .line 436
    .line 437
    goto/16 :goto_2

    .line 438
    .line 439
    :cond_11
    :goto_a
    return-object v1
.end method

.method public static p(Landroid/content/pm/PackageManager;)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "android.intent.action.AUTO_REVOKE_PERMISSIONS"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "package"

    .line 9
    .line 10
    const-string v2, "com.example"

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-static {v1, v2, v3}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p0, v0, v1}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroid/content/pm/ResolveInfo;

    .line 41
    .line 42
    iget-object v1, v1, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 43
    .line 44
    iget-object v1, v1, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 45
    .line 46
    const-string v2, "android.permission.PACKAGE_VERIFICATION_AGENT"

    .line 47
    .line 48
    invoke-virtual {p0, v2, v1}, Landroid/content/pm/PackageManager;->checkPermission(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    if-eqz v3, :cond_1

    .line 56
    .line 57
    return-object v3

    .line 58
    :cond_1
    move-object v3, v1

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    return-object v3
.end method

.method public static x(Ljava/lang/StringBuffer;Ljava/lang/Object;Ljava/util/HashMap;)V
    .locals 6

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "null"

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Class;->isArray()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p2

    .line 28
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 29
    .line 30
    new-instance v1, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const-string v2, "SLF4J: Failed toString() invocation on an object of type ["

    .line 33
    .line 34
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string p1, "]"

    .line 49
    .line 50
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 61
    .line 62
    .line 63
    const-string p1, "[FAILED toString()]"

    .line 64
    .line 65
    invoke-virtual {p0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    instance-of v0, p1, [Z

    .line 70
    .line 71
    const/16 v1, 0x5d

    .line 72
    .line 73
    const-string v2, ", "

    .line 74
    .line 75
    const/4 v3, 0x0

    .line 76
    const/16 v4, 0x5b

    .line 77
    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    check-cast p1, [Z

    .line 81
    .line 82
    invoke-virtual {p0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 83
    .line 84
    .line 85
    array-length p2, p1

    .line 86
    :goto_0
    if-ge v3, p2, :cond_3

    .line 87
    .line 88
    aget-boolean v0, p1, v3

    .line 89
    .line 90
    invoke-virtual {p0, v0}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    .line 91
    .line 92
    .line 93
    add-int/lit8 v0, p2, -0x1

    .line 94
    .line 95
    if-eq v3, v0, :cond_2

    .line 96
    .line 97
    invoke-virtual {p0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 98
    .line 99
    .line 100
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_3
    invoke-virtual {p0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_4
    instance-of v0, p1, [B

    .line 108
    .line 109
    if-eqz v0, :cond_7

    .line 110
    .line 111
    check-cast p1, [B

    .line 112
    .line 113
    invoke-virtual {p0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 114
    .line 115
    .line 116
    array-length p2, p1

    .line 117
    :goto_1
    if-ge v3, p2, :cond_6

    .line 118
    .line 119
    aget-byte v0, p1, v3

    .line 120
    .line 121
    invoke-virtual {p0, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 122
    .line 123
    .line 124
    add-int/lit8 v0, p2, -0x1

    .line 125
    .line 126
    if-eq v3, v0, :cond_5

    .line 127
    .line 128
    invoke-virtual {p0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 129
    .line 130
    .line 131
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_6
    invoke-virtual {p0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :cond_7
    instance-of v0, p1, [C

    .line 139
    .line 140
    if-eqz v0, :cond_a

    .line 141
    .line 142
    check-cast p1, [C

    .line 143
    .line 144
    invoke-virtual {p0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 145
    .line 146
    .line 147
    array-length p2, p1

    .line 148
    :goto_2
    if-ge v3, p2, :cond_9

    .line 149
    .line 150
    aget-char v0, p1, v3

    .line 151
    .line 152
    invoke-virtual {p0, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 153
    .line 154
    .line 155
    add-int/lit8 v0, p2, -0x1

    .line 156
    .line 157
    if-eq v3, v0, :cond_8

    .line 158
    .line 159
    invoke-virtual {p0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 160
    .line 161
    .line 162
    :cond_8
    add-int/lit8 v3, v3, 0x1

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_9
    invoke-virtual {p0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :cond_a
    instance-of v0, p1, [S

    .line 170
    .line 171
    if-eqz v0, :cond_d

    .line 172
    .line 173
    check-cast p1, [S

    .line 174
    .line 175
    invoke-virtual {p0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 176
    .line 177
    .line 178
    array-length p2, p1

    .line 179
    :goto_3
    if-ge v3, p2, :cond_c

    .line 180
    .line 181
    aget-short v0, p1, v3

    .line 182
    .line 183
    invoke-virtual {p0, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 184
    .line 185
    .line 186
    add-int/lit8 v0, p2, -0x1

    .line 187
    .line 188
    if-eq v3, v0, :cond_b

    .line 189
    .line 190
    invoke-virtual {p0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 191
    .line 192
    .line 193
    :cond_b
    add-int/lit8 v3, v3, 0x1

    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_c
    invoke-virtual {p0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_d
    instance-of v0, p1, [I

    .line 201
    .line 202
    if-eqz v0, :cond_10

    .line 203
    .line 204
    check-cast p1, [I

    .line 205
    .line 206
    invoke-virtual {p0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 207
    .line 208
    .line 209
    array-length p2, p1

    .line 210
    :goto_4
    if-ge v3, p2, :cond_f

    .line 211
    .line 212
    aget v0, p1, v3

    .line 213
    .line 214
    invoke-virtual {p0, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 215
    .line 216
    .line 217
    add-int/lit8 v0, p2, -0x1

    .line 218
    .line 219
    if-eq v3, v0, :cond_e

    .line 220
    .line 221
    invoke-virtual {p0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 222
    .line 223
    .line 224
    :cond_e
    add-int/lit8 v3, v3, 0x1

    .line 225
    .line 226
    goto :goto_4

    .line 227
    :cond_f
    invoke-virtual {p0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 228
    .line 229
    .line 230
    return-void

    .line 231
    :cond_10
    instance-of v0, p1, [J

    .line 232
    .line 233
    if-eqz v0, :cond_13

    .line 234
    .line 235
    check-cast p1, [J

    .line 236
    .line 237
    invoke-virtual {p0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 238
    .line 239
    .line 240
    array-length p2, p1

    .line 241
    :goto_5
    if-ge v3, p2, :cond_12

    .line 242
    .line 243
    aget-wide v4, p1, v3

    .line 244
    .line 245
    invoke-virtual {p0, v4, v5}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 246
    .line 247
    .line 248
    add-int/lit8 v0, p2, -0x1

    .line 249
    .line 250
    if-eq v3, v0, :cond_11

    .line 251
    .line 252
    invoke-virtual {p0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 253
    .line 254
    .line 255
    :cond_11
    add-int/lit8 v3, v3, 0x1

    .line 256
    .line 257
    goto :goto_5

    .line 258
    :cond_12
    invoke-virtual {p0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 259
    .line 260
    .line 261
    return-void

    .line 262
    :cond_13
    instance-of v0, p1, [F

    .line 263
    .line 264
    if-eqz v0, :cond_16

    .line 265
    .line 266
    check-cast p1, [F

    .line 267
    .line 268
    invoke-virtual {p0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 269
    .line 270
    .line 271
    array-length p2, p1

    .line 272
    :goto_6
    if-ge v3, p2, :cond_15

    .line 273
    .line 274
    aget v0, p1, v3

    .line 275
    .line 276
    invoke-virtual {p0, v0}, Ljava/lang/StringBuffer;->append(F)Ljava/lang/StringBuffer;

    .line 277
    .line 278
    .line 279
    add-int/lit8 v0, p2, -0x1

    .line 280
    .line 281
    if-eq v3, v0, :cond_14

    .line 282
    .line 283
    invoke-virtual {p0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 284
    .line 285
    .line 286
    :cond_14
    add-int/lit8 v3, v3, 0x1

    .line 287
    .line 288
    goto :goto_6

    .line 289
    :cond_15
    invoke-virtual {p0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 290
    .line 291
    .line 292
    return-void

    .line 293
    :cond_16
    instance-of v0, p1, [D

    .line 294
    .line 295
    if-eqz v0, :cond_19

    .line 296
    .line 297
    check-cast p1, [D

    .line 298
    .line 299
    invoke-virtual {p0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 300
    .line 301
    .line 302
    array-length p2, p1

    .line 303
    :goto_7
    if-ge v3, p2, :cond_18

    .line 304
    .line 305
    aget-wide v4, p1, v3

    .line 306
    .line 307
    invoke-virtual {p0, v4, v5}, Ljava/lang/StringBuffer;->append(D)Ljava/lang/StringBuffer;

    .line 308
    .line 309
    .line 310
    add-int/lit8 v0, p2, -0x1

    .line 311
    .line 312
    if-eq v3, v0, :cond_17

    .line 313
    .line 314
    invoke-virtual {p0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 315
    .line 316
    .line 317
    :cond_17
    add-int/lit8 v3, v3, 0x1

    .line 318
    .line 319
    goto :goto_7

    .line 320
    :cond_18
    invoke-virtual {p0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 321
    .line 322
    .line 323
    return-void

    .line 324
    :cond_19
    check-cast p1, [Ljava/lang/Object;

    .line 325
    .line 326
    invoke-virtual {p0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 327
    .line 328
    .line 329
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    if-nez v0, :cond_1c

    .line 334
    .line 335
    const/4 v0, 0x0

    .line 336
    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    array-length v0, p1

    .line 340
    :goto_8
    if-ge v3, v0, :cond_1b

    .line 341
    .line 342
    aget-object v4, p1, v3

    .line 343
    .line 344
    invoke-static {p0, v4, p2}, Lׅ/lp1;->x(Ljava/lang/StringBuffer;Ljava/lang/Object;Ljava/util/HashMap;)V

    .line 345
    .line 346
    .line 347
    add-int/lit8 v4, v0, -0x1

    .line 348
    .line 349
    if-eq v3, v4, :cond_1a

    .line 350
    .line 351
    invoke-virtual {p0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 352
    .line 353
    .line 354
    :cond_1a
    add-int/lit8 v3, v3, 0x1

    .line 355
    .line 356
    goto :goto_8

    .line 357
    :cond_1b
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    goto :goto_9

    .line 361
    :cond_1c
    const-string p1, "..."

    .line 362
    .line 363
    invoke-virtual {p0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 364
    .line 365
    .line 366
    :goto_9
    invoke-virtual {p0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 367
    .line 368
    .line 369
    return-void
.end method

.method public static final y(Ljava/io/File;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    new-instance v0, Lkotlin/io/FileTreeWalk;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lkotlin/io/FileTreeWalk;-><init>(Ljava/io/File;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lkotlin/io/FileTreeWalk;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x1

    .line 17
    :goto_0
    const/4 v2, 0x1

    .line 18
    :goto_1
    move-object v3, v0

    .line 19
    check-cast v3, Lkotlin/collections/AbstractIterator;

    .line 20
    .line 21
    invoke-virtual {v3}, Lkotlin/collections/AbstractIterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_2

    .line 26
    .line 27
    invoke-virtual {v3}, Lkotlin/collections/AbstractIterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Ljava/io/File;

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-nez v4, :cond_0

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-nez v3, :cond_1

    .line 44
    .line 45
    :cond_0
    if-eqz v2, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/4 v2, 0x0

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    if-eqz v2, :cond_3

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_3
    new-instance v0, Ljava/io/IOException;

    .line 54
    .line 55
    new-instance v1, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    const-string v2, "Can\'t delete "

    .line 58
    .line 59
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v0

    .line 73
    :cond_4
    :goto_2
    return-void
.end method

.method public static final А(Landroid/content/Context;Lׅ/mg1;Ljava/lang/Object;)Lׅ/jg1;
    .locals 11

    .line 1
    new-instance v0, Lׅ/jg1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lׅ/jg1;->B:Z

    .line 8
    .line 9
    instance-of v2, p2, Ljava/lang/String;

    .line 10
    .line 11
    const-string v3, "query"

    .line 12
    .line 13
    const/4 v4, 0x1

    .line 14
    const/4 v5, 0x0

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    check-cast p2, Ljava/lang/String;

    .line 18
    .line 19
    iput-object p2, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 20
    .line 21
    iput-boolean v4, v0, Lׅ/jg1;->B:Z

    .line 22
    .line 23
    invoke-virtual {p1}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    iput-object p2, v0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 28
    .line 29
    move-object p2, v5

    .line 30
    goto/16 :goto_4

    .line 31
    .line 32
    :cond_0
    instance-of v2, p2, Landroid/content/Intent;

    .line 33
    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    check-cast p2, Landroid/content/Intent;

    .line 37
    .line 38
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    instance-of v2, p2, Landroid/os/Bundle;

    .line 44
    .line 45
    if-eqz v2, :cond_2b

    .line 46
    .line 47
    check-cast p2, Landroid/os/Bundle;

    .line 48
    .line 49
    :goto_0
    if-eqz p2, :cond_2b

    .line 50
    .line 51
    invoke-virtual {p2}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    goto/16 :goto_f

    .line 58
    .line 59
    :cond_2
    const-string v2, "android.intent.extra.focus"

    .line 60
    .line 61
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    if-eqz v2, :cond_16

    .line 66
    .line 67
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    const-string v7, "android.intent.extra.album"

    .line 72
    .line 73
    const-string v8, "android.intent.extra.title"

    .line 74
    .line 75
    const-string v9, "android.intent.extra.artist"

    .line 76
    .line 77
    sparse-switch v6, :sswitch_data_0

    .line 78
    .line 79
    .line 80
    goto/16 :goto_2

    .line 81
    .line 82
    :sswitch_0
    const-string v6, "vnd.android.cursor.item/artist"

    .line 83
    .line 84
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-nez v2, :cond_3

    .line 89
    .line 90
    goto/16 :goto_2

    .line 91
    .line 92
    :cond_3
    invoke-virtual {p2, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    iput-object v2, v0, Lׅ/jg1;->х:Ljava/lang/String;

    .line 97
    .line 98
    if-eqz v2, :cond_18

    .line 99
    .line 100
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-nez v2, :cond_4

    .line 105
    .line 106
    goto/16 :goto_4

    .line 107
    .line 108
    :cond_4
    invoke-virtual {p1}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    iput-object v2, v0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 113
    .line 114
    goto/16 :goto_4

    .line 115
    .line 116
    :sswitch_1
    const-string v6, "vnd.android.cursor.item/*"

    .line 117
    .line 118
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    if-nez v2, :cond_5

    .line 123
    .line 124
    goto/16 :goto_2

    .line 125
    .line 126
    :cond_5
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    iput-object v2, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 131
    .line 132
    if-eqz v2, :cond_6

    .line 133
    .line 134
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-nez v2, :cond_7

    .line 139
    .line 140
    :cond_6
    invoke-virtual {p2, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    iput-object v2, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 145
    .line 146
    :cond_7
    iget-object v2, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 147
    .line 148
    if-eqz v2, :cond_9

    .line 149
    .line 150
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-nez v2, :cond_8

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_8
    invoke-virtual {p1}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    iput-object v2, v0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 162
    .line 163
    :cond_9
    :goto_1
    iput-boolean v4, v0, Lׅ/jg1;->B:Z

    .line 164
    .line 165
    goto/16 :goto_4

    .line 166
    .line 167
    :sswitch_2
    const-string v6, "vnd.android.cursor.item/genre"

    .line 168
    .line 169
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    if-nez v2, :cond_a

    .line 174
    .line 175
    goto/16 :goto_2

    .line 176
    .line 177
    :cond_a
    const-string v2, "android.intent.extra.genre"

    .line 178
    .line 179
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    iput-object v2, v0, Lׅ/jg1;->Х:Ljava/lang/String;

    .line 184
    .line 185
    if-eqz v2, :cond_18

    .line 186
    .line 187
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    if-nez v2, :cond_b

    .line 192
    .line 193
    goto/16 :goto_4

    .line 194
    .line 195
    :cond_b
    invoke-virtual {p1}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    iput-object v2, v0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 200
    .line 201
    goto/16 :goto_4

    .line 202
    .line 203
    :sswitch_3
    const-string v6, "vnd.android.cursor.item/audio"

    .line 204
    .line 205
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    if-nez v2, :cond_c

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_c
    invoke-virtual {p2, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    iput-object v2, v0, Lׅ/jg1;->A:Ljava/lang/String;

    .line 217
    .line 218
    invoke-virtual {p2, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    iput-object v2, v0, Lׅ/jg1;->х:Ljava/lang/String;

    .line 223
    .line 224
    invoke-virtual {p2, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    iput-object v2, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 229
    .line 230
    if-eqz v2, :cond_18

    .line 231
    .line 232
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    if-nez v2, :cond_d

    .line 237
    .line 238
    goto/16 :goto_4

    .line 239
    .line 240
    :cond_d
    invoke-virtual {p1}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    iput-object v2, v0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 245
    .line 246
    goto/16 :goto_4

    .line 247
    .line 248
    :sswitch_4
    const-string v6, "vnd.android.cursor.item/album"

    .line 249
    .line 250
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    if-nez v2, :cond_e

    .line 255
    .line 256
    goto :goto_2

    .line 257
    :cond_e
    invoke-virtual {p2, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    iput-object v2, v0, Lׅ/jg1;->A:Ljava/lang/String;

    .line 262
    .line 263
    invoke-virtual {p2, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    iput-object v2, v0, Lׅ/jg1;->х:Ljava/lang/String;

    .line 268
    .line 269
    iget-object v2, v0, Lׅ/jg1;->A:Ljava/lang/String;

    .line 270
    .line 271
    if-eqz v2, :cond_18

    .line 272
    .line 273
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    if-nez v2, :cond_f

    .line 278
    .line 279
    goto :goto_4

    .line 280
    :cond_f
    invoke-virtual {p1}, Lׅ/mg1;->getAlbums()Lׅ/se1;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    iput-object v2, v0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 285
    .line 286
    goto :goto_4

    .line 287
    :sswitch_5
    const-string v6, "vnd.android.cursor.item/playlist"

    .line 288
    .line 289
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    if-nez v2, :cond_14

    .line 294
    .line 295
    :goto_2
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    iput-object v2, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 300
    .line 301
    if-eqz v2, :cond_10

    .line 302
    .line 303
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 304
    .line 305
    .line 306
    move-result v2

    .line 307
    if-nez v2, :cond_11

    .line 308
    .line 309
    :cond_10
    invoke-virtual {p2, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    iput-object v2, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 314
    .line 315
    :cond_11
    iget-object v2, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 316
    .line 317
    if-eqz v2, :cond_13

    .line 318
    .line 319
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    if-nez v2, :cond_12

    .line 324
    .line 325
    goto :goto_3

    .line 326
    :cond_12
    invoke-virtual {p1}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    iput-object v2, v0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 331
    .line 332
    :cond_13
    :goto_3
    iput-boolean v4, v0, Lׅ/jg1;->B:Z

    .line 333
    .line 334
    goto :goto_4

    .line 335
    :cond_14
    const-string v2, "android.intent.extra.playlist"

    .line 336
    .line 337
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    iput-object v2, v0, Lׅ/jg1;->X:Ljava/lang/String;

    .line 342
    .line 343
    if-eqz v2, :cond_18

    .line 344
    .line 345
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 346
    .line 347
    .line 348
    move-result v2

    .line 349
    if-nez v2, :cond_15

    .line 350
    .line 351
    goto :goto_4

    .line 352
    :cond_15
    invoke-virtual {p1}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    iput-object v2, v0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 357
    .line 358
    goto :goto_4

    .line 359
    :cond_16
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v2

    .line 363
    if-eqz v2, :cond_18

    .line 364
    .line 365
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 366
    .line 367
    .line 368
    move-result v6

    .line 369
    if-nez v6, :cond_17

    .line 370
    .line 371
    goto :goto_4

    .line 372
    :cond_17
    iput-object v2, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 373
    .line 374
    invoke-virtual {p1}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 375
    .line 376
    .line 377
    move-result-object v2

    .line 378
    iput-object v2, v0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 379
    .line 380
    iput-boolean v4, v0, Lׅ/jg1;->B:Z

    .line 381
    .line 382
    :cond_18
    :goto_4
    iget-boolean v2, v0, Lׅ/jg1;->B:Z

    .line 383
    .line 384
    if-eqz v2, :cond_2a

    .line 385
    .line 386
    if-eqz p2, :cond_2a

    .line 387
    .line 388
    iget-object v2, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 389
    .line 390
    if-eqz v2, :cond_2a

    .line 391
    .line 392
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 393
    .line 394
    .line 395
    move-result v2

    .line 396
    if-nez v2, :cond_19

    .line 397
    .line 398
    goto/16 :goto_e

    .line 399
    .line 400
    :cond_19
    invoke-static {p2}, Lׅ/lp1;->K(Landroid/os/Bundle;)Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v2

    .line 404
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object p2

    .line 408
    if-eqz p2, :cond_1a

    .line 409
    .line 410
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 411
    .line 412
    .line 413
    move-result v3

    .line 414
    if-nez v3, :cond_1b

    .line 415
    .line 416
    :cond_1a
    move-object p2, v2

    .line 417
    :cond_1b
    if-eqz v2, :cond_2a

    .line 418
    .line 419
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 420
    .line 421
    .line 422
    move-result v3

    .line 423
    if-nez v3, :cond_1c

    .line 424
    .line 425
    goto/16 :goto_e

    .line 426
    .line 427
    :cond_1c
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 428
    .line 429
    .line 430
    move-result-object v3

    .line 431
    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v2

    .line 435
    new-instance v6, Lkotlin/text/Regex;

    .line 436
    .line 437
    const-string v7, " "

    .line 438
    .line 439
    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 440
    .line 441
    .line 442
    move-result-object v8

    .line 443
    invoke-direct {v6, v8}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v6, v2}, Lkotlin/text/Regex;->split(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 447
    .line 448
    .line 449
    move-result-object v2

    .line 450
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 451
    .line 452
    .line 453
    move-result v6

    .line 454
    sget-object v8, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 455
    .line 456
    if-nez v6, :cond_1e

    .line 457
    .line 458
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 459
    .line 460
    .line 461
    move-result v6

    .line 462
    invoke-interface {v2, v6}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 463
    .line 464
    .line 465
    move-result-object v6

    .line 466
    :goto_5
    invoke-interface {v6}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 467
    .line 468
    .line 469
    move-result v9

    .line 470
    if-eqz v9, :cond_1e

    .line 471
    .line 472
    invoke-interface {v6}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v9

    .line 476
    check-cast v9, Ljava/lang/String;

    .line 477
    .line 478
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 479
    .line 480
    .line 481
    move-result v9

    .line 482
    if-nez v9, :cond_1d

    .line 483
    .line 484
    goto :goto_5

    .line 485
    :cond_1d
    invoke-interface {v6}, Ljava/util/ListIterator;->nextIndex()I

    .line 486
    .line 487
    .line 488
    move-result v6

    .line 489
    add-int/2addr v6, v4

    .line 490
    invoke-static {v6, v2}, Lkotlin/collections/CollectionsKt;->b(ILjava/util/List;)Ljava/util/List;

    .line 491
    .line 492
    .line 493
    move-result-object v2

    .line 494
    goto :goto_6

    .line 495
    :cond_1e
    move-object v2, v8

    .line 496
    :goto_6
    new-array v6, v1, [Ljava/lang/String;

    .line 497
    .line 498
    invoke-interface {v2, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    move-result-object v2

    .line 502
    check-cast v2, [Ljava/lang/String;

    .line 503
    .line 504
    const v6, 0x7f08049a

    .line 505
    .line 506
    .line 507
    invoke-virtual {p0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v6

    .line 511
    invoke-virtual {v6, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v6

    .line 515
    new-instance v9, Lkotlin/text/Regex;

    .line 516
    .line 517
    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 518
    .line 519
    .line 520
    move-result-object v10

    .line 521
    invoke-direct {v9, v10}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 522
    .line 523
    .line 524
    invoke-virtual {v9, v6}, Lkotlin/text/Regex;->split(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 525
    .line 526
    .line 527
    move-result-object v6

    .line 528
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 529
    .line 530
    .line 531
    move-result v9

    .line 532
    if-nez v9, :cond_20

    .line 533
    .line 534
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 535
    .line 536
    .line 537
    move-result v9

    .line 538
    invoke-interface {v6, v9}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 539
    .line 540
    .line 541
    move-result-object v9

    .line 542
    :goto_7
    invoke-interface {v9}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 543
    .line 544
    .line 545
    move-result v10

    .line 546
    if-eqz v10, :cond_20

    .line 547
    .line 548
    invoke-interface {v9}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object v10

    .line 552
    check-cast v10, Ljava/lang/String;

    .line 553
    .line 554
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 555
    .line 556
    .line 557
    move-result v10

    .line 558
    if-nez v10, :cond_1f

    .line 559
    .line 560
    goto :goto_7

    .line 561
    :cond_1f
    invoke-interface {v9}, Ljava/util/ListIterator;->nextIndex()I

    .line 562
    .line 563
    .line 564
    move-result v9

    .line 565
    add-int/2addr v9, v4

    .line 566
    invoke-static {v9, v6}, Lkotlin/collections/CollectionsKt;->b(ILjava/util/List;)Ljava/util/List;

    .line 567
    .line 568
    .line 569
    move-result-object v6

    .line 570
    goto :goto_8

    .line 571
    :cond_20
    move-object v6, v8

    .line 572
    :goto_8
    new-array v9, v1, [Ljava/lang/String;

    .line 573
    .line 574
    invoke-interface {v6, v9}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    move-result-object v6

    .line 578
    check-cast v6, [Ljava/lang/String;

    .line 579
    .line 580
    invoke-static {v2, v6, v1}, Lׅ/lp1;->B([Ljava/lang/String;[Ljava/lang/String;Z)Z

    .line 581
    .line 582
    .line 583
    move-result v6

    .line 584
    if-eqz v6, :cond_21

    .line 585
    .line 586
    iput-object p2, v0, Lׅ/jg1;->X:Ljava/lang/String;

    .line 587
    .line 588
    invoke-virtual {p1}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 589
    .line 590
    .line 591
    move-result-object p0

    .line 592
    iput-object p0, v0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 593
    .line 594
    iput-object v5, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 595
    .line 596
    iput-boolean v1, v0, Lׅ/jg1;->B:Z

    .line 597
    .line 598
    return-object v0

    .line 599
    :cond_21
    const v6, 0x7f08007b

    .line 600
    .line 601
    .line 602
    invoke-virtual {p0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 603
    .line 604
    .line 605
    move-result-object v6

    .line 606
    invoke-virtual {v6, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v6

    .line 610
    new-instance v9, Lkotlin/text/Regex;

    .line 611
    .line 612
    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 613
    .line 614
    .line 615
    move-result-object v10

    .line 616
    invoke-direct {v9, v10}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 617
    .line 618
    .line 619
    invoke-virtual {v9, v6}, Lkotlin/text/Regex;->split(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 620
    .line 621
    .line 622
    move-result-object v6

    .line 623
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 624
    .line 625
    .line 626
    move-result v9

    .line 627
    if-nez v9, :cond_23

    .line 628
    .line 629
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 630
    .line 631
    .line 632
    move-result v9

    .line 633
    invoke-interface {v6, v9}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 634
    .line 635
    .line 636
    move-result-object v9

    .line 637
    :goto_9
    invoke-interface {v9}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 638
    .line 639
    .line 640
    move-result v10

    .line 641
    if-eqz v10, :cond_23

    .line 642
    .line 643
    invoke-interface {v9}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 644
    .line 645
    .line 646
    move-result-object v10

    .line 647
    check-cast v10, Ljava/lang/String;

    .line 648
    .line 649
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 650
    .line 651
    .line 652
    move-result v10

    .line 653
    if-nez v10, :cond_22

    .line 654
    .line 655
    goto :goto_9

    .line 656
    :cond_22
    invoke-interface {v9}, Ljava/util/ListIterator;->nextIndex()I

    .line 657
    .line 658
    .line 659
    move-result v9

    .line 660
    add-int/2addr v9, v4

    .line 661
    invoke-static {v9, v6}, Lkotlin/collections/CollectionsKt;->b(ILjava/util/List;)Ljava/util/List;

    .line 662
    .line 663
    .line 664
    move-result-object v6

    .line 665
    goto :goto_a

    .line 666
    :cond_23
    move-object v6, v8

    .line 667
    :goto_a
    new-array v9, v1, [Ljava/lang/String;

    .line 668
    .line 669
    invoke-interface {v6, v9}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 670
    .line 671
    .line 672
    move-result-object v6

    .line 673
    check-cast v6, [Ljava/lang/String;

    .line 674
    .line 675
    invoke-static {v2, v6, v1}, Lׅ/lp1;->B([Ljava/lang/String;[Ljava/lang/String;Z)Z

    .line 676
    .line 677
    .line 678
    move-result v6

    .line 679
    if-eqz v6, :cond_24

    .line 680
    .line 681
    iput-object p2, v0, Lׅ/jg1;->х:Ljava/lang/String;

    .line 682
    .line 683
    invoke-virtual {p1}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 684
    .line 685
    .line 686
    move-result-object p0

    .line 687
    iput-object p0, v0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 688
    .line 689
    iput-object v5, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 690
    .line 691
    iput-boolean v1, v0, Lׅ/jg1;->B:Z

    .line 692
    .line 693
    return-object v0

    .line 694
    :cond_24
    const v6, 0x7f08004d

    .line 695
    .line 696
    .line 697
    invoke-virtual {p0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 698
    .line 699
    .line 700
    move-result-object v6

    .line 701
    invoke-virtual {v6, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 702
    .line 703
    .line 704
    move-result-object v6

    .line 705
    new-instance v9, Lkotlin/text/Regex;

    .line 706
    .line 707
    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 708
    .line 709
    .line 710
    move-result-object v10

    .line 711
    invoke-direct {v9, v10}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 712
    .line 713
    .line 714
    invoke-virtual {v9, v6}, Lkotlin/text/Regex;->split(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 715
    .line 716
    .line 717
    move-result-object v6

    .line 718
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 719
    .line 720
    .line 721
    move-result v9

    .line 722
    if-nez v9, :cond_26

    .line 723
    .line 724
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 725
    .line 726
    .line 727
    move-result v9

    .line 728
    invoke-interface {v6, v9}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 729
    .line 730
    .line 731
    move-result-object v9

    .line 732
    :goto_b
    invoke-interface {v9}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 733
    .line 734
    .line 735
    move-result v10

    .line 736
    if-eqz v10, :cond_26

    .line 737
    .line 738
    invoke-interface {v9}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 739
    .line 740
    .line 741
    move-result-object v10

    .line 742
    check-cast v10, Ljava/lang/String;

    .line 743
    .line 744
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 745
    .line 746
    .line 747
    move-result v10

    .line 748
    if-nez v10, :cond_25

    .line 749
    .line 750
    goto :goto_b

    .line 751
    :cond_25
    invoke-interface {v9}, Ljava/util/ListIterator;->nextIndex()I

    .line 752
    .line 753
    .line 754
    move-result v9

    .line 755
    add-int/2addr v9, v4

    .line 756
    invoke-static {v9, v6}, Lkotlin/collections/CollectionsKt;->b(ILjava/util/List;)Ljava/util/List;

    .line 757
    .line 758
    .line 759
    move-result-object v6

    .line 760
    goto :goto_c

    .line 761
    :cond_26
    move-object v6, v8

    .line 762
    :goto_c
    new-array v9, v1, [Ljava/lang/String;

    .line 763
    .line 764
    invoke-interface {v6, v9}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 765
    .line 766
    .line 767
    move-result-object v6

    .line 768
    check-cast v6, [Ljava/lang/String;

    .line 769
    .line 770
    invoke-static {v2, v6, v1}, Lׅ/lp1;->B([Ljava/lang/String;[Ljava/lang/String;Z)Z

    .line 771
    .line 772
    .line 773
    move-result v6

    .line 774
    if-eqz v6, :cond_27

    .line 775
    .line 776
    iput-object p2, v0, Lׅ/jg1;->A:Ljava/lang/String;

    .line 777
    .line 778
    invoke-virtual {p1}, Lׅ/mg1;->getAlbums()Lׅ/se1;

    .line 779
    .line 780
    .line 781
    move-result-object p0

    .line 782
    iput-object p0, v0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 783
    .line 784
    iput-object v5, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 785
    .line 786
    iput-boolean v1, v0, Lׅ/jg1;->B:Z

    .line 787
    .line 788
    return-object v0

    .line 789
    :cond_27
    const v6, 0x7f08024f

    .line 790
    .line 791
    .line 792
    invoke-virtual {p0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 793
    .line 794
    .line 795
    move-result-object p0

    .line 796
    invoke-virtual {p0, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 797
    .line 798
    .line 799
    move-result-object p0

    .line 800
    new-instance v3, Lkotlin/text/Regex;

    .line 801
    .line 802
    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 803
    .line 804
    .line 805
    move-result-object v6

    .line 806
    invoke-direct {v3, v6}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 807
    .line 808
    .line 809
    invoke-virtual {v3, p0}, Lkotlin/text/Regex;->split(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 810
    .line 811
    .line 812
    move-result-object p0

    .line 813
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 814
    .line 815
    .line 816
    move-result v3

    .line 817
    if-nez v3, :cond_29

    .line 818
    .line 819
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 820
    .line 821
    .line 822
    move-result v3

    .line 823
    invoke-interface {p0, v3}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 824
    .line 825
    .line 826
    move-result-object v3

    .line 827
    :goto_d
    invoke-interface {v3}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 828
    .line 829
    .line 830
    move-result v6

    .line 831
    if-eqz v6, :cond_29

    .line 832
    .line 833
    invoke-interface {v3}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 834
    .line 835
    .line 836
    move-result-object v6

    .line 837
    check-cast v6, Ljava/lang/String;

    .line 838
    .line 839
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 840
    .line 841
    .line 842
    move-result v6

    .line 843
    if-nez v6, :cond_28

    .line 844
    .line 845
    goto :goto_d

    .line 846
    :cond_28
    invoke-interface {v3}, Ljava/util/ListIterator;->nextIndex()I

    .line 847
    .line 848
    .line 849
    move-result v3

    .line 850
    add-int/2addr v3, v4

    .line 851
    invoke-static {v3, p0}, Lkotlin/collections/CollectionsKt;->b(ILjava/util/List;)Ljava/util/List;

    .line 852
    .line 853
    .line 854
    move-result-object v8

    .line 855
    :cond_29
    new-array p0, v1, [Ljava/lang/String;

    .line 856
    .line 857
    invoke-interface {v8, p0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 858
    .line 859
    .line 860
    move-result-object p0

    .line 861
    check-cast p0, [Ljava/lang/String;

    .line 862
    .line 863
    invoke-static {v2, p0, v1}, Lׅ/lp1;->B([Ljava/lang/String;[Ljava/lang/String;Z)Z

    .line 864
    .line 865
    .line 866
    move-result p0

    .line 867
    if-eqz p0, :cond_2a

    .line 868
    .line 869
    iput-object p2, v0, Lׅ/jg1;->Х:Ljava/lang/String;

    .line 870
    .line 871
    invoke-virtual {p1}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 872
    .line 873
    .line 874
    move-result-object p0

    .line 875
    iput-object p0, v0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 876
    .line 877
    iput-object v5, v0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 878
    .line 879
    iput-boolean v1, v0, Lׅ/jg1;->B:Z

    .line 880
    .line 881
    :cond_2a
    :goto_e
    return-object v0

    .line 882
    :cond_2b
    :goto_f
    return-object v5

    .line 883
    :sswitch_data_0
    .sparse-switch
        -0x1ae4eb29 -> :sswitch_5
        0x352c518a -> :sswitch_4
        0x35306ef1 -> :sswitch_3
        0x357ddc9e -> :sswitch_2
        0x4c2698c5 -> :sswitch_1
        0x70ba6f8c -> :sswitch_0
    .end sparse-switch
.end method

.method public static В(Landroid/content/pm/PackageManager;)Z
    .locals 6

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/16 v3, 0x1e

    .line 6
    .line 7
    if-lt v0, v3, :cond_0

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v4, 0x0

    .line 12
    :goto_0
    const/16 v5, 0x17

    .line 13
    .line 14
    if-lt v0, v5, :cond_1

    .line 15
    .line 16
    if-ge v0, v3, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :goto_1
    invoke-static {p0}, Lׅ/lp1;->p(Landroid/content/pm/PackageManager;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    const/4 p0, 0x0

    .line 30
    :goto_2
    if-nez v4, :cond_4

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    if-eqz p0, :cond_3

    .line 35
    .line 36
    goto :goto_3

    .line 37
    :cond_3
    return v1

    .line 38
    :cond_4
    :goto_3
    return v2
.end method

.method public static К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    invoke-static {p0}, Lׅ/lp1;->O(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x6

    .line 6
    invoke-static {p0, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {p0, p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public static final Н(Landroid/view/View;Z)Lcom/auris/widget/list/PowerList;
    .locals 2

    .line 1
    :goto_0
    if-eqz p0, :cond_3

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, p0, Lcom/auris/widget/list/PowerList;

    .line 8
    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    check-cast p0, Lcom/auris/widget/list/PowerList;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    instance-of p1, v0, Lcom/auris/widget/list/PowerList;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    check-cast v0, Lcom/auris/widget/list/PowerList;

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    check-cast p0, Lcom/auris/widget/list/PowerList;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_2
    instance-of p0, v0, Landroid/view/View;

    .line 27
    .line 28
    if-eqz p0, :cond_3

    .line 29
    .line 30
    move-object p0, v0

    .line 31
    check-cast p0, Landroid/view/View;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_3
    const/4 p0, 0x0

    .line 35
    return-object p0
.end method

.method public static О(I)Ljava/lang/String;
    .locals 4

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    .line 3
    and-int/2addr v0, p0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const-string v0, " DESC"

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string v0, ""

    .line 10
    .line 11
    :goto_0
    const v1, -0x40000001    # -1.9999999f

    .line 12
    .line 13
    .line 14
    and-int/2addr p0, v1

    .line 15
    const-string v1, " COLLATE NOCASE "

    .line 16
    .line 17
    if-eqz p0, :cond_2

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    if-eq p0, v2, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lׅ/lp1;->Р()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0, v1, v0}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    invoke-static {}, Lׅ/lp1;->Р()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string v2, "album_artists.created_at"

    .line 36
    .line 37
    const-string v3, ", "

    .line 38
    .line 39
    invoke-static {v2, v0, v3, p0, v1}, Lׅ/su0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_2
    invoke-static {}, Lׅ/lp1;->Р()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p0, v1, v0}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method

.method public static Р()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->О:Lׅ/xu1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "album_artist_sort"

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const-string v0, "album_artist"

    .line 11
    .line 12
    return-object v0
.end method

.method public static С()Landroid/os/IBinder;
    .locals 7

    .line 1
    const-class v0, Lׅ/lp1;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lׅ/lp1;->В:Ljava/lang/Class;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    const-string v1, "android.os.ServiceManager"

    .line 11
    .line 12
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sput-object v1, Lׅ/lp1;->В:Ljava/lang/Class;

    .line 17
    .line 18
    const-string v4, "getService"

    .line 19
    .line 20
    new-array v5, v3, [Ljava/lang/Class;

    .line 21
    .line 22
    const-class v6, Ljava/lang/String;

    .line 23
    .line 24
    aput-object v6, v5, v2

    .line 25
    .line 26
    invoke-virtual {v1, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sput-object v1, Lׅ/lp1;->B:Ljava/lang/reflect/Method;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    sget-object v0, Lׅ/lp1;->B:Ljava/lang/reflect/Method;

    .line 37
    .line 38
    new-array v1, v3, [Ljava/lang/Object;

    .line 39
    .line 40
    const-string v3, "audio"

    .line 41
    .line 42
    aput-object v3, v1, v2

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/os/IBinder;

    .line 50
    .line 51
    return-object v0

    .line 52
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    throw v1
.end method

.method public static Х(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lׅ/lp1;->В(Landroid/content/pm/PackageManager;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v1, 0x1f

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const-string v3, "package"

    .line 17
    .line 18
    if-lt v0, v1, :cond_0

    .line 19
    .line 20
    new-instance p0, Landroid/content/Intent;

    .line 21
    .line 22
    const-string v0, "android.settings.APPLICATION_DETAILS_SETTINGS"

    .line 23
    .line 24
    invoke-direct {p0, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v3, p1, v2}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance v1, Landroid/content/Intent;

    .line 37
    .line 38
    const-string v4, "android.intent.action.AUTO_REVOKE_PERMISSIONS"

    .line 39
    .line 40
    invoke-direct {v1, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v3, p1, v2}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {v1, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const/16 v1, 0x1e

    .line 52
    .line 53
    if-lt v0, v1, :cond_1

    .line 54
    .line 55
    return-object p1

    .line 56
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0}, Lׅ/lp1;->p(Landroid/content/pm/PackageManager;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, p0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 73
    .line 74
    const-string p1, "Unused App Restriction features are not available on this device"

    .line 75
    .line 76
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p0
.end method

.method public static о()Z
    .locals 4

    .line 1
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 2
    .line 3
    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "lge"

    .line 10
    .line 11
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "samsung"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    return v0

    .line 32
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 33
    return v0
.end method

.method public static final с(ILandroid/content/Context;Ljava/lang/String;)V
    .locals 12

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "SkinVerificationLauncher"

    .line 4
    .line 5
    if-eqz p2, :cond_9

    .line 6
    .line 7
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    goto/16 :goto_6

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-nez v2, :cond_1

    .line 20
    .line 21
    move-object v2, p1

    .line 22
    :cond_1
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    new-instance v4, Landroid/content/Intent;

    .line 27
    .line 28
    const-string v5, "com.auris.audioplayer.SKIN_VERIFICATION"

    .line 29
    .line 30
    invoke-direct {v4, v5}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v4, p2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v7, 0x0

    .line 39
    :try_start_0
    invoke-virtual {v3, v4, v6}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    if-eqz v3, :cond_2

    .line 44
    .line 45
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->Н(Ljava/util/List;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Landroid/content/pm/ResolveInfo;

    .line 50
    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    iget-object v3, v3, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception v3

    .line 57
    invoke-static {v1, v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 58
    .line 59
    .line 60
    :cond_2
    move-object v3, v7

    .line 61
    :goto_0
    invoke-static {v2, p2}, Lׅ/qa0;->X(Landroid/content/Context;Ljava/lang/String;)Lׅ/vb1;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    if-eqz v4, :cond_3

    .line 66
    .line 67
    iget-object v4, v4, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v4, Ljava/lang/String;

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    move-object v4, v7

    .line 73
    :goto_1
    const/high16 v8, 0x10000000

    .line 74
    .line 75
    if-eqz v3, :cond_4

    .line 76
    .line 77
    if-eqz v4, :cond_4

    .line 78
    .line 79
    new-instance v9, Landroid/content/Intent;

    .line 80
    .line 81
    const-string v10, "com.auris.audioplayer.SKIN_VERIFIED"

    .line 82
    .line 83
    invoke-direct {v9, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    new-instance v10, Landroid/content/ComponentName;

    .line 87
    .line 88
    const-class v11, Lcom/auris/audioplayer/player/InternalAPIReceiver;

    .line 89
    .line 90
    invoke-direct {v10, v2, v11}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v9, v10}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 94
    .line 95
    .line 96
    move-result-object v9

    .line 97
    new-instance v10, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v10, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string v11, "/"

    .line 106
    .line 107
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v10

    .line 117
    const-string v11, "auraudioskin"

    .line 118
    .line 119
    invoke-static {v11, v10, v7}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    invoke-virtual {v9, v7}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 124
    .line 125
    .line 126
    move-result-object v7

    .line 127
    const-string v9, "target_pak"

    .line 128
    .line 129
    invoke-virtual {v7, v9, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    const-string v7, "target_signer_key"

    .line 134
    .line 135
    invoke-virtual {p2, v7, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    const-string v4, "target_skin_style_id"

    .line 140
    .line 141
    invoke-virtual {p2, v4, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    const/high16 p2, 0x54000000

    .line 146
    .line 147
    invoke-static {v2, v6, p0, p2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    new-instance p2, Landroid/content/Intent;

    .line 152
    .line 153
    invoke-direct {p2, v5}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    iget-object v2, v3, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 157
    .line 158
    iget-object v3, v3, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {p2, v2, v3}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    const-string v2, "token"

    .line 165
    .line 166
    invoke-virtual {p2, v2, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-virtual {p0, v8}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    :try_start_1
    invoke-virtual {p1, p0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 175
    .line 176
    .line 177
    goto/16 :goto_6

    .line 178
    .line 179
    :catchall_1
    move-exception p0

    .line 180
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 181
    .line 182
    .line 183
    goto/16 :goto_6

    .line 184
    .line 185
    :cond_4
    const-string p0, "com.auris.audioplayer.SKIN_MAIN"

    .line 186
    .line 187
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    if-nez v0, :cond_5

    .line 192
    .line 193
    move-object v0, p1

    .line 194
    :cond_5
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    :try_start_2
    new-instance v2, Landroid/content/Intent;

    .line 199
    .line 200
    invoke-direct {v2, p0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v2, p2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-virtual {v0, v2, v6}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    if-eqz v2, :cond_6

    .line 212
    .line 213
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->Н(Ljava/util/List;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    check-cast v2, Landroid/content/pm/ResolveInfo;

    .line 218
    .line 219
    if-eqz v2, :cond_6

    .line 220
    .line 221
    iget-object v2, v2, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 222
    .line 223
    goto :goto_2

    .line 224
    :catchall_2
    move-exception p0

    .line 225
    goto :goto_4

    .line 226
    :cond_6
    move-object v2, v7

    .line 227
    :goto_2
    if-eqz v2, :cond_7

    .line 228
    .line 229
    new-instance v0, Landroid/content/Intent;

    .line 230
    .line 231
    invoke-direct {v0, p0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    iget-object p0, v2, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 235
    .line 236
    iget-object v2, v2, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 237
    .line 238
    invoke-virtual {v0, p0, v2}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    :goto_3
    move-object v7, p0

    .line 243
    goto :goto_5

    .line 244
    :cond_7
    invoke-virtual {v0, p2}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 245
    .line 246
    .line 247
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 248
    goto :goto_3

    .line 249
    :goto_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 250
    .line 251
    const-string v2, "openSkinMain resolve pak="

    .line 252
    .line 253
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 264
    .line 265
    .line 266
    :goto_5
    if-nez v7, :cond_8

    .line 267
    .line 268
    const-string p0, "openSkinMain FAIL no launcher pak="

    .line 269
    .line 270
    invoke-static {p0, p2, v1}, Lׅ/su0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    goto :goto_6

    .line 274
    :cond_8
    invoke-virtual {v7, v8}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 275
    .line 276
    .line 277
    :try_start_3
    invoke-virtual {p1, v7}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 278
    .line 279
    .line 280
    goto :goto_6

    .line 281
    :catchall_3
    move-exception p0

    .line 282
    new-instance p1, Ljava/lang/StringBuilder;

    .line 283
    .line 284
    const-string v0, "openSkinMain start pak="

    .line 285
    .line 286
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    invoke-static {v1, p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 297
    .line 298
    .line 299
    :cond_9
    :goto_6
    return-void
.end method

.method public static у(Landroid/view/View;Ljava/lang/String;)Z
    .locals 9

    .line 1
    const-string v0, "_first_press"

    .line 2
    .line 3
    const-string v1, "BusActionBehavior"

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_4

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    :try_start_0
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    invoke-virtual {v5, v2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    if-eqz v2, :cond_4

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-nez v5, :cond_0

    .line 31
    .line 32
    goto :goto_3

    .line 33
    :cond_0
    sget-object v5, Lׅ/q8;->B:Lׅ/q8;

    .line 34
    .line 35
    invoke-virtual {v5, v1}, Lׅ/zt;->А(Ljava/lang/String;)Lׅ/o30;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v5, v0, v3}, Lׅ/x30;->getBoolean(Ljava/lang/String;Z)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_4

    .line 48
    .line 49
    iget-boolean v2, v5, Lׅ/x30;->B:Z

    .line 50
    .line 51
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 52
    .line 53
    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    new-instance v6, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    const/4 v6, 0x0

    .line 63
    :goto_0
    const/4 v7, 0x1

    .line 64
    if-nez v0, :cond_2

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    invoke-virtual {v5, v0, v7}, Lׅ/x30;->В(Ljava/lang/String;Z)Lׅ/q30;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    if-eqz v2, :cond_3

    .line 72
    .line 73
    if-eqz v8, :cond_3

    .line 74
    .line 75
    if-eqz v6, :cond_3

    .line 76
    .line 77
    invoke-interface {v6, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    :cond_3
    :goto_1
    invoke-virtual {v5}, Lׅ/o30;->Н()V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_1

    .line 81
    .line 82
    .line 83
    :try_start_1
    new-instance v0, Lׅ/ka;

    .line 84
    .line 85
    const/4 v2, 0x4

    .line 86
    invoke-direct {v0, v4, v2, p1}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    const-wide/16 v2, 0x3e8

    .line 90
    .line 91
    invoke-virtual {p0, v0, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_1
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 92
    .line 93
    .line 94
    return v7

    .line 95
    :catch_0
    move-exception p0

    .line 96
    const/4 v3, 0x1

    .line 97
    goto :goto_2

    .line 98
    :catch_1
    move-exception p0

    .line 99
    :goto_2
    const-string p1, ""

    .line 100
    .line 101
    invoke-static {v1, p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 102
    .line 103
    .line 104
    :cond_4
    :goto_3
    return v3
.end method

.method public static х(Landroid/os/Bundle;Landroid/os/Bundle;)Lׅ/jm1;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    move-object p0, p1

    .line 4
    :cond_0
    if-nez p0, :cond_1

    .line 5
    .line 6
    new-instance p0, Lׅ/jm1;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance p1, Lׅ/dn;

    .line 17
    .line 18
    invoke-static {}, Lkotlin/collections/MapsKt;->А()Ljava/util/Map;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-direct {p1, v0}, Lׅ/dn;-><init>(Ljava/util/Map;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lׅ/jm1;->В:Lׅ/dn;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    const-class p1, Lׅ/jm1;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/os/BaseBundle;->size()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 45
    .line 46
    invoke-direct {v0, p1}, Lkotlin/collections/builders/MapBuilder;-><init>(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_2

    .line 62
    .line 63
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v0, v1, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    new-instance p1, Lׅ/jm1;

    .line 85
    .line 86
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 87
    .line 88
    .line 89
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 90
    .line 91
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 92
    .line 93
    .line 94
    new-instance v0, Lׅ/dn;

    .line 95
    .line 96
    invoke-direct {v0, p0}, Lׅ/dn;-><init>(Ljava/util/Map;)V

    .line 97
    .line 98
    .line 99
    iput-object v0, p1, Lׅ/jm1;->В:Lׅ/dn;

    .line 100
    .line 101
    return-object p1
.end method


# virtual methods
.method public abstract i(Z)V
.end method

.method public abstract j(Z)V
.end method

.method public abstract k()V
.end method

.method public abstract р([Landroid/text/InputFilter;)[Landroid/text/InputFilter;
.end method
