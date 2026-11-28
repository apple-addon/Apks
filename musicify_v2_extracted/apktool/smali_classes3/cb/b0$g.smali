.class public final Lcb/b0$g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcb/b0;->b(Ldb/b;Landroid/net/Uri;Ljava/lang/String;Loi/a;Loi/a;Loi/l;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/b0$g;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/b0$g;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

    .line 6
    .line 7
    move-object/from16 v12, p2

    .line 8
    .line 9
    check-cast v12, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$item"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v12}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v12}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    const v1, 0x7f140a88

    .line 42
    .line 43
    .line 44
    invoke-static {v12, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 49
    .line 50
    invoke-interface {v12, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Lbc/a;

    .line 55
    .line 56
    iget-wide v8, v3, Lbc/a;->h:J

    .line 57
    .line 58
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 59
    .line 60
    invoke-interface {v12, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    check-cast v3, Lbc/g;

    .line 65
    .line 66
    iget-object v10, v3, Lbc/g;->l:Lg8/a;

    .line 67
    .line 68
    invoke-interface {v12, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    check-cast v1, Lbc/a;

    .line 73
    .line 74
    iget-wide v6, v1, Lbc/a;->l:J

    .line 75
    .line 76
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 77
    .line 78
    const v1, -0x393fbed5

    .line 79
    .line 80
    .line 81
    invoke-interface {v12, v1}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 89
    .line 90
    if-ne v1, v3, :cond_2

    .line 91
    .line 92
    new-instance v1, Lcb/e0;

    .line 93
    .line 94
    iget-object v3, v0, Lcb/b0$g;->b:Lz0/t0;

    .line 95
    .line 96
    const/4 v4, 0x0

    .line 97
    invoke-direct {v1, v3, v4}, Lcb/e0;-><init>(Lz0/t0;I)V

    .line 98
    .line 99
    .line 100
    invoke-interface {v12, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    move-object/from16 v17, v1

    .line 104
    .line 105
    check-cast v17, Loi/a;

    .line 106
    .line 107
    invoke-interface {v12}, Lz0/n;->J()V

    .line 108
    .line 109
    .line 110
    const/4 v15, 0x0

    .line 111
    const/16 v18, 0xf

    .line 112
    .line 113
    const/4 v14, 0x0

    .line 114
    const/16 v16, 0x0

    .line 115
    .line 116
    invoke-static/range {v13 .. v18}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    const v3, 0x7f0700e6

    .line 121
    .line 122
    .line 123
    invoke-static {v12, v3}, LE1/M;->f(Lz0/n;I)F

    .line 124
    .line 125
    .line 126
    move-result v3

    .line 127
    invoke-static {v1, v3}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    const/high16 v3, 0x3f800000    # 1.0f

    .line 132
    .line 133
    invoke-static {v1, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    const/4 v13, 0x0

    .line 138
    const/16 v14, 0x88

    .line 139
    .line 140
    iget-object v3, v0, Lcb/b0$g;->a:Loi/a;

    .line 141
    .line 142
    const/4 v5, 0x0

    .line 143
    const/4 v11, 0x0

    .line 144
    invoke-static/range {v2 .. v14}, LSb/u1;->a(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZLz0/n;II)V

    .line 145
    .line 146
    .line 147
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    .line 149
    return-object v0
.end method
