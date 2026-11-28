.class public final Lׅ/l80;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final K:Lׅ/k80;

.field public static final X:Lׅ/z4;

.field public static final x:Lׅ/k80;

.field public static final y:Lׅ/k80;

.field public static final К:Lׅ/k80;

.field public static final Н:Lׅ/k80;

.field public static final у:Lׅ/k80;


# instance fields
.field public final A:Ljava/lang/StringBuilder;

.field public final B:Ljava/lang/String;

.field public final А:Lׅ/z4;

.field public final В:Ljava/lang/String;

.field public Х:I

.field public final х:Ljava/util/ArrayDeque;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/z4;

    .line 2
    .line 3
    const-string v1, "^$.?+*\\[]{}()"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/z4;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/l80;->X:Lׅ/z4;

    .line 9
    .line 10
    new-instance v0, Lׅ/k80;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, v1}, Lׅ/k80;-><init>(I)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lׅ/l80;->x:Lׅ/k80;

    .line 17
    .line 18
    new-instance v0, Lׅ/k80;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-direct {v0, v1}, Lׅ/k80;-><init>(I)V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lׅ/l80;->y:Lׅ/k80;

    .line 25
    .line 26
    new-instance v0, Lׅ/k80;

    .line 27
    .line 28
    const/4 v1, 0x2

    .line 29
    invoke-direct {v0, v1}, Lׅ/k80;-><init>(I)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lׅ/l80;->у:Lׅ/k80;

    .line 33
    .line 34
    new-instance v0, Lׅ/k80;

    .line 35
    .line 36
    const/4 v1, 0x3

    .line 37
    invoke-direct {v0, v1}, Lׅ/k80;-><init>(I)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lׅ/l80;->К:Lׅ/k80;

    .line 41
    .line 42
    new-instance v0, Lׅ/k80;

    .line 43
    .line 44
    const/4 v1, 0x4

    .line 45
    invoke-direct {v0, v1}, Lׅ/k80;-><init>(I)V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/l80;->K:Lׅ/k80;

    .line 49
    .line 50
    new-instance v0, Lׅ/k80;

    .line 51
    .line 52
    const/4 v1, 0x5

    .line 53
    invoke-direct {v0, v1}, Lׅ/k80;-><init>(I)V

    .line 54
    .line 55
    .line 56
    sput-object v0, Lׅ/l80;->Н:Lׅ/k80;

    .line 57
    .line 58
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/l80;->A:Ljava/lang/StringBuilder;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayDeque;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/l80;->х:Ljava/util/ArrayDeque;

    .line 17
    .line 18
    iput-object p1, p0, Lׅ/l80;->В:Ljava/lang/String;

    .line 19
    .line 20
    const-string p1, "/"

    .line 21
    .line 22
    iput-object p1, p0, Lׅ/l80;->B:Ljava/lang/String;

    .line 23
    .line 24
    new-instance v0, Lׅ/z4;

    .line 25
    .line 26
    invoke-direct {v0, p1}, Lׅ/z4;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lׅ/l80;->А:Lׅ/z4;

    .line 30
    .line 31
    return-void
.end method

.method public static B(Lׅ/l80;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/regex/PatternSyntaxException;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/l80;->В:Ljava/lang/String;

    .line 4
    .line 5
    iget p0, p0, Lׅ/l80;->Х:I

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, p0}, Ljava/util/regex/PatternSyntaxException;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    throw v0
.end method

