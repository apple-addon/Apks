.class public final Lla/f1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/f1;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lz0/n;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    and-int/lit8 v1, v1, 0x3

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    if-ne v1, v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Lz0/n;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-interface {v0}, Lz0/n;->I()V

    .line 26
    .line 27
    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :cond_1
    :goto_0
    sget-object v1, LO0/c$a;->k:LO0/e$b;

    .line 31
    .line 32
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    sget-object v3, LS/e;->a:LS/e$k;

    .line 35
    .line 36
    const/16 v4, 0x30

    .line 37
    .line 38
    invoke-static {v3, v1, v0, v4}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v0}, Lz0/n;->m()J

    .line 43
    .line 44
    .line 45
    move-result-wide v3

    .line 46
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-interface {v0}, Lz0/n;->q()Lz0/J0;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-static {v2, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 59
    .line 60
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 64
    .line 65
    invoke-interface {v0}, Lz0/n;->k()Lz0/c;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    if-eqz v6, :cond_3

    .line 70
    .line 71
    invoke-interface {v0}, Lz0/n;->G()V

    .line 72
    .line 73
    .line 74
    invoke-interface {v0}, Lz0/n;->g()Z

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    if-eqz v6, :cond_2

    .line 79
    .line 80
    invoke-interface {v0, v5}, Lz0/n;->H(Loi/a;)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-interface {v0}, Lz0/n;->r()V

    .line 85
    .line 86
    .line 87
    :goto_1
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 88
    .line 89
    invoke-static {v1, v5, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 90
    .line 91
    .line 92
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 93
    .line 94
    invoke-static {v4, v1, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 102
    .line 103
    invoke-static {v0, v1, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 104
    .line 105
    .line 106
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 107
    .line 108
    invoke-static {v0, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 109
    .line 110
    .line 111
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 112
    .line 113
    invoke-static {v2, v1, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 114
    .line 115
    .line 116
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 117
    .line 118
    invoke-interface {v0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Lbc/g;

    .line 123
    .line 124
    iget-object v1, v1, Lbc/g;->J:Lg8/a;

    .line 125
    .line 126
    invoke-virtual {v1, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 127
    .line 128
    .line 129
    move-result-object v20

    .line 130
    sget-wide v2, Lla/G1;->a:J

    .line 131
    .line 132
    const/16 v23, 0x0

    .line 133
    .line 134
    const v24, 0x1fffa

    .line 135
    .line 136
    .line 137
    move-object/from16 v1, p0

    .line 138
    .line 139
    iget-object v1, v1, Lla/f1;->a:Ljava/lang/String;

    .line 140
    .line 141
    move-object/from16 v21, v0

    .line 142
    .line 143
    move-object v0, v1

    .line 144
    const/4 v1, 0x0

    .line 145
    const-wide/16 v4, 0x0

    .line 146
    .line 147
    const/4 v6, 0x0

    .line 148
    const/4 v7, 0x0

    .line 149
    const/4 v8, 0x0

    .line 150
    const-wide/16 v9, 0x0

    .line 151
    .line 152
    const/4 v11, 0x0

    .line 153
    const/4 v12, 0x0

    .line 154
    const-wide/16 v13, 0x0

    .line 155
    .line 156
    const/4 v15, 0x0

    .line 157
    const/16 v16, 0x0

    .line 158
    .line 159
    const/16 v17, 0x0

    .line 160
    .line 161
    const/16 v18, 0x0

    .line 162
    .line 163
    const/16 v19, 0x0

    .line 164
    .line 165
    const/16 v22, 0x180

    .line 166
    .line 167
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 168
    .line 169
    .line 170
    invoke-interface/range {v21 .. v21}, Lz0/n;->u()V

    .line 171
    .line 172
    .line 173
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 174
    .line 175
    return-object v0

    .line 176
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 177
    .line 178
    .line 179
    const/4 v0, 0x0

    .line 180
    throw v0
.end method
