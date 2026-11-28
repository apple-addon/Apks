.class public final Lk8/M0$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/M0;->d(LN8/q;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/a;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:LN8/q;

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;LN8/q;Loi/l;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "LN8/q;",
            "Loi/l<",
            "-",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/M0$d;->a:Ljava/util/Set;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/M0$d;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/M0$d;->c:LN8/q;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/M0$d;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/M0$d;->e:Loi/a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v7}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 28
    .line 29
    sget p2, Lk8/H0;->a:F

    .line 30
    .line 31
    sget v0, Lk8/H0;->b:F

    .line 32
    .line 33
    invoke-static {p1, p2, v0}, LS/f1;->a(LO0/i;FF)LO0/i;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 38
    .line 39
    invoke-interface {v7, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lbc/a;

    .line 44
    .line 45
    iget-wide v0, v0, Lbc/a;->q:J

    .line 46
    .line 47
    sget-object v2, LRb/n;->f:Lz0/E1;

    .line 48
    .line 49
    invoke-interface {v7, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Lbc/f;

    .line 54
    .line 55
    iget-object v2, v2, Lbc/f;->a:La0/g;

    .line 56
    .line 57
    invoke-static {p2, v0, v1, v2}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    sget-object v0, LS/e;->c:LS/e$l;

    .line 62
    .line 63
    sget-object v1, LO0/c$a;->m:LO0/e$a;

    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    invoke-static {v0, v1, v7, v2}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-interface {v7}, Lz0/n;->m()J

    .line 71
    .line 72
    .line 73
    move-result-wide v1

    .line 74
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-static {p2, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 92
    .line 93
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    if-eqz v4, :cond_3

    .line 98
    .line 99
    invoke-interface {v7}, Lz0/n;->G()V

    .line 100
    .line 101
    .line 102
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-eqz v4, :cond_2

    .line 107
    .line 108
    invoke-interface {v7, v3}, Lz0/n;->H(Loi/a;)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_2
    invoke-interface {v7}, Lz0/n;->r()V

    .line 113
    .line 114
    .line 115
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 116
    .line 117
    invoke-static {v0, v3, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 118
    .line 119
    .line 120
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 121
    .line 122
    invoke-static {v2, v0, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 123
    .line 124
    .line 125
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 130
    .line 131
    invoke-static {v7, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 132
    .line 133
    .line 134
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 135
    .line 136
    invoke-static {v7, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 137
    .line 138
    .line 139
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 140
    .line 141
    invoke-static {p2, v0, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 142
    .line 143
    .line 144
    sget-object v0, LS/B;->a:LS/B;

    .line 145
    .line 146
    sget p2, Lac/c;->a:F

    .line 147
    .line 148
    invoke-static {p1, p2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-static {p1, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 153
    .line 154
    .line 155
    iget-object v5, p0, Lk8/M0$d;->e:Loi/a;

    .line 156
    .line 157
    const/4 v6, 0x0

    .line 158
    iget-object v1, p0, Lk8/M0$d;->a:Ljava/util/Set;

    .line 159
    .line 160
    iget-object v2, p0, Lk8/M0$d;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 161
    .line 162
    iget-object v3, p0, Lk8/M0$d;->c:LN8/q;

    .line 163
    .line 164
    iget-object v4, p0, Lk8/M0$d;->d:Loi/l;

    .line 165
    .line 166
    const/4 v8, 0x6

    .line 167
    const/16 v9, 0x20

    .line 168
    .line 169
    invoke-static/range {v0 .. v9}, Lk8/M0;->c(LS/A;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;LN8/q;Loi/l;Loi/a;LO1/f;Lz0/n;II)V

    .line 170
    .line 171
    .line 172
    invoke-interface {v7}, Lz0/n;->u()V

    .line 173
    .line 174
    .line 175
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0

    .line 178
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 179
    .line 180
    .line 181
    const/4 p0, 0x0

    .line 182
    throw p0
.end method
