.class public final Lcb/b0$e;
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
        "Ljava/lang/Boolean;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ldb/a;

.field public final synthetic b:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Ldb/a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:I

.field public final synthetic d:LSb/S0;


# direct methods
.method public constructor <init>(Ldb/a;LM0/q;ILSb/S0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/a;",
            "LM0/q<",
            "Ldb/a;",
            ">;I",
            "LSb/S0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/b0$e;->a:Ldb/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/b0$e;->b:LM0/q;

    .line 7
    .line 8
    iput p3, p0, Lcb/b0$e;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcb/b0$e;->d:LSb/S0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    move-object v5, p2

    .line 8
    check-cast v5, Lz0/n;

    .line 9
    .line 10
    check-cast p3, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    and-int/lit8 p3, p2, 0x6

    .line 17
    .line 18
    if-nez p3, :cond_1

    .line 19
    .line 20
    invoke-interface {v5, p1}, Lz0/n;->c(Z)Z

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    if-eqz p3, :cond_0

    .line 25
    .line 26
    const/4 p3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p3, 0x2

    .line 29
    :goto_0
    or-int/2addr p2, p3

    .line 30
    :cond_1
    and-int/lit8 p2, p2, 0x13

    .line 31
    .line 32
    const/16 p3, 0x12

    .line 33
    .line 34
    if-ne p2, p3, :cond_3

    .line 35
    .line 36
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-nez p2, :cond_2

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-interface {v5}, Lz0/n;->I()V

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_3
    :goto_1
    const p2, -0x3db197a2

    .line 48
    .line 49
    .line 50
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 51
    .line 52
    .line 53
    if-eqz p1, :cond_4

    .line 54
    .line 55
    sget-object p2, LRb/n;->d:Lz0/E1;

    .line 56
    .line 57
    invoke-interface {v5, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    check-cast p2, Lbc/a;

    .line 62
    .line 63
    iget-wide p2, p2, Lbc/a;->x:J

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    sget-wide p2, LV0/y;->h:J

    .line 67
    .line 68
    :goto_2
    invoke-interface {v5}, Lz0/n;->J()V

    .line 69
    .line 70
    .line 71
    xor-int/lit8 v1, p1, 0x1

    .line 72
    .line 73
    const p1, -0x3db16d56

    .line 74
    .line 75
    .line 76
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Lcb/b0$e;->b:LM0/q;

    .line 80
    .line 81
    invoke-interface {v5, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    iget v2, p0, Lcb/b0$e;->c:I

    .line 86
    .line 87
    invoke-interface {v5, v2}, Lz0/n;->e(I)Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    or-int/2addr v0, v3

    .line 92
    iget-object v3, p0, Lcb/b0$e;->a:Ldb/a;

    .line 93
    .line 94
    invoke-interface {v5, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    or-int/2addr v0, v4

    .line 99
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    if-nez v0, :cond_5

    .line 104
    .line 105
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 106
    .line 107
    if-ne v4, v0, :cond_6

    .line 108
    .line 109
    :cond_5
    new-instance v4, Lcb/d0;

    .line 110
    .line 111
    invoke-direct {v4, p1, v2, v3}, Lcb/d0;-><init>(LM0/q;ILdb/a;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v5, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_6
    move-object v2, v4

    .line 118
    check-cast v2, Loi/a;

    .line 119
    .line 120
    invoke-interface {v5}, Lz0/n;->J()V

    .line 121
    .line 122
    .line 123
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 124
    .line 125
    iget-object v0, v3, Ldb/a;->a:Ljava/lang/String;

    .line 126
    .line 127
    const-string v3, "pl_"

    .line 128
    .line 129
    invoke-static {v3, v0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const-string v3, "dragDropState"

    .line 134
    .line 135
    iget-object v4, p0, Lcb/b0$e;->d:LSb/S0;

    .line 136
    .line 137
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    const-string v3, "key"

    .line 141
    .line 142
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    new-instance v3, LSb/n0;

    .line 146
    .line 147
    invoke-direct {v3, v4, v0}, LSb/n0;-><init>(LSb/S0;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-static {p1, v4, v3}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    sget-object v0, LV0/a0;->a:LV0/a0$a;

    .line 155
    .line 156
    invoke-static {p1, p2, p3, v0}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    const/4 v6, 0x0

    .line 161
    iget-object v0, p0, Lcb/b0$e;->a:Ldb/a;

    .line 162
    .line 163
    invoke-static/range {v0 .. v6}, Lcb/b0;->g(Ldb/a;ZLoi/a;LO0/i;LO0/i;Lz0/n;I)V

    .line 164
    .line 165
    .line 166
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 167
    .line 168
    return-object p0
.end method
