.class public final LH/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LH/q;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH/r$a;,
        LH/r$b;,
        LH/r$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LH/q<",
        "TS;>;"
    }
.end annotation


# instance fields
.field public final a:LI/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "TS;>;"
        }
    .end annotation
.end field

.field public b:LO0/c;

.field public c:LO1/n;

.field public final d:Lz0/C0;

.field public final e:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "TS;",
            "Lz0/D1<",
            "LO1/l;",
            ">;>;"
        }
    .end annotation
.end field

.field public f:LI/C0$a$a;


# direct methods
.method public constructor <init>(LI/C0;LO0/c;LO1/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/C0<",
            "TS;>;",
            "LO0/c;",
            "LO1/n;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH/r;->a:LI/C0;

    .line 5
    .line 6
    iput-object p2, p0, LH/r;->b:LO0/c;

    .line 7
    .line 8
    iput-object p3, p0, LH/r;->c:LO1/n;

    .line 9
    .line 10
    new-instance p1, LO1/l;

    .line 11
    .line 12
    const-wide/16 p2, 0x0

    .line 13
    .line 14
    invoke-direct {p1, p2, p3}, LO1/l;-><init>(J)V

    .line 15
    .line 16
    .line 17
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, LH/r;->d:Lz0/C0;

    .line 22
    .line 23
    invoke-static {}, LF/W;->b()LF/K;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, LH/r;->e:LF/K;

    .line 28
    .line 29
    return-void
.end method

.method public static final g(LH/r;JJ)J
    .locals 6

    .line 1
    iget-object v0, p0, LH/r;->b:LO0/c;

    .line 2
    .line 3
    sget-object v5, LO1/n;->Ltr:LO1/n;

    .line 4
    .line 5
    move-wide v1, p1

    .line 6
    move-wide v3, p3

    .line 7
    invoke-interface/range {v0 .. v5}, LO0/c;->a(JJLO1/n;)J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method public static final h(LH/r;)J
    .locals 2

    .line 1
    iget-object v0, p0, LH/r;->f:LI/C0$a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LI/C0$a$a;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO1/l;

    .line 10
    .line 11
    iget-wide v0, p0, LO1/l;->a:J

    .line 12
    .line 13
    return-wide v0

    .line 14
    :cond_0
    iget-object p0, p0, LH/r;->d:Lz0/C0;

    .line 15
    .line 16
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, LO1/l;

    .line 21
    .line 22
    iget-wide v0, p0, LO1/l;->a:J

    .line 23
    .line 24
    return-wide v0
.end method


# virtual methods
.method public final a(ILI/l0;Loi/l;)LH/P0;
    .locals 7

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    const/4 v0, 0x4

    .line 5
    if-ne p1, v0, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, LH/r;->c:LO1/n;

    .line 8
    .line 9
    sget-object v2, LO1/n;->Ltr:LO1/n;

    .line 10
    .line 11
    if-eq v1, v2, :cond_2

    .line 12
    .line 13
    :cond_1
    const/4 v1, 0x5

    .line 14
    if-ne p1, v1, :cond_3

    .line 15
    .line 16
    iget-object v2, p0, LH/r;->c:LO1/n;

    .line 17
    .line 18
    sget-object v3, LO1/n;->Rtl:LO1/n;

    .line 19
    .line 20
    if-ne v2, v3, :cond_3

    .line 21
    .line 22
    :cond_2
    :goto_0
    new-instance p1, LH/w;

    .line 23
    .line 24
    invoke-direct {p1, p0, p3}, LH/w;-><init>(LH/r;Loi/l;)V

    .line 25
    .line 26
    .line 27
    sget-object p0, LH/p0;->a:LI/T0;

    .line 28
    .line 29
    new-instance p0, LH/I0;

    .line 30
    .line 31
    invoke-direct {p0, p1}, LH/I0;-><init>(Loi/l;)V

    .line 32
    .line 33
    .line 34
    new-instance p1, LH/P0;

    .line 35
    .line 36
    new-instance v0, LH/f1;

    .line 37
    .line 38
    new-instance v2, LH/c1;

    .line 39
    .line 40
    invoke-direct {v2, p0, p2}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 41
    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v5, 0x0

    .line 45
    const/4 v1, 0x0

    .line 46
    const/4 v3, 0x0

    .line 47
    const/16 v6, 0x7d

    .line 48
    .line 49
    invoke-direct/range {v0 .. v6}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 50
    .line 51
    .line 52
    invoke-direct {p1, v0}, LH/P0;-><init>(LH/f1;)V

    .line 53
    .line 54
    .line 55
    return-object p1

    .line 56
    :cond_3
    const/4 v2, 0x1

    .line 57
    if-ne p1, v2, :cond_4

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_4
    if-ne p1, v0, :cond_5

    .line 61
    .line 62
    iget-object v0, p0, LH/r;->c:LO1/n;

    .line 63
    .line 64
    sget-object v2, LO1/n;->Rtl:LO1/n;

    .line 65
    .line 66
    if-eq v0, v2, :cond_6

    .line 67
    .line 68
    :cond_5
    if-ne p1, v1, :cond_7

    .line 69
    .line 70
    iget-object v0, p0, LH/r;->c:LO1/n;

    .line 71
    .line 72
    sget-object v1, LO1/n;->Ltr:LO1/n;

    .line 73
    .line 74
    if-ne v0, v1, :cond_7

    .line 75
    .line 76
    :cond_6
    :goto_1
    new-instance p1, LH/x;

    .line 77
    .line 78
    const/4 v0, 0x0

    .line 79
    invoke-direct {p1, p0, v0, p3}, LH/x;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    sget-object p0, LH/p0;->a:LI/T0;

    .line 83
    .line 84
    new-instance p0, LH/I0;

    .line 85
    .line 86
    invoke-direct {p0, p1}, LH/I0;-><init>(Loi/l;)V

    .line 87
    .line 88
    .line 89
    new-instance p1, LH/P0;

    .line 90
    .line 91
    new-instance v0, LH/f1;

    .line 92
    .line 93
    new-instance v2, LH/c1;

    .line 94
    .line 95
    invoke-direct {v2, p0, p2}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 96
    .line 97
    .line 98
    const/4 v4, 0x0

    .line 99
    const/4 v5, 0x0

    .line 100
    const/4 v1, 0x0

    .line 101
    const/4 v3, 0x0

    .line 102
    const/16 v6, 0x7d

    .line 103
    .line 104
    invoke-direct/range {v0 .. v6}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 105
    .line 106
    .line 107
    invoke-direct {p1, v0}, LH/P0;-><init>(LH/f1;)V

    .line 108
    .line 109
    .line 110
    return-object p1

    .line 111
    :cond_7
    const/4 v0, 0x2

    .line 112
    if-ne p1, v0, :cond_8

    .line 113
    .line 114
    new-instance p1, LH/y;

    .line 115
    .line 116
    invoke-direct {p1, p0, p3}, LH/y;-><init>(LH/r;Loi/l;)V

    .line 117
    .line 118
    .line 119
    sget-object p0, LH/p0;->a:LI/T0;

    .line 120
    .line 121
    new-instance p0, LH/K0;

    .line 122
    .line 123
    invoke-direct {p0, p1}, LH/K0;-><init>(Loi/l;)V

    .line 124
    .line 125
    .line 126
    new-instance p1, LH/P0;

    .line 127
    .line 128
    new-instance v0, LH/f1;

    .line 129
    .line 130
    new-instance v2, LH/c1;

    .line 131
    .line 132
    invoke-direct {v2, p0, p2}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 133
    .line 134
    .line 135
    const/4 v4, 0x0

    .line 136
    const/4 v5, 0x0

    .line 137
    const/4 v1, 0x0

    .line 138
    const/4 v3, 0x0

    .line 139
    const/16 v6, 0x7d

    .line 140
    .line 141
    invoke-direct/range {v0 .. v6}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 142
    .line 143
    .line 144
    invoke-direct {p1, v0}, LH/P0;-><init>(LH/f1;)V

    .line 145
    .line 146
    .line 147
    return-object p1

    .line 148
    :cond_8
    const/4 v0, 0x3

    .line 149
    if-ne p1, v0, :cond_9

    .line 150
    .line 151
    new-instance p1, LH/z;

    .line 152
    .line 153
    invoke-direct {p1, p0, p3}, LH/z;-><init>(LH/r;Loi/l;)V

    .line 154
    .line 155
    .line 156
    sget-object p0, LH/p0;->a:LI/T0;

    .line 157
    .line 158
    new-instance p0, LH/K0;

    .line 159
    .line 160
    invoke-direct {p0, p1}, LH/K0;-><init>(Loi/l;)V

    .line 161
    .line 162
    .line 163
    new-instance p1, LH/P0;

    .line 164
    .line 165
    new-instance v0, LH/f1;

    .line 166
    .line 167
    new-instance v2, LH/c1;

    .line 168
    .line 169
    invoke-direct {v2, p0, p2}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 170
    .line 171
    .line 172
    const/4 v4, 0x0

    .line 173
    const/4 v5, 0x0

    .line 174
    const/4 v1, 0x0

    .line 175
    const/4 v3, 0x0

    .line 176
    const/16 v6, 0x7d

    .line 177
    .line 178
    invoke-direct/range {v0 .. v6}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 179
    .line 180
    .line 181
    invoke-direct {p1, v0}, LH/P0;-><init>(LH/f1;)V

    .line 182
    .line 183
    .line 184
    return-object p1

    .line 185
    :cond_9
    sget-object p0, LH/O0;->a:LH/P0;

    .line 186
    .line 187
    return-object p0
.end method

.method public final b()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TS;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LH/r;->a:LI/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, LI/C0;->e()LI/C0$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LI/C0$b;->b()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final c(ILI/l0;Loi/l;)LH/N0;
    .locals 7

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    const/4 v0, 0x4

    .line 5
    if-ne p1, v0, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, LH/r;->c:LO1/n;

    .line 8
    .line 9
    sget-object v2, LO1/n;->Ltr:LO1/n;

    .line 10
    .line 11
    if-eq v1, v2, :cond_2

    .line 12
    .line 13
    :cond_1
    const/4 v1, 0x5

    .line 14
    if-ne p1, v1, :cond_3

    .line 15
    .line 16
    iget-object v2, p0, LH/r;->c:LO1/n;

    .line 17
    .line 18
    sget-object v3, LO1/n;->Rtl:LO1/n;

    .line 19
    .line 20
    if-ne v2, v3, :cond_3

    .line 21
    .line 22
    :cond_2
    :goto_0
    new-instance p1, LH/s;

    .line 23
    .line 24
    invoke-direct {p1, p0, p3}, LH/s;-><init>(LH/r;Loi/l;)V

    .line 25
    .line 26
    .line 27
    sget-object p0, LH/p0;->a:LI/T0;

    .line 28
    .line 29
    new-instance p0, LH/F0;

    .line 30
    .line 31
    invoke-direct {p0, p1}, LH/F0;-><init>(Loi/l;)V

    .line 32
    .line 33
    .line 34
    new-instance p1, LH/N0;

    .line 35
    .line 36
    new-instance v0, LH/f1;

    .line 37
    .line 38
    new-instance v2, LH/c1;

    .line 39
    .line 40
    invoke-direct {v2, p0, p2}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 41
    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v5, 0x0

    .line 45
    const/4 v1, 0x0

    .line 46
    const/4 v3, 0x0

    .line 47
    const/16 v6, 0x7d

    .line 48
    .line 49
    invoke-direct/range {v0 .. v6}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 50
    .line 51
    .line 52
    invoke-direct {p1, v0}, LH/N0;-><init>(LH/f1;)V

    .line 53
    .line 54
    .line 55
    return-object p1

    .line 56
    :cond_3
    const/4 v2, 0x1

    .line 57
    if-ne p1, v2, :cond_4

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_4
    if-ne p1, v0, :cond_5

    .line 61
    .line 62
    iget-object v0, p0, LH/r;->c:LO1/n;

    .line 63
    .line 64
    sget-object v2, LO1/n;->Rtl:LO1/n;

    .line 65
    .line 66
    if-eq v0, v2, :cond_6

    .line 67
    .line 68
    :cond_5
    if-ne p1, v1, :cond_7

    .line 69
    .line 70
    iget-object v0, p0, LH/r;->c:LO1/n;

    .line 71
    .line 72
    sget-object v1, LO1/n;->Ltr:LO1/n;

    .line 73
    .line 74
    if-ne v0, v1, :cond_7

    .line 75
    .line 76
    :cond_6
    :goto_1
    new-instance p1, LH/t;

    .line 77
    .line 78
    invoke-direct {p1, p0, p3}, LH/t;-><init>(LH/r;Loi/l;)V

    .line 79
    .line 80
    .line 81
    sget-object p0, LH/p0;->a:LI/T0;

    .line 82
    .line 83
    new-instance p0, LH/F0;

    .line 84
    .line 85
    invoke-direct {p0, p1}, LH/F0;-><init>(Loi/l;)V

    .line 86
    .line 87
    .line 88
    new-instance p1, LH/N0;

    .line 89
    .line 90
    new-instance v0, LH/f1;

    .line 91
    .line 92
    new-instance v2, LH/c1;

    .line 93
    .line 94
    invoke-direct {v2, p0, p2}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 95
    .line 96
    .line 97
    const/4 v4, 0x0

    .line 98
    const/4 v5, 0x0

    .line 99
    const/4 v1, 0x0

    .line 100
    const/4 v3, 0x0

    .line 101
    const/16 v6, 0x7d

    .line 102
    .line 103
    invoke-direct/range {v0 .. v6}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 104
    .line 105
    .line 106
    invoke-direct {p1, v0}, LH/N0;-><init>(LH/f1;)V

    .line 107
    .line 108
    .line 109
    return-object p1

    .line 110
    :cond_7
    const/4 v0, 0x2

    .line 111
    if-ne p1, v0, :cond_8

    .line 112
    .line 113
    new-instance p1, LH/u;

    .line 114
    .line 115
    invoke-direct {p1, p0, p3}, LH/u;-><init>(LH/r;Loi/l;)V

    .line 116
    .line 117
    .line 118
    sget-object p0, LH/p0;->a:LI/T0;

    .line 119
    .line 120
    new-instance p0, LH/H0;

    .line 121
    .line 122
    invoke-direct {p0, p1}, LH/H0;-><init>(Loi/l;)V

    .line 123
    .line 124
    .line 125
    new-instance p1, LH/N0;

    .line 126
    .line 127
    new-instance v0, LH/f1;

    .line 128
    .line 129
    new-instance v2, LH/c1;

    .line 130
    .line 131
    invoke-direct {v2, p0, p2}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 132
    .line 133
    .line 134
    const/4 v4, 0x0

    .line 135
    const/4 v5, 0x0

    .line 136
    const/4 v1, 0x0

    .line 137
    const/4 v3, 0x0

    .line 138
    const/16 v6, 0x7d

    .line 139
    .line 140
    invoke-direct/range {v0 .. v6}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 141
    .line 142
    .line 143
    invoke-direct {p1, v0}, LH/N0;-><init>(LH/f1;)V

    .line 144
    .line 145
    .line 146
    return-object p1

    .line 147
    :cond_8
    const/4 v0, 0x3

    .line 148
    if-ne p1, v0, :cond_9

    .line 149
    .line 150
    new-instance p1, LH/v;

    .line 151
    .line 152
    invoke-direct {p1, p0, p3}, LH/v;-><init>(LH/r;Loi/l;)V

    .line 153
    .line 154
    .line 155
    sget-object p0, LH/p0;->a:LI/T0;

    .line 156
    .line 157
    new-instance p0, LH/H0;

    .line 158
    .line 159
    invoke-direct {p0, p1}, LH/H0;-><init>(Loi/l;)V

    .line 160
    .line 161
    .line 162
    new-instance p1, LH/N0;

    .line 163
    .line 164
    new-instance v0, LH/f1;

    .line 165
    .line 166
    new-instance v2, LH/c1;

    .line 167
    .line 168
    invoke-direct {v2, p0, p2}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 169
    .line 170
    .line 171
    const/4 v4, 0x0

    .line 172
    const/4 v5, 0x0

    .line 173
    const/4 v1, 0x0

    .line 174
    const/4 v3, 0x0

    .line 175
    const/16 v6, 0x7d

    .line 176
    .line 177
    invoke-direct/range {v0 .. v6}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 178
    .line 179
    .line 180
    invoke-direct {p1, v0}, LH/N0;-><init>(LH/f1;)V

    .line 181
    .line 182
    .line 183
    return-object p1

    .line 184
    :cond_9
    sget-object p0, LH/M0;->a:LH/N0;

    .line 185
    .line 186
    return-object p0
.end method

.method public final e()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TS;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LH/r;->a:LI/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, LI/C0;->e()LI/C0$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LI/C0$b;->e()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final f(LH/b0;LH/b1;)LH/b0;
    .locals 0

    .line 1
    iput-object p2, p1, LH/b0;->d:LH/b1;

    .line 2
    .line 3
    return-object p1
.end method
