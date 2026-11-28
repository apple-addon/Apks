.class public final Landroidx/compose/ui/platform/g;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/compose/ui/platform/h;

.field public final synthetic b:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/h;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/platform/h;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/g;->a:Landroidx/compose/ui/platform/h;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/ui/platform/g;->b:Loi/p;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 v0, p2, 0x3

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    move v0, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    and-int/2addr p2, v2

    .line 19
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_b

    .line 24
    .line 25
    iget-object p2, p0, Landroidx/compose/ui/platform/g;->a:Landroidx/compose/ui/platform/h;

    .line 26
    .line 27
    iget-object v0, p2, Landroidx/compose/ui/platform/h;->a:Landroidx/compose/ui/platform/a;

    .line 28
    .line 29
    const v1, 0x7f0a0693

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0}, Lkotlin/jvm/internal/J;->g(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    const/4 v4, 0x0

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    check-cast v0, Ljava/util/Set;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move-object v0, v4

    .line 47
    :goto_1
    iget-object v3, p2, Landroidx/compose/ui/platform/h;->a:Landroidx/compose/ui/platform/a;

    .line 48
    .line 49
    if-nez v0, :cond_5

    .line 50
    .line 51
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    instance-of v5, v0, Landroid/view/View;

    .line 56
    .line 57
    if-eqz v5, :cond_2

    .line 58
    .line 59
    check-cast v0, Landroid/view/View;

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    move-object v0, v4

    .line 63
    :goto_2
    if-eqz v0, :cond_3

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    goto :goto_3

    .line 70
    :cond_3
    move-object v0, v4

    .line 71
    :goto_3
    invoke-static {v0}, Lkotlin/jvm/internal/J;->g(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    check-cast v0, Ljava/util/Set;

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_4
    move-object v0, v4

    .line 81
    :cond_5
    :goto_4
    if-eqz v0, :cond_6

    .line 82
    .line 83
    invoke-interface {p1}, Lz0/n;->B()LN0/e;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    invoke-interface {p1}, Lz0/n;->v()V

    .line 91
    .line 92
    .line 93
    :cond_6
    invoke-interface {p1, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 102
    .line 103
    if-nez v1, :cond_7

    .line 104
    .line 105
    if-ne v5, v6, :cond_8

    .line 106
    .line 107
    :cond_7
    new-instance v5, Landroidx/compose/ui/platform/d;

    .line 108
    .line 109
    invoke-direct {v5, p2, v4}, Landroidx/compose/ui/platform/d;-><init>(Landroidx/compose/ui/platform/h;Lkotlin/coroutines/Continuation;)V

    .line 110
    .line 111
    .line 112
    invoke-interface {p1, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_8
    check-cast v5, Loi/p;

    .line 116
    .line 117
    invoke-static {v3, v5, p1}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 118
    .line 119
    .line 120
    invoke-interface {p1, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    if-nez v1, :cond_9

    .line 129
    .line 130
    if-ne v5, v6, :cond_a

    .line 131
    .line 132
    :cond_9
    new-instance v5, Landroidx/compose/ui/platform/e;

    .line 133
    .line 134
    invoke-direct {v5, p2, v4}, Landroidx/compose/ui/platform/e;-><init>(Landroidx/compose/ui/platform/h;Lkotlin/coroutines/Continuation;)V

    .line 135
    .line 136
    .line 137
    invoke-interface {p1, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_a
    check-cast v5, Loi/p;

    .line 141
    .line 142
    invoke-static {v3, v5, p1}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 143
    .line 144
    .line 145
    sget-object v1, LN0/m;->a:Lz0/E1;

    .line 146
    .line 147
    invoke-virtual {v1, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    new-instance v1, Landroidx/compose/ui/platform/f;

    .line 152
    .line 153
    iget-object p0, p0, Landroidx/compose/ui/platform/g;->b:Loi/p;

    .line 154
    .line 155
    invoke-direct {v1, p2, p0}, Landroidx/compose/ui/platform/f;-><init>(Landroidx/compose/ui/platform/h;Loi/p;)V

    .line 156
    .line 157
    .line 158
    const p0, -0x10b420f1

    .line 159
    .line 160
    .line 161
    invoke-static {p0, v2, v1, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    const/16 p2, 0x38

    .line 166
    .line 167
    invoke-static {v0, p0, p1, p2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 168
    .line 169
    .line 170
    goto :goto_5

    .line 171
    :cond_b
    invoke-interface {p1}, Lz0/n;->I()V

    .line 172
    .line 173
    .line 174
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 175
    .line 176
    return-object p0
.end method
