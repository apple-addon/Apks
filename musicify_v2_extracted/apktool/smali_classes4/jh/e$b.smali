.class public final Ljh/e$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljh/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:Lih/b;

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:Ljh/e$b;

.field public final f:I


# direct methods
.method public constructor <init>(Ljh/e;Lih/b;IIILjh/e$b;Lih/c;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ljh/e$b;->a:Lih/b;

    .line 5
    .line 6
    iput p3, p0, Ljh/e$b;->b:I

    .line 7
    .line 8
    sget-object v0, Lih/b;->BYTE:Lih/b;

    .line 9
    .line 10
    if-eq p2, v0, :cond_1

    .line 11
    .line 12
    if-nez p6, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget v1, p6, Ljh/e$b;->c:I

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    :goto_0
    move v1, p4

    .line 19
    :goto_1
    iput v1, p0, Ljh/e$b;->c:I

    .line 20
    .line 21
    iput p5, p0, Ljh/e$b;->d:I

    .line 22
    .line 23
    iput-object p6, p0, Ljh/e$b;->e:Ljh/e$b;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    if-eqz p6, :cond_2

    .line 27
    .line 28
    iget v3, p6, Ljh/e$b;->f:I

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_2
    move v3, v2

    .line 32
    :goto_2
    const/4 v4, 0x1

    .line 33
    if-ne p2, v0, :cond_3

    .line 34
    .line 35
    if-nez p6, :cond_3

    .line 36
    .line 37
    if-nez v1, :cond_4

    .line 38
    .line 39
    :cond_3
    if-eqz p6, :cond_5

    .line 40
    .line 41
    iget v0, p6, Ljh/e$b;->c:I

    .line 42
    .line 43
    if-eq v1, v0, :cond_5

    .line 44
    .line 45
    :cond_4
    move v2, v4

    .line 46
    :cond_5
    const/4 v0, 0x4

    .line 47
    if-eqz p6, :cond_6

    .line 48
    .line 49
    iget-object p6, p6, Ljh/e$b;->a:Lih/b;

    .line 50
    .line 51
    if-ne p2, p6, :cond_6

    .line 52
    .line 53
    if-eqz v2, :cond_7

    .line 54
    .line 55
    :cond_6
    invoke-virtual {p2, p7}, Lih/b;->e(Lih/c;)I

    .line 56
    .line 57
    .line 58
    move-result p6

    .line 59
    add-int/2addr p6, v0

    .line 60
    add-int/2addr v3, p6

    .line 61
    :cond_7
    sget-object p6, Ljh/e$a;->b:[I

    .line 62
    .line 63
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    aget p2, p6, p2

    .line 68
    .line 69
    if-eq p2, v4, :cond_e

    .line 70
    .line 71
    const/4 p6, 0x2

    .line 72
    if-eq p2, p6, :cond_c

    .line 73
    .line 74
    const/4 p7, 0x3

    .line 75
    if-eq p2, p7, :cond_9

    .line 76
    .line 77
    if-eq p2, v0, :cond_8

    .line 78
    .line 79
    goto :goto_5

    .line 80
    :cond_8
    iget-object p2, p1, Ljh/e;->c:Lfh/d;

    .line 81
    .line 82
    add-int/2addr p5, p3

    .line 83
    iget-object p1, p1, Ljh/e;->a:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {p1, p3, p5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iget-object p2, p2, Lfh/d;->a:[Ljava/nio/charset/CharsetEncoder;

    .line 90
    .line 91
    aget-object p2, p2, p4

    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/nio/charset/CharsetEncoder;->charset()Ljava/nio/charset/Charset;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    array-length p1, p1

    .line 102
    mul-int/lit8 p1, p1, 0x8

    .line 103
    .line 104
    add-int/2addr v3, p1

    .line 105
    if-eqz v2, :cond_f

    .line 106
    .line 107
    add-int/lit8 v3, v3, 0xc

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_9
    if-ne p5, v4, :cond_a

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_a
    if-ne p5, p6, :cond_b

    .line 114
    .line 115
    const/4 v0, 0x7

    .line 116
    goto :goto_3

    .line 117
    :cond_b
    const/16 v0, 0xa

    .line 118
    .line 119
    :goto_3
    add-int/2addr v3, v0

    .line 120
    goto :goto_5

    .line 121
    :cond_c
    if-ne p5, v4, :cond_d

    .line 122
    .line 123
    const/4 p1, 0x6

    .line 124
    goto :goto_4

    .line 125
    :cond_d
    const/16 p1, 0xb

    .line 126
    .line 127
    :goto_4
    add-int/2addr v3, p1

    .line 128
    goto :goto_5

    .line 129
    :cond_e
    add-int/lit8 v3, v3, 0xd

    .line 130
    .line 131
    :cond_f
    :goto_5
    iput v3, p0, Ljh/e$b;->f:I

    .line 132
    .line 133
    return-void
.end method
