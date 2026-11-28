.class public final Lcb/b0$b;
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
.field public final synthetic a:Landroid/net/Uri;

.field public final synthetic b:Ldb/b;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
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
.method public constructor <init>(Landroid/net/Uri;Ldb/b;Lz0/t0;Lz0/t0;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ldb/b;",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;",
            "Lz0/t0<",
            "Ljava/lang/String;",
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
    iput-object p1, p0, Lcb/b0$b;->a:Landroid/net/Uri;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/b0$b;->b:Ldb/b;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/b0$b;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/b0$b;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lcb/b0$b;->e:Loi/a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    move-object v8, p2

    .line 4
    check-cast v8, Lz0/n;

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
    const-string p3, "$this$item"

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
    invoke-interface {v8}, Lz0/n;->j()Z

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
    invoke-interface {v8}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_4

    .line 34
    .line 35
    :cond_1
    :goto_0
    iget-object p1, p0, Lcb/b0$b;->c:Lz0/t0;

    .line 36
    .line 37
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    move-object v0, p2

    .line 42
    check-cast v0, Ljava/lang/String;

    .line 43
    .line 44
    iget-object p2, p0, Lcb/b0$b;->d:Lz0/t0;

    .line 45
    .line 46
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    move-object v1, p3

    .line 51
    check-cast v1, Ljava/lang/String;

    .line 52
    .line 53
    iget-object p3, p0, Lcb/b0$b;->a:Landroid/net/Uri;

    .line 54
    .line 55
    if-eqz p3, :cond_3

    .line 56
    .line 57
    sget-object v2, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 58
    .line 59
    invoke-virtual {p3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_2

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    const/4 p3, 0x0

    .line 67
    :goto_1
    if-eqz p3, :cond_3

    .line 68
    .line 69
    :goto_2
    move-object v2, p3

    .line 70
    goto :goto_3

    .line 71
    :cond_3
    iget-object p3, p0, Lcb/b0$b;->b:Ldb/b;

    .line 72
    .line 73
    iget-object p3, p3, Ldb/b;->c:Ljava/lang/String;

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :goto_3
    const p3, -0x394184c3

    .line 77
    .line 78
    .line 79
    invoke-interface {v8, p3}, Lz0/n;->P(I)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v8, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p3

    .line 86
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 91
    .line 92
    if-nez p3, :cond_4

    .line 93
    .line 94
    if-ne v3, v4, :cond_5

    .line 95
    .line 96
    :cond_4
    new-instance v3, Lb9/n;

    .line 97
    .line 98
    const/4 p3, 0x1

    .line 99
    invoke-direct {v3, p1, p3}, Lb9/n;-><init>(Lz0/t0;I)V

    .line 100
    .line 101
    .line 102
    invoke-interface {v8, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :cond_5
    check-cast v3, Loi/l;

    .line 106
    .line 107
    invoke-interface {v8}, Lz0/n;->J()V

    .line 108
    .line 109
    .line 110
    const p1, -0x39417e41

    .line 111
    .line 112
    .line 113
    invoke-interface {v8, p1}, Lz0/n;->P(I)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v8, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p3

    .line 124
    if-nez p1, :cond_6

    .line 125
    .line 126
    if-ne p3, v4, :cond_7

    .line 127
    .line 128
    :cond_6
    new-instance p3, LVb/b0;

    .line 129
    .line 130
    const/4 p1, 0x1

    .line 131
    invoke-direct {p3, p2, p1}, LVb/b0;-><init>(Lz0/t0;I)V

    .line 132
    .line 133
    .line 134
    invoke-interface {v8, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    :cond_7
    check-cast p3, Loi/l;

    .line 138
    .line 139
    const p1, -0x39417105

    .line 140
    .line 141
    .line 142
    invoke-static {v8, p1}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    if-ne p1, v4, :cond_8

    .line 147
    .line 148
    new-instance p1, Lcb/c0;

    .line 149
    .line 150
    const/4 p2, 0x0

    .line 151
    invoke-direct {p1, p2}, Lcb/c0;-><init>(I)V

    .line 152
    .line 153
    .line 154
    invoke-interface {v8, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :cond_8
    move-object v6, p1

    .line 158
    check-cast v6, Loi/p;

    .line 159
    .line 160
    invoke-interface {v8}, Lz0/n;->J()V

    .line 161
    .line 162
    .line 163
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 164
    .line 165
    const p2, 0x7f0703c3

    .line 166
    .line 167
    .line 168
    invoke-static {v8, p2}, LE1/M;->f(Lz0/n;I)F

    .line 169
    .line 170
    .line 171
    move-result p2

    .line 172
    sget v4, Lcb/k;->d:F

    .line 173
    .line 174
    invoke-static {p1, p2, v4}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    iget-object v5, p0, Lcb/b0$b;->e:Loi/a;

    .line 179
    .line 180
    const/high16 v9, 0x180000

    .line 181
    .line 182
    move-object v4, p3

    .line 183
    invoke-static/range {v0 .. v9}, Lcb/y;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Comparable;Loi/l;Loi/l;Loi/a;Loi/p;LO0/i;Lz0/n;I)V

    .line 184
    .line 185
    .line 186
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 187
    .line 188
    return-object p0
.end method
