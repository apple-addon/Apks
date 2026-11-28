.class public final synthetic Ll0/p0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ll0/i$c;


# direct methods
.method public synthetic constructor <init>(IILl0/i$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Ll0/p0;->a:I

    .line 5
    .line 6
    iput p2, p0, Ll0/p0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Ll0/p0;->c:Ll0/i$c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lk0/a;

    .line 2
    .line 3
    iget v0, p0, Ll0/p0;->a:I

    .line 4
    .line 5
    iget v1, p0, Ll0/p0;->b:I

    .line 6
    .line 7
    if-ltz v0, :cond_0

    .line 8
    .line 9
    if-ltz v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v3, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were "

    .line 15
    .line 16
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v3, " and "

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v3, " respectively."

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-static {v2}, LR/d;->a(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    iget-wide v2, p1, Lk0/a;->d:J

    .line 43
    .line 44
    iget-object p0, p0, Ll0/p0;->c:Ll0/i$c;

    .line 45
    .line 46
    invoke-virtual {p0, v2, v3}, Ll0/i$c;->c(J)J

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    sget v4, Lz1/W;->c:I

    .line 51
    .line 52
    const-wide v4, 0xffffffffL

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    and-long/2addr v4, v2

    .line 58
    long-to-int v4, v4

    .line 59
    add-int v5, v4, v1

    .line 60
    .line 61
    xor-int v6, v4, v5

    .line 62
    .line 63
    xor-int/2addr v1, v5

    .line 64
    and-int/2addr v1, v6

    .line 65
    iget-object v6, p1, Lk0/a;->b:Ll0/E0;

    .line 66
    .line 67
    if-gez v1, :cond_1

    .line 68
    .line 69
    invoke-virtual {v6}, Ll0/E0;->length()I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    :cond_1
    invoke-virtual {v6}, Ll0/E0;->length()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-static {v5, v1}, Ljava/lang/Math;->min(II)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    invoke-static {v4, v1}, LNj/u0;->d(II)J

    .line 82
    .line 83
    .line 84
    move-result-wide v4

    .line 85
    invoke-virtual {p0, v4, v5}, Ll0/i$c;->b(J)J

    .line 86
    .line 87
    .line 88
    move-result-wide v4

    .line 89
    invoke-static {v4, v5}, Lz1/W;->g(J)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    invoke-static {v4, v5}, Lz1/W;->f(J)I

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    invoke-static {p1, v1, v4}, Ll0/r0;->a(Lk0/a;II)V

    .line 98
    .line 99
    .line 100
    const/16 v1, 0x20

    .line 101
    .line 102
    shr-long v1, v2, v1

    .line 103
    .line 104
    long-to-int v1, v1

    .line 105
    sub-int v2, v1, v0

    .line 106
    .line 107
    xor-int/2addr v0, v1

    .line 108
    xor-int v3, v1, v2

    .line 109
    .line 110
    and-int/2addr v0, v3

    .line 111
    const/4 v3, 0x0

    .line 112
    if-gez v0, :cond_2

    .line 113
    .line 114
    move v2, v3

    .line 115
    :cond_2
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    invoke-static {v0, v1}, LNj/u0;->d(II)J

    .line 120
    .line 121
    .line 122
    move-result-wide v0

    .line 123
    invoke-virtual {p0, v0, v1}, Ll0/i$c;->b(J)J

    .line 124
    .line 125
    .line 126
    move-result-wide v0

    .line 127
    invoke-static {v0, v1}, Lz1/W;->g(J)I

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    invoke-static {v0, v1}, Lz1/W;->f(J)I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    invoke-static {p1, p0, v0}, Ll0/r0;->a(Lk0/a;II)V

    .line 136
    .line 137
    .line 138
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0
.end method
