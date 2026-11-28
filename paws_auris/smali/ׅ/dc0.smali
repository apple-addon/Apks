.class public final Lׅ/dc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/lv;
.implements Lׅ/dn2;


# static fields
.field public static A:Landroid/content/res/Resources;

.field public static final B:Lׅ/dc0;

.field public static final H:Lׅ/dc0;

.field public static final K:Lׅ/dc0;

.field public static final P:Lׅ/dc0;

.field public static X:Landroid/content/res/Resources$Theme;

.field public static final x:Lׅ/dc0;

.field public static final y:Lׅ/dc0;

.field public static final Р:Lׅ/dc0;

.field public static final р:Lׅ/dc0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/dc0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/dc0;->B:Lׅ/dc0;

    .line 7
    .line 8
    new-instance v0, Lׅ/dc0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/dc0;->x:Lׅ/dc0;

    .line 14
    .line 15
    new-instance v0, Lׅ/dc0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/dc0;->y:Lׅ/dc0;

    .line 21
    .line 22
    new-instance v0, Lׅ/dc0;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/dc0;->K:Lׅ/dc0;

    .line 28
    .line 29
    new-instance v0, Lׅ/dc0;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/dc0;->H:Lׅ/dc0;

    .line 35
    .line 36
    new-instance v0, Lׅ/dc0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/dc0;->Р:Lׅ/dc0;

    .line 42
    .line 43
    new-instance v0, Lׅ/dc0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/dc0;->P:Lׅ/dc0;

    .line 49
    .line 50
    new-instance v0, Lׅ/dc0;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lׅ/dc0;->р:Lׅ/dc0;

    .line 56
    .line 57
    return-void
.end method