.method public static В(Lׅ/l80;C)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/l80;->A:Ljava/lang/StringBuilder;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/l80;->А:Lׅ/z4;

    .line 4
    .line 5
    iget-object v1, v1, Lׅ/z4;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, [C

    .line 8
    .line 9
    invoke-static {v1, p1}, Ljava/util/Arrays;->binarySearch([CC)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/16 v2, 0x5c

    .line 14
    .line 15
    sget-object v3, Lׅ/l80;->X:Lׅ/z4;

    .line 16
    .line 17
    if-ltz v1, :cond_3

    .line 18
    .line 19
    iget-object p1, p0, Lׅ/l80;->B:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v4, 0x1

    .line 26
    const/4 v5, 0x0

    .line 27
    if-ne v1, v4, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    iget-object p1, v3, Lׅ/z4;->A:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, [C

    .line 36
    .line 37
    invoke-static {p1, p0}, Ljava/util/Arrays;->binarySearch([CC)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-ltz p1, :cond_0

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    :cond_0
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    const/16 v1, 0x5b

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-ge v5, v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    invoke-virtual {p0, v1}, Lׅ/l80;->А(C)V

    .line 66
    .line 67
    .line 68
    add-int/lit8 v5, v5, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    const-string p0, "]"

    .line 72
    .line 73
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    iget-object p0, v3, Lׅ/z4;->A:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p0, [C

    .line 80
    .line 81
    invoke-static {p0, p1}, Ljava/util/Arrays;->binarySearch([CC)I

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    if-ltz p0, :cond_4

    .line 86
    .line 87
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    :cond_4
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public static Х(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Lׅ/l80;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lׅ/l80;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lׅ/l80;->x:Lׅ/k80;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lׅ/l80;->х(Lׅ/k80;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    :goto_0
    iput p0, v0, Lׅ/l80;->Х:I

    .line 13
    .line 14
    iget p0, v0, Lׅ/l80;->Х:I

    .line 15
    .line 16
    iget-object v1, v0, Lׅ/l80;->В:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    iget-object v3, v0, Lׅ/l80;->х:Ljava/util/ArrayDeque;

    .line 23
    .line 24
    if-ge p0, v2, :cond_0

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lׅ/k80;

    .line 31
    .line 32
    iget v2, v0, Lׅ/l80;->Х:I

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {p0, v0, v1}, Lׅ/k80;->B(Lׅ/l80;C)V

    .line 39
    .line 40
    .line 41
    iget p0, v0, Lׅ/l80;->Х:I

    .line 42
    .line 43
    add-int/lit8 p0, p0, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Lׅ/k80;

    .line 51
    .line 52
    iget p0, p0, Lׅ/k80;->В:I

    .line 53
    .line 54
    packed-switch p0, :pswitch_data_0

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :pswitch_0
    const-string p0, "Unclosed {"

    .line 59
    .line 60
    invoke-static {v0, p0}, Lׅ/l80;->B(Lׅ/l80;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const/4 p0, 0x0

    .line 64
    throw p0

    .line 65
    :pswitch_1
    const-string p0, "Unclosed ["

    .line 66
    .line 67
    invoke-static {v0, p0}, Lׅ/l80;->B(Lׅ/l80;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const/4 p0, 0x0

    .line 71
    throw p0

    .line 72
    :pswitch_2
    const-string p0, "Unclosed ["

    .line 73
    .line 74
    invoke-static {v0, p0}, Lׅ/l80;->B(Lׅ/l80;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const/4 p0, 0x0

    .line 78
    throw p0

    .line 79
    :pswitch_3
    invoke-virtual {v0}, Lׅ/l80;->A()V

    .line 80
    .line 81
    .line 82
    iget-object p0, v0, Lׅ/l80;->A:Ljava/lang/StringBuilder;

    .line 83
    .line 84
    const/16 v1, 0x2a

    .line 85
    .line 86
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    :goto_1
    iget-object p0, v0, Lׅ/l80;->A:Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :pswitch_4
    const-string p0, "Hanging escape (\\) at end of pattern"

    .line 97
    .line 98
    invoke-static {v0, p0}, Lׅ/l80;->B(Lׅ/l80;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const/4 p0, 0x0

    .line 102
    throw p0

    .line 103
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final A()V
    .locals 4

    .line 1
    const-string v0, "[^"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/l80;->A:Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    :goto_0
    iget-object v2, p0, Lׅ/l80;->B:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-ge v0, v3, :cond_0

    .line 16
    .line 17
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {p0, v2}, Lׅ/l80;->А(C)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/16 v0, 0x5d

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final А(C)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/l80;->A:Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x5c

    .line 4
    .line 5
    if-ne p1, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final х(Lׅ/k80;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/l80;->х:Ljava/util/ArrayDeque;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
