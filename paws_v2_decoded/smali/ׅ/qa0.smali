.class public final Lׅ/qa0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/coroutines/CoroutineContext$Key;
.implements Lׅ/qm2;


# static fields
.field public static final A:Lׅ/qa0;

.field public static final synthetic B:Lׅ/qa0;

.field public static final H:Lׅ/qa0;

.field public static final K:Lׅ/qa0;

.field public static final X:Lׅ/qa0;

.field public static final x:Lׅ/qa0;

.field public static final y:Lׅ/qa0;

.field public static final Р:Lׅ/qa0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/qa0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/qa0;->B:Lׅ/qa0;

    .line 7
    .line 8
    new-instance v0, Lׅ/qa0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/qa0;->A:Lׅ/qa0;

    .line 14
    .line 15
    new-instance v0, Lׅ/qa0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/qa0;->X:Lׅ/qa0;

    .line 21
    .line 22
    new-instance v0, Lׅ/qa0;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/qa0;->x:Lׅ/qa0;

    .line 28
    .line 29
    new-instance v0, Lׅ/qa0;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/qa0;->y:Lׅ/qa0;

    .line 35
    .line 36
    new-instance v0, Lׅ/qa0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/qa0;->K:Lׅ/qa0;

    .line 42
    .line 43
    new-instance v0, Lׅ/qa0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/qa0;->H:Lׅ/qa0;

    .line 49
    .line 50
    new-instance v0, Lׅ/qa0;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lׅ/qa0;->Р:Lׅ/qa0;

    .line 56
    .line 57
    return-void
.end method

.method public static final B(Lokio/Path;)Z
    .locals 1

    .line 1
    sget-object v0, Lׅ/oc1;->x:Lokio/Path;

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

.method public static final А(Lׅ/ab2;)V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->о:Z

    .line 2
    .line 3
    sget-object v0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->o:Lׅ/ka1;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/ka1;->A:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object v0, v0, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ljava/util/HashSet;

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    monitor-exit v1

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    monitor-exit v1

    .line 19
    throw p0
.end method

.method public static final В([Lׅ/s51;I[Lׅ/s51;I)V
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

.method public static Х(Lokio/Path;Lokio/Path;)Lokio/Path;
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
    sget-object v0, Lׅ/oc1;->x:Lokio/Path;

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

.method public static х(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/CharSequence;
    .locals 4

    .line 1
    const v0, 0x1010435

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->u(Landroid/content/Context;I)I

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


# virtual methods
.method public A(Ljava/lang/Class;)Lׅ/zm2;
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