.method public static final B([Lׅ/x61;I[Lׅ/x61;I)V
    .locals 4

    .line 1
    array-length v0, p0

    .line 2
    array-length v1, p2

    .line 3
    :cond_0
    :goto_0
    if-lez v0, :cond_2

    .line 4
    .line 5
    if-lez v1, :cond_2

    .line 6
    .line 7
    array-length v2, p0

    .line 8
    sub-int/2addr v2, p1

    .line 9
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    array-length v3, p2

    .line 14
    sub-int/2addr v3, p3

    .line 15
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-static {p0, p1, p2, p3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 24
    .line 25
    .line 26
    sub-int/2addr v0, v2

    .line 27
    sub-int/2addr v1, v2

    .line 28
    add-int/2addr p1, v2

    .line 29
    add-int/2addr p3, v2

    .line 30
    array-length v2, p0

    .line 31
    if-lt p1, v2, :cond_1

    .line 32
    .line 33
    array-length v2, p0

    .line 34
    sub-int/2addr p1, v2

    .line 35
    :cond_1
    array-length v2, p2

    .line 36
    if-lt p3, v2, :cond_0

    .line 37
    .line 38
    array-length v2, p2

    .line 39
    sub-int/2addr p3, v2

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    return-void
.end method

.method public static K(Lokio/Path;Lokio/Path;)Lokio/Path;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lokio/Path;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Lׅ/zd1;->x:Lokio/Path;

    .line 11
    .line 12
    invoke-virtual {p0}, Lokio/Path;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0, p1}, Lkotlin/text/StringsKt;->С(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const/16 p1, 0x5c

    .line 21
    .line 22
    const/16 v1, 0x2f

    .line 23
    .line 24
    invoke-static {p0, p1, v1}, Lkotlin/text/StringsKt;->b(Ljava/lang/String;CC)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {v0, p0}, Lokio/Path;->resolve(Ljava/lang/String;)Lokio/Path;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static x(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/CharSequence;
    .locals 4

    .line 1
    const v0, 0x1010435

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->u(Landroid/content/Context;I)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    new-instance v0, Landroid/text/SpannableStringBuilder;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    new-instance p1, Landroid/text/SpannableString;

    .line 14
    .line 15
    invoke-direct {p1, p2}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    const/4 p2, 0x1

    .line 19
    const/16 v1, 0x21

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    if-eqz p4, :cond_0

    .line 23
    .line 24
    new-instance p4, Landroid/text/style/StyleSpan;

    .line 25
    .line 26
    invoke-direct {p4, p2}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/text/SpannableString;->length()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-virtual {p1, p4, v2, v3, v1}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 34
    .line 35
    .line 36
    new-instance p4, Landroid/text/style/ForegroundColorSpan;

    .line 37
    .line 38
    invoke-direct {p4, p0}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/text/SpannableString;->length()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-virtual {p1, p4, v2, v3, v1}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 46
    .line 47
    .line 48
    :cond_0
    new-instance p4, Landroid/text/SpannableString;

    .line 49
    .line 50
    invoke-direct {p4, p3}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    if-eqz p5, :cond_1

    .line 54
    .line 55
    new-instance p3, Landroid/text/style/StyleSpan;

    .line 56
    .line 57
    invoke-direct {p3, p2}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p4}, Landroid/text/SpannableString;->length()I

    .line 61
    .line 62
    .line 63
    move-result p5

    .line 64
    invoke-virtual {p4, p3, v2, p5, v1}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 65
    .line 66
    .line 67
    new-instance p3, Landroid/text/style/ForegroundColorSpan;

    .line 68
    .line 69
    invoke-direct {p3, p0}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p4}, Landroid/text/SpannableString;->length()I

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    invoke-virtual {p4, p3, v2, p0, v1}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 77
    .line 78
    .line 79
    :cond_1
    const-string p0, "%1$s"

    .line 80
    .line 81
    const-string p3, "%2$s"

    .line 82
    .line 83
    filled-new-array {p0, p3}, [Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    const/4 p3, 0x2

    .line 88
    new-array p3, p3, [Ljava/lang/CharSequence;

    .line 89
    .line 90
    aput-object p1, p3, v2

    .line 91
    .line 92
    aput-object p4, p3, p2

    .line 93
    .line 94
    invoke-static {v0, p0, p3}, Landroid/text/TextUtils;->replace(Ljava/lang/CharSequence;[Ljava/lang/String;[Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0
.end method

.method public static final А(Lokio/Path;)Z
    .locals 1

    .line 1
    sget-object v0, Lׅ/zd1;->x:Lokio/Path;

    .line 2
    .line 3
    invoke-virtual {p0}, Lokio/Path;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, ".class"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/text/StringsKt;->x(Ljava/lang/String;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    xor-int/lit8 p0, p0, 0x1

    .line 14
    .line 15
    return p0
.end method

.method public static К(Ljava/util/List;Ljava/util/Collection;)Ljava/util/List;
    .locals 6

    .line 1
    sget-object v0, Lׅ/xx;->B:Lׅ/xx;

    .line 2
    .line 3
    const-string v1, "sortedRecords"

    .line 4
    .line 5
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "withRecords"

    .line 9
    .line 10
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {p1, v0}, Lkotlin/collections/CollectionsKt;->a(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    invoke-static {}, Lkotlin/collections/CollectionsKt;->у()Lkotlin/collections/builders/ListBuilder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0, p0}, Lkotlin/collections/builders/ListBuilder;->addAll(Ljava/util/Collection;)Z

    .line 36
    .line 37
    .line 38
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lׅ/dy;

    .line 53
    .line 54
    invoke-static {v0, p1}, Lkotlin/collections/CollectionsKt;->X(Lkotlin/collections/builders/ListBuilder;Lׅ/dy;)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-ltz v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Lkotlin/collections/builders/ListBuilder;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Lׅ/dy;

    .line 65
    .line 66
    iget p1, p1, Lׅ/dy;->А:I

    .line 67
    .line 68
    new-instance v3, Lׅ/dy;

    .line 69
    .line 70
    iget-object v4, v2, Lׅ/dy;->В:Ljava/lang/String;

    .line 71
    .line 72
    iget-object v5, v2, Lׅ/dy;->B:Ljava/lang/String;

    .line 73
    .line 74
    iget v2, v2, Lׅ/dy;->А:I

    .line 75
    .line 76
    add-int/2addr v2, p1

    .line 77
    invoke-direct {v3, v4, v5, v2}, Lׅ/dy;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1, v3}, Lkotlin/collections/builders/ListBuilder;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    neg-int v1, v1

    .line 85
    add-int/lit8 v1, v1, -0x1

    .line 86
    .line 87
    invoke-virtual {v0, v1, p1}, Lkotlin/collections/builders/ListBuilder;->add(ILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_3
    invoke-virtual {v0}, Lkotlin/collections/AbstractMutableList;->getSize()I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    const/16 p1, 0xf

    .line 96
    .line 97
    if-le p0, p1, :cond_6

    .line 98
    .line 99
    sget-object p0, Lkotlin/random/Random;->Default:Lkotlin/random/Random$Default;

    .line 100
    .line 101
    invoke-static {}, Lkotlin/random/PlatformRandomKt;->asJavaRandom()Ljava/util/Random;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    const/4 p1, 0x0

    .line 106
    :goto_1
    invoke-virtual {v0}, Lkotlin/collections/AbstractMutableList;->getSize()I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    const/16 v2, 0xe

    .line 111
    .line 112
    if-le v1, v2, :cond_4

    .line 113
    .line 114
    invoke-virtual {v0}, Lkotlin/collections/AbstractMutableList;->getSize()I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    invoke-virtual {p0, v1}, Ljava/util/Random;->nextInt(I)I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    invoke-virtual {v0, v1}, Lkotlin/collections/AbstractMutableList;->removeAt(I)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    check-cast v1, Lׅ/dy;

    .line 127
    .line 128
    iget v1, v1, Lׅ/dy;->А:I

    .line 129
    .line 130
    add-int/2addr p1, v1

    .line 131
    goto :goto_1

    .line 132
    :cond_4
    new-instance p0, Lׅ/dy;

    .line 133
    .line 134
    const-string v1, "unknown"

    .line 135
    .line 136
    const-string v2, "max_size_exceeded"

    .line 137
    .line 138
    invoke-direct {p0, v1, v2, p1}, Lׅ/dy;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 139
    .line 140
    .line 141
    invoke-static {v0, p0}, Lkotlin/collections/CollectionsKt;->X(Lkotlin/collections/builders/ListBuilder;Lׅ/dy;)I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-ltz v1, :cond_5

    .line 146
    .line 147
    invoke-virtual {v0, v1}, Lkotlin/collections/builders/ListBuilder;->get(I)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    check-cast p0, Lׅ/dy;

    .line 152
    .line 153
    new-instance v2, Lׅ/dy;

    .line 154
    .line 155
    iget-object v3, p0, Lׅ/dy;->В:Ljava/lang/String;

    .line 156
    .line 157
    iget-object v4, p0, Lׅ/dy;->B:Ljava/lang/String;

    .line 158
    .line 159
    iget p0, p0, Lׅ/dy;->А:I

    .line 160
    .line 161
    add-int/2addr p0, p1

    .line 162
    invoke-direct {v2, v3, v4, p0}, Lׅ/dy;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0, v1, v2}, Lkotlin/collections/builders/ListBuilder;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_5
    neg-int p1, v1

    .line 170
    add-int/lit8 p1, p1, -0x1

    .line 171
    .line 172
    invoke-virtual {v0, p1, p0}, Lkotlin/collections/builders/ListBuilder;->add(ILjava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_6
    :goto_2
    invoke-virtual {v0}, Lkotlin/collections/builders/ListBuilder;->build()Lkotlin/collections/builders/ListBuilder;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    return-object p0
.end method

.method public static Х(Lcom/auris/app/base/BaseApplication;[Ljava/lang/String;Ljava/lang/String;Lׅ/ft0;)Lׅ/i7;
    .locals 12

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p3, p0, Landroid/content/pm/ApplicationInfo;->splitSourceDirs:[Ljava/lang/String;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    array-length v2, p3

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    array-length v2, p3

    .line 15
    add-int/2addr v2, v1

    .line 16
    new-array v2, v2, [Ljava/lang/String;

    .line 17
    .line 18
    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 19
    .line 20
    aput-object p0, v2, v0

    .line 21
    .line 22
    array-length p0, p3

    .line 23
    invoke-static {p3, v0, v2, v1, p0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 28
    .line 29
    filled-new-array {p0}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    :goto_0
    array-length p0, v2

    .line 34
    const/4 p3, 0x0

    .line 35
    move-object v4, p3

    .line 36
    const/4 v3, 0x0

    .line 37
    :goto_1
    if-ge v3, p0, :cond_6

    .line 38
    .line 39
    aget-object v5, v2, v3

    .line 40
    .line 41
    const/4 v6, 0x0

    .line 42
    :goto_2
    add-int/lit8 v7, v6, 0x1

    .line 43
    .line 44
    const/4 v8, 0x5

    .line 45
    if-ge v6, v8, :cond_1

    .line 46
    .line 47
    :try_start_0
    new-instance v6, Ljava/util/zip/ZipFile;

    .line 48
    .line 49
    new-instance v9, Ljava/io/File;

    .line 50
    .line 51
    invoke-direct {v9, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-direct {v6, v9, v1}, Ljava/util/zip/ZipFile;-><init>(Ljava/io/File;I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    .line 57
    move-object v4, v6

    .line 58
    goto :goto_3

    .line 59
    :catch_0
    nop

    .line 60
    move v6, v7

    .line 61
    goto :goto_2

    .line 62
    :cond_1
    :goto_3
    if-nez v4, :cond_2

    .line 63
    .line 64
    goto :goto_6

    .line 65
    :cond_2
    const/4 v5, 0x0

    .line 66
    :goto_4
    add-int/lit8 v6, v5, 0x1

    .line 67
    .line 68
    if-ge v5, v8, :cond_5

    .line 69
    .line 70
    array-length v5, p1

    .line 71
    const/4 v7, 0x0

    .line 72
    :goto_5
    if-ge v7, v5, :cond_4

    .line 73
    .line 74
    aget-object v9, p1, v7

    .line 75
    .line 76
    new-instance v10, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string v11, "lib"

    .line 79
    .line 80
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sget-char v11, Ljava/io/File;->separatorChar:C

    .line 84
    .line 85
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v10, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    invoke-virtual {v4, v9}, Ljava/util/zip/ZipFile;->getEntry(Ljava/lang/String;)Ljava/util/zip/ZipEntry;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    if-eqz v9, :cond_3

    .line 106
    .line 107
    new-instance p0, Lׅ/i7;

    .line 108
    .line 109
    const/4 p1, 0x3

    .line 110
    invoke-direct {p0, p1}, Lׅ/i7;-><init>(I)V

    .line 111
    .line 112
    .line 113
    iput-object v4, p0, Lׅ/i7;->A:Ljava/lang/Object;

    .line 114
    .line 115
    iput-object v9, p0, Lׅ/i7;->X:Ljava/lang/Object;

    .line 116
    .line 117
    return-object p0

    .line 118
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 119
    .line 120
    goto :goto_5

    .line 121
    :cond_4
    move v5, v6

    .line 122
    goto :goto_4

    .line 123
    :cond_5
    :goto_6
    add-int/lit8 v3, v3, 0x1

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_6
    return-object p3
.end method

.method public static у()I
    .locals 5

    .line 1
    sget-object v0, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "theme"

    .line 5
    .line 6
    if-eqz v0, :cond_6

    .line 7
    .line 8
    const v3, 0x7f010600

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v3}, Lcom/auris/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sget-object v3, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 16
    .line 17
    if-eqz v3, :cond_5

    .line 18
    .line 19
    const v4, 0x7f010ada

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Lcom/auris/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    add-int/2addr v3, v0

    .line 27
    sget-object v0, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 28
    .line 29
    if-eqz v0, :cond_4

    .line 30
    .line 31
    const v4, 0x7f010797

    .line 32
    .line 33
    .line 34
    invoke-static {v0, v4}, Lcom/auris/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    mul-int/lit8 v0, v0, 0x2

    .line 39
    .line 40
    add-int/2addr v0, v3

    .line 41
    sget-object v3, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 42
    .line 43
    if-eqz v3, :cond_3

    .line 44
    .line 45
    const v4, 0x7f01059d

    .line 46
    .line 47
    .line 48
    invoke-static {v3, v4}, Lcom/auris/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    add-int/2addr v3, v0

    .line 53
    sget-object v0, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    const v4, 0x7f01082d

    .line 58
    .line 59
    .line 60
    invoke-static {v0, v4}, Lcom/auris/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    add-int/2addr v0, v3

    .line 65
    sget-object v3, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 66
    .line 67
    if-eqz v3, :cond_1

    .line 68
    .line 69
    const v4, 0x7f0105d0

    .line 70
    .line 71
    .line 72
    invoke-static {v3, v4}, Lcom/auris/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    add-int/2addr v3, v0

    .line 77
    sget-object v0, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 78
    .line 79
    if-eqz v0, :cond_0

    .line 80
    .line 81
    const v1, 0x7f01059e

    .line 82
    .line 83
    .line 84
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    add-int/2addr v0, v3

    .line 89
    return v0

    .line 90
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw v1

    .line 94
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw v1

    .line 98
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw v1

    .line 102
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw v1

    .line 106
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw v1

    .line 110
    :cond_5
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw v1

    .line 114
    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw v1
.end method

.method public static х(Ljava/io/Closeable;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    :catch_0
    :cond_0
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/Class;)Lׅ/mn2;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v0, "This should never be called."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public X(Ljava/lang/Class;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public y(Landroid/content/res/TypedArray;I)I
    .locals 3

    .line 1
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getType(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    const/4 v2, 0x5

    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-virtual {p0, p1}, Lׅ/dc0;->В(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_0
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :cond_1
    return v1
.end method

.method public В(I)I
    .locals 5

    .line 1
    const v0, 0x7f0d04d0

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const v2, 0x7f010797

    .line 6
    .line 7
    .line 8
    const v3, 0x7f010600

    .line 9
    .line 10
    .line 11
    const-string v4, "theme"

    .line 12
    .line 13
    if-ne p1, v0, :cond_2

    .line 14
    .line 15
    sget-object p1, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-static {p1, v3}, Lcom/auris/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    sget-object v0, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-static {v0, v2}, Lcom/auris/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    :goto_0
    add-int/2addr v0, p1

    .line 32
    return v0

    .line 33
    :cond_0
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v1

    .line 37
    :cond_1
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v1

    .line 41
    :cond_2
    const v0, 0x7f0d04cf

    .line 42
    .line 43
    .line 44
    if-ne p1, v0, :cond_8

    .line 45
    .line 46
    sget-object p1, Lׅ/c40;->j0:Lׅ/xu1;

    .line 47
    .line 48
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 49
    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    invoke-static {}, Lׅ/dc0;->у()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    return p1

    .line 57
    :cond_3
    sget-object p1, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 58
    .line 59
    if-eqz p1, :cond_7

    .line 60
    .line 61
    invoke-static {p1, v3}, Lcom/auris/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    sget-object v0, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 66
    .line 67
    if-eqz v0, :cond_6

    .line 68
    .line 69
    const v3, 0x7f010ada

    .line 70
    .line 71
    .line 72
    invoke-static {v0, v3}, Lcom/auris/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    add-int/2addr v0, p1

    .line 77
    sget-object p1, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 78
    .line 79
    if-eqz p1, :cond_5

    .line 80
    .line 81
    invoke-static {p1, v2}, Lcom/auris/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    mul-int/lit8 p1, p1, 0x2

    .line 86
    .line 87
    add-int/2addr p1, v0

    .line 88
    sget-object v0, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 89
    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    const v1, 0x7f01059d

    .line 93
    .line 94
    .line 95
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    goto :goto_0

    .line 100
    :cond_4
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw v1

    .line 104
    :cond_5
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw v1

    .line 108
    :cond_6
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw v1

    .line 112
    :cond_7
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw v1

    .line 116
    :cond_8
    const v0, 0x7f0d067e

    .line 117
    .line 118
    .line 119
    if-ne p1, v0, :cond_9

    .line 120
    .line 121
    invoke-static {}, Lׅ/dc0;->у()I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    return p1

    .line 126
    :cond_9
    const v0, 0x7f0d0024

    .line 127
    .line 128
    .line 129
    if-ne p1, v0, :cond_c

    .line 130
    .line 131
    sget-object p1, Lׅ/dc0;->A:Landroid/content/res/Resources;

    .line 132
    .line 133
    const-string v0, "resources"

    .line 134
    .line 135
    if-eqz p1, :cond_b

    .line 136
    .line 137
    const v2, 0x7f0b00e2

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    sget-object v2, Lׅ/dc0;->A:Landroid/content/res/Resources;

    .line 145
    .line 146
    if-eqz v2, :cond_a

    .line 147
    .line 148
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 153
    .line 154
    const/high16 v1, 0x41000000    # 8.0f

    .line 155
    .line 156
    mul-float v1, v1, v0

    .line 157
    .line 158
    invoke-static {v1}, Lkotlin/math/MathKt;->А(F)I

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    goto/16 :goto_0

    .line 163
    .line 164
    :cond_a
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw v1

    .line 168
    :cond_b
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    throw v1

    .line 172
    :cond_c
    const/4 p1, 0x0

    .line 173
    return p1
.end method
