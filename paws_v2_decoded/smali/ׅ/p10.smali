.class public final Lׅ/p10;
.super Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;
.source "_"


# instance fields
.field public final synthetic K:Ljava/lang/AutoCloseable;

.field public final synthetic x:I

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/util/regex/Matcher;Landroid/database/MatrixCursor;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/p10;->x:I

    .line 1
    iput-object p1, p0, Lׅ/p10;->y:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/p10;->K:Ljava/lang/AutoCloseable;

    const/4 p1, 0x1

    const/4 p2, 0x0

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, p2, v0}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;-><init>(ZZZ[Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lׅ/q10;Lׅ/ob2;[Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/p10;->x:I

    iput-object p1, p0, Lׅ/p10;->y:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/p10;->K:Ljava/lang/AutoCloseable;

    const/4 p1, 0x1

    const/4 p2, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p2, p3}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;-><init>(ZZZ[Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final fileFound(Ljava/lang/String;IIIJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget p2, p0, Lׅ/p10;->x:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p2, p0, Lׅ/p10;->y:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p2, Ljava/util/regex/Matcher;

    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p2}, Ljava/util/regex/Matcher;->matches()Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-eqz p2, :cond_1

    .line 25
    .line 26
    :cond_0
    iget-object p2, p0, Lׅ/p10;->K:Ljava/lang/AutoCloseable;

    .line 27
    .line 28
    check-cast p2, Landroid/database/MatrixCursor;

    .line 29
    .line 30
    invoke-virtual {p2}, Landroid/database/MatrixCursor;->newRow()Landroid/database/MatrixCursor$RowBuilder;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p2, p1}, Landroid/database/MatrixCursor$RowBuilder;->add(Ljava/lang/Object;)Landroid/database/MatrixCursor$RowBuilder;

    .line 35
    .line 36
    .line 37
    invoke-static {p7, p8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p2, p1}, Landroid/database/MatrixCursor$RowBuilder;->add(Ljava/lang/Object;)Landroid/database/MatrixCursor$RowBuilder;

    .line 42
    .line 43
    .line 44
    invoke-static {p5, p6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p2, p1}, Landroid/database/MatrixCursor$RowBuilder;->add(Ljava/lang/Object;)Landroid/database/MatrixCursor$RowBuilder;

    .line 49
    .line 50
    .line 51
    :cond_1
    const/4 p1, 0x1

    .line 52
    return p1

    .line 53
    :pswitch_0
    iget-object p2, p0, Lׅ/p10;->y:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p2, Lׅ/q10;

    .line 56
    .line 57
    iget-boolean p2, p2, Lׅ/r10;->A:Z

    .line 58
    .line 59
    if-eqz p2, :cond_2

    .line 60
    .line 61
    const/4 p1, 0x0

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    invoke-static {p1}, Lׅ/vp0;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p2}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-static {p1}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    const-string p4, "/"

    .line 79
    .line 80
    invoke-static {p2, p4, p3}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    iget-object p3, p0, Lׅ/p10;->K:Ljava/lang/AutoCloseable;

    .line 85
    .line 86
    check-cast p3, Lׅ/ob2;

    .line 87
    .line 88
    const/4 p4, 0x1

    .line 89
    invoke-virtual {p3, p4, p2, p1}, Lׅ/ob2;->В(ILjava/lang/String;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    const/4 p1, 0x1

    .line 93
    :goto_0
    return p1

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
