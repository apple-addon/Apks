.class public final synthetic Lw0/y0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lx0/T;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Lx0/M;

.field public final synthetic e:Ljava/util/Locale;

.field public final synthetic f:Lw0/E0;

.field public final synthetic g:I

.field public final synthetic h:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lx0/T;Lz0/t0;Loi/l;Lx0/M;Ljava/util/Locale;Lw0/E0;ILz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/y0;->a:Lx0/T;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/y0;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/y0;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/y0;->d:Lx0/M;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/y0;->e:Ljava/util/Locale;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/y0;->f:Lw0/E0;

    .line 15
    .line 16
    iput p7, p0, Lw0/y0;->g:I

    .line 17
    .line 18
    iput-object p8, p0, Lw0/y0;->h:Lz0/t0;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LE1/L;

    .line 2
    .line 3
    iget-object v0, p1, LE1/L;->a:Lz1/c;

    .line 4
    .line 5
    iget-object v0, v0, Lz1/c;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lw0/y0;->a:Lx0/T;

    .line 12
    .line 13
    iget-object v1, v1, Lx0/T;->c:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-gt v0, v2, :cond_5

    .line 20
    .line 21
    iget-object v0, p1, LE1/L;->a:Lz1/c;

    .line 22
    .line 23
    iget-object v2, v0, Lz1/c;->b:Ljava/lang/String;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_0
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-ge v3, v4, :cond_1

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/String;->charAt(I)C

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    invoke-static {v4}, Ljava/lang/Character;->isDigit(C)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-nez v4, :cond_0

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object v2, p0, Lw0/y0;->h:Lz0/t0;

    .line 47
    .line 48
    invoke-interface {v2, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, v0, Lz1/c;->b:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {p1}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iget-object v2, p0, Lw0/y0;->b:Lz0/t0;

    .line 66
    .line 67
    iget-object v3, p0, Lw0/y0;->c:Loi/l;

    .line 68
    .line 69
    const/4 v4, 0x0

    .line 70
    if-nez v0, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    if-ge v0, v5, :cond_3

    .line 82
    .line 83
    :goto_1
    const-string p0, ""

    .line 84
    .line 85
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v3, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_3
    iget-object v0, p0, Lw0/y0;->d:Lx0/M;

    .line 93
    .line 94
    iget-object v5, p0, Lw0/y0;->e:Ljava/util/Locale;

    .line 95
    .line 96
    invoke-virtual {v0, p1, v1, v5}, Lx0/M;->i(Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;)Lx0/L;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    iget-object v0, p0, Lw0/y0;->f:Lw0/E0;

    .line 101
    .line 102
    iget p0, p0, Lw0/y0;->g:I

    .line 103
    .line 104
    invoke-virtual {v0, p1, p0, v5}, Lw0/E0;->a(Lx0/L;ILjava/util/Locale;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    check-cast p0, Ljava/lang/CharSequence;

    .line 116
    .line 117
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 118
    .line 119
    .line 120
    move-result p0

    .line 121
    if-nez p0, :cond_4

    .line 122
    .line 123
    if-eqz p1, :cond_4

    .line 124
    .line 125
    iget-wide p0, p1, Lx0/L;->d:J

    .line 126
    .line 127
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    :cond_4
    invoke-interface {v3, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0
.end method
