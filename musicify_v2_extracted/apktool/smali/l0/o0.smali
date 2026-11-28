.class public final synthetic Ll0/o0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/String;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ll0/o0;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p3, p0, Ll0/o0;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput p1, p0, Ll0/o0;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lk0/a;

    .line 2
    .line 3
    iget-object v0, p1, Lk0/a;->e:Lz1/W;

    .line 4
    .line 5
    iget-object v1, p0, Ll0/o0;->a:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Ll0/o0;->b:Ljava/util/ArrayList;

    .line 8
    .line 9
    const-wide v3, 0xffffffffL

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    const/16 v5, 0x20

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-wide v6, v0, Lz1/W;->a:J

    .line 19
    .line 20
    shr-long v8, v6, v5

    .line 21
    .line 22
    long-to-int v0, v8

    .line 23
    and-long/2addr v3, v6

    .line 24
    long-to-int v3, v3

    .line 25
    invoke-static {p1, v0, v3, v1}, Ll0/r0;->b(Lk0/a;IILjava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-lez v3, :cond_1

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    add-int/2addr v3, v0

    .line 39
    invoke-virtual {p1, v2, v0, v3}, Lk0/a;->d(Ljava/util/ArrayList;II)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-wide v6, p1, Lk0/a;->d:J

    .line 44
    .line 45
    sget v0, Lz1/W;->c:I

    .line 46
    .line 47
    shr-long v8, v6, v5

    .line 48
    .line 49
    long-to-int v0, v8

    .line 50
    and-long/2addr v3, v6

    .line 51
    long-to-int v3, v3

    .line 52
    invoke-static {p1, v0, v3, v1}, Ll0/r0;->b(Lk0/a;IILjava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-lez v3, :cond_1

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    add-int/2addr v3, v0

    .line 66
    invoke-virtual {p1, v2, v0, v3}, Lk0/a;->d(Ljava/util/ArrayList;II)V

    .line 67
    .line 68
    .line 69
    :cond_1
    :goto_0
    iget-wide v2, p1, Lk0/a;->d:J

    .line 70
    .line 71
    sget v0, Lz1/W;->c:I

    .line 72
    .line 73
    shr-long/2addr v2, v5

    .line 74
    long-to-int v0, v2

    .line 75
    iget p0, p0, Ll0/o0;->c:I

    .line 76
    .line 77
    if-lez p0, :cond_2

    .line 78
    .line 79
    add-int/2addr v0, p0

    .line 80
    add-int/lit8 v0, v0, -0x1

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    add-int/2addr v0, p0

    .line 84
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    sub-int/2addr v0, p0

    .line 89
    :goto_1
    iget-object p0, p1, Lk0/a;->b:Ll0/E0;

    .line 90
    .line 91
    invoke-virtual {p0}, Ll0/E0;->length()I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    const/4 v1, 0x0

    .line 96
    invoke-static {v0, v1, p0}, Lui/j;->h(III)I

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    invoke-static {p0, p0}, LNj/u0;->d(II)J

    .line 101
    .line 102
    .line 103
    move-result-wide v0

    .line 104
    invoke-virtual {p1, v0, v1}, Lk0/a;->f(J)V

    .line 105
    .line 106
    .line 107
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    return-object p0
.end method
