.class public final LSb/Y3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Ljava/lang/String;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:F

.field public final synthetic b:J


# direct methods
.method public constructor <init>(JF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p3, p0, LSb/Y3;->a:F

    .line 5
    .line 6
    iput-wide p1, p0, LSb/Y3;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    move-object v5, p2

    .line 4
    check-cast v5, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "it"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_2

    .line 34
    .line 35
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 36
    .line 37
    const/high16 p2, 0x3f800000    # 1.0f

    .line 38
    .line 39
    invoke-static {p1, p2}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    sget-object p3, LO0/c$a;->a:LO0/e;

    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    invoke-static {p3, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    invoke-interface {v5}, Lz0/n;->m()J

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-static {p2, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    sget-object v2, Lo1/g;->I:Lo1/g$a;

    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    sget-object v2, Lo1/g$a;->b:Lo1/E$a;

    .line 72
    .line 73
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    if-eqz v3, :cond_3

    .line 78
    .line 79
    invoke-interface {v5}, Lz0/n;->G()V

    .line 80
    .line 81
    .line 82
    invoke-interface {v5}, Lz0/n;->g()Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_2

    .line 87
    .line 88
    invoke-interface {v5, v2}, Lz0/n;->H(Loi/a;)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    invoke-interface {v5}, Lz0/n;->r()V

    .line 93
    .line 94
    .line 95
    :goto_1
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 96
    .line 97
    invoke-static {p3, v2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 98
    .line 99
    .line 100
    sget-object p3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 101
    .line 102
    invoke-static {v1, p3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    .line 108
    move-result-object p3

    .line 109
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 110
    .line 111
    invoke-static {v5, p3, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 112
    .line 113
    .line 114
    sget-object p3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 115
    .line 116
    invoke-static {v5, p3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 117
    .line 118
    .line 119
    sget-object p3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 120
    .line 121
    invoke-static {p2, p3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 122
    .line 123
    .line 124
    sget-object p2, LS/q;->a:LS/q;

    .line 125
    .line 126
    const p3, 0x7f0804f3

    .line 127
    .line 128
    .line 129
    const/16 v0, 0x36

    .line 130
    .line 131
    invoke-static {p3, v5, v0}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    iget v1, v1, Lb1/d;->c:F

    .line 136
    .line 137
    iget v2, p0, LSb/Y3;->a:F

    .line 138
    .line 139
    mul-float/2addr v1, v2

    .line 140
    invoke-static {p1, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    sget-object v1, LO0/c$a;->g:LO0/e;

    .line 145
    .line 146
    invoke-virtual {p2, p1, v1}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    sget p2, LSb/a4;->c:F

    .line 151
    .line 152
    const/4 v1, 0x0

    .line 153
    const/4 v2, 0x1

    .line 154
    invoke-static {p1, v1, p2, v2}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-static {p3, v5, v0}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    const/16 v6, 0x30

    .line 163
    .line 164
    const/4 v7, 0x0

    .line 165
    const/4 v1, 0x0

    .line 166
    iget-wide v3, p0, LSb/Y3;->b:J

    .line 167
    .line 168
    invoke-static/range {v0 .. v7}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 169
    .line 170
    .line 171
    invoke-interface {v5}, Lz0/n;->u()V

    .line 172
    .line 173
    .line 174
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 175
    .line 176
    return-object p0

    .line 177
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 178
    .line 179
    .line 180
    const/4 p0, 0x0

    .line 181
    throw p0
.end method
