.class public final Lcom/apple/android/music/ui/modal/J0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:F

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LH0/h;FLoi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/J0;->a:LH0/h;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/ui/modal/J0;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/J0;->c:Loi/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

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
    const-string p3, "$this$BottomSheetScaffold"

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
    invoke-interface {v4}, Lz0/n;->j()Z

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
    invoke-interface {v4}, Lz0/n;->I()V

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
    sget-object p2, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 38
    .line 39
    invoke-static {v4}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    iget-object p2, p2, LS/w1;->e:LS/b;

    .line 44
    .line 45
    invoke-static {p2, v4}, LS/x1;->b(LS/t1;Lz0/n;)LS/m0;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-static {p1, p2}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    sget-object p2, LS/e;->c:LS/e$l;

    .line 54
    .line 55
    sget-object p3, LO0/c$a;->m:LO0/e$a;

    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    invoke-static {p2, p3, v4, v0}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-interface {v4}, Lz0/n;->m()J

    .line 63
    .line 64
    .line 65
    move-result-wide v0

    .line 66
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 67
    .line 68
    .line 69
    move-result p3

    .line 70
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {p1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    sget-object v1, Lo1/g;->I:Lo1/g$a;

    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 84
    .line 85
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    if-eqz v2, :cond_3

    .line 90
    .line 91
    invoke-interface {v4}, Lz0/n;->G()V

    .line 92
    .line 93
    .line 94
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_2

    .line 99
    .line 100
    invoke-interface {v4, v1}, Lz0/n;->H(Loi/a;)V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_2
    invoke-interface {v4}, Lz0/n;->r()V

    .line 105
    .line 106
    .line 107
    :goto_1
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 108
    .line 109
    invoke-static {p2, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 110
    .line 111
    .line 112
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 113
    .line 114
    invoke-static {v0, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 115
    .line 116
    .line 117
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    sget-object p3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 122
    .line 123
    invoke-static {v4, p2, p3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 124
    .line 125
    .line 126
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 127
    .line 128
    invoke-static {v4, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 129
    .line 130
    .line 131
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 132
    .line 133
    invoke-static {p1, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 134
    .line 135
    .line 136
    sget-object v1, LS/B;->a:LS/B;

    .line 137
    .line 138
    new-instance v2, LO1/f;

    .line 139
    .line 140
    iget p1, p0, Lcom/apple/android/music/ui/modal/J0;->b:F

    .line 141
    .line 142
    invoke-direct {v2, p1}, LO1/f;-><init>(F)V

    .line 143
    .line 144
    .line 145
    const/4 p1, 0x6

    .line 146
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/J0;->a:LH0/h;

    .line 151
    .line 152
    iget-object v3, p0, Lcom/apple/android/music/ui/modal/J0;->c:Loi/a;

    .line 153
    .line 154
    invoke-virtual/range {v0 .. v5}, LH0/h;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    invoke-interface {v4}, Lz0/n;->u()V

    .line 158
    .line 159
    .line 160
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 161
    .line 162
    return-object p0

    .line 163
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 164
    .line 165
    .line 166
    const/4 p0, 0x0

    .line 167
    throw p0
.end method
