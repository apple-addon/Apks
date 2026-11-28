.class public final Lׅ/d12;
.super Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;
.source "_"


# instance fields
.field public C:I

.field public c:I

.field public С:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/gk1;)V
    .locals 10

    .line 1
    sget-object v3, Lׅ/vp0;->B:[Ljava/lang/String;

    .line 2
    .line 3
    const/4 v8, 0x0

    .line 4
    const/16 v9, 0x180

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    move-object v7, p2

    .line 13
    invoke-direct/range {v0 .. v9}, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;-><init>(Landroid/content/Context;Z[Ljava/lang/String;ZZZLׅ/gk1;II)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput p1, v0, Lׅ/d12;->C:I

    .line 18
    .line 19
    iput p1, v0, Lׅ/d12;->c:I

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    iput-object p1, v0, Lׅ/d12;->С:Ljava/lang/String;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final fileFound(Ljava/lang/String;IIIJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    sget p2, Lׅ/gk0;->В:I

    .line 2
    .line 3
    int-to-long p2, p2

    .line 4
    const/4 p4, 0x1

    .line 5
    cmp-long p7, p5, p2

    .line 6
    .line 7
    if-lez p7, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p1}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iget p3, p0, Lׅ/d12;->C:I

    .line 15
    .line 16
    const/16 p7, 0xa

    .line 17
    .line 18
    if-lt p3, p7, :cond_1

    .line 19
    .line 20
    if-ne p3, p7, :cond_2

    .line 21
    .line 22
    iget p3, p0, Lׅ/d12;->c:I

    .line 23
    .line 24
    int-to-long p8, p3

    .line 25
    cmp-long p3, p5, p8

    .line 26
    .line 27
    if-lez p3, :cond_2

    .line 28
    .line 29
    :cond_1
    const-string p3, "folder"

    .line 30
    .line 31
    const/4 p8, 0x6

    .line 32
    const/4 p9, 0x0

    .line 33
    invoke-static {p9, p2, p8, p3}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result p3

    .line 37
    if-nez p3, :cond_5

    .line 38
    .line 39
    const-string p3, "cover"

    .line 40
    .line 41
    const/4 p8, 0x5

    .line 42
    invoke-static {p9, p2, p8, p3}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    if-nez p3, :cond_5

    .line 47
    .line 48
    const-string p3, "albumart"

    .line 49
    .line 50
    const/16 p8, 0x8

    .line 51
    .line 52
    invoke-static {p9, p2, p8, p3}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    iget p2, p0, Lׅ/d12;->C:I

    .line 60
    .line 61
    if-ne p2, p4, :cond_3

    .line 62
    .line 63
    iget p3, p0, Lׅ/d12;->c:I

    .line 64
    .line 65
    int-to-long p7, p3

    .line 66
    cmp-long p3, p5, p7

    .line 67
    .line 68
    if-lez p3, :cond_3

    .line 69
    .line 70
    long-to-int p2, p5

    .line 71
    iput p2, p0, Lׅ/d12;->c:I

    .line 72
    .line 73
    iput-object p1, p0, Lׅ/d12;->С:Ljava/lang/String;

    .line 74
    .line 75
    return p4

    .line 76
    :cond_3
    if-nez p2, :cond_4

    .line 77
    .line 78
    const-wide/16 p2, 0x1000

    .line 79
    .line 80
    cmp-long p7, p5, p2

    .line 81
    .line 82
    if-ltz p7, :cond_4

    .line 83
    .line 84
    iput p4, p0, Lׅ/d12;->C:I

    .line 85
    .line 86
    long-to-int p2, p5

    .line 87
    iput p2, p0, Lׅ/d12;->c:I

    .line 88
    .line 89
    iput-object p1, p0, Lׅ/d12;->С:Ljava/lang/String;

    .line 90
    .line 91
    :cond_4
    :goto_0
    return p4

    .line 92
    :cond_5
    :goto_1
    long-to-int p2, p5

    .line 93
    iput p2, p0, Lׅ/d12;->c:I

    .line 94
    .line 95
    iput p7, p0, Lׅ/d12;->C:I

    .line 96
    .line 97
    iput-object p1, p0, Lׅ/d12;->С:Ljava/lang/String;

    .line 98
    .line 99
    return p4
.end method
