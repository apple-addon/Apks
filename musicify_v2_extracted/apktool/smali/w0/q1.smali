.class public final Lw0/q1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LE1/Z;


# instance fields
.field public final a:Lx0/T;

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:Lw0/q1$a;


# direct methods
.method public constructor <init>(Lx0/T;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/q1;->a:Lx0/T;

    .line 5
    .line 6
    iget-object v0, p1, Lx0/T;->a:Ljava/lang/String;

    .line 7
    .line 8
    iget-char v1, p1, Lx0/T;->b:C

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x6

    .line 12
    invoke-static {v0, v1, v2, v3}, LGj/A;->N(Ljava/lang/CharSequence;CII)I

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    iput v4, p0, Lw0/q1;->b:I

    .line 17
    .line 18
    invoke-static {v0, v1, v2, v3}, LGj/A;->R(Ljava/lang/CharSequence;CII)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lw0/q1;->c:I

    .line 23
    .line 24
    iget-object p1, p1, Lx0/T;->c:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iput p1, p0, Lw0/q1;->d:I

    .line 31
    .line 32
    new-instance p1, Lw0/q1$a;

    .line 33
    .line 34
    invoke-direct {p1, p0}, Lw0/q1$a;-><init>(Lw0/q1;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lw0/q1;->e:Lw0/q1$a;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a(Lz1/c;)LE1/Y;
    .locals 6

    .line 1
    iget-object v0, p1, Lz1/c;->b:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    iget-object p1, p1, Lz1/c;->b:Ljava/lang/String;

    .line 9
    .line 10
    iget v2, p0, Lw0/q1;->d:I

    .line 11
    .line 12
    if-le v0, v2, :cond_0

    .line 13
    .line 14
    invoke-static {v1, v2}, Lui/j;->n(II)Lui/f;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v2, "<this>"

    .line 19
    .line 20
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v2, "range"

    .line 24
    .line 25
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget v2, v0, Lui/d;->b:I

    .line 29
    .line 30
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    iget v0, v0, Lui/d;->a:I

    .line 33
    .line 34
    invoke-virtual {p1, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v0, "substring(...)"

    .line 39
    .line 40
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    const-string v0, ""

    .line 44
    .line 45
    move v2, v1

    .line 46
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-ge v1, v3, :cond_3

    .line 51
    .line 52
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    add-int/lit8 v4, v2, 0x1

    .line 57
    .line 58
    new-instance v5, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget v3, p0, Lw0/q1;->b:I

    .line 74
    .line 75
    if-eq v4, v3, :cond_1

    .line 76
    .line 77
    add-int/lit8 v2, v2, 0x2

    .line 78
    .line 79
    iget v3, p0, Lw0/q1;->c:I

    .line 80
    .line 81
    if-ne v2, v3, :cond_2

    .line 82
    .line 83
    :cond_1
    invoke-static {v0}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iget-object v2, p0, Lw0/q1;->a:Lx0/T;

    .line 88
    .line 89
    iget-char v2, v2, Lx0/T;->b:C

    .line 90
    .line 91
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 99
    .line 100
    move v2, v4

    .line 101
    goto :goto_0

    .line 102
    :cond_3
    new-instance p1, LE1/Y;

    .line 103
    .line 104
    new-instance v1, Lz1/c;

    .line 105
    .line 106
    invoke-direct {v1, v0}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object p0, p0, Lw0/q1;->e:Lw0/q1$a;

    .line 110
    .line 111
    invoke-direct {p1, v1, p0}, LE1/Y;-><init>(Lz1/c;LE1/B;)V

    .line 112
    .line 113
    .line 114
    return-object p1
.end method
