.class public final LNi/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lgj/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LNi/t$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Lgj/i$a;
    .locals 0

    .line 1
    sget-object p0, Lgj/i$a;->CONFLICTS_ONLY:Lgj/i$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(LEi/a;LEi/a;LEi/e;)Lgj/i$b;
    .locals 4

    .line 1
    const-string p0, "superDescriptor"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "subDescriptor"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of p0, p1, LEi/b;

    .line 12
    .line 13
    if-eqz p0, :cond_8

    .line 14
    .line 15
    instance-of p0, p2, LEi/v;

    .line 16
    .line 17
    if-eqz p0, :cond_8

    .line 18
    .line 19
    invoke-static {p2}, LBi/m;->A(LEi/k;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_0
    sget p0, LNi/g;->l:I

    .line 28
    .line 29
    move-object p0, p2

    .line 30
    check-cast p0, LEi/v;

    .line 31
    .line 32
    invoke-interface {p0}, LEi/k;->getName()Ldj/f;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const-string v1, "getName(...)"

    .line 37
    .line 38
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, LNi/g;->b(Ldj/f;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    sget-object v0, LNi/K;->a:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-interface {p0}, LEi/k;->getName()Ldj/f;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sget-object v1, LNi/K;->j:Ljava/util/HashSet;

    .line 57
    .line 58
    invoke-virtual {v1, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_1

    .line 63
    .line 64
    goto/16 :goto_3

    .line 65
    .line 66
    :cond_1
    move-object v0, p1

    .line 67
    check-cast v0, LEi/b;

    .line 68
    .line 69
    invoke-static {v0}, LNi/J;->c(LEi/b;)LEi/b;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    instance-of v1, p1, LEi/v;

    .line 74
    .line 75
    if-eqz v1, :cond_2

    .line 76
    .line 77
    move-object v2, p1

    .line 78
    check-cast v2, LEi/v;

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    const/4 v2, 0x0

    .line 82
    :goto_0
    if-eqz v2, :cond_3

    .line 83
    .line 84
    invoke-interface {p0}, LEi/v;->B0()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    invoke-interface {v2}, LEi/v;->B0()Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-ne v3, v2, :cond_3

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    if-eqz v0, :cond_7

    .line 96
    .line 97
    invoke-interface {p0}, LEi/v;->B0()Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-nez v2, :cond_4

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_4
    :goto_1
    instance-of v2, p3, LPi/c;

    .line 105
    .line 106
    if-eqz v2, :cond_8

    .line 107
    .line 108
    invoke-interface {p0}, LEi/v;->q0()LEi/v;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    if-eqz v2, :cond_5

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_5
    if-eqz v0, :cond_8

    .line 116
    .line 117
    invoke-static {p3, v0}, LNi/J;->d(LEi/e;LEi/b;)Z

    .line 118
    .line 119
    .line 120
    move-result p3

    .line 121
    if-eqz p3, :cond_6

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_6
    instance-of p3, v0, LEi/v;

    .line 125
    .line 126
    if-eqz p3, :cond_7

    .line 127
    .line 128
    if-eqz v1, :cond_7

    .line 129
    .line 130
    check-cast v0, LEi/v;

    .line 131
    .line 132
    invoke-static {v0}, LNi/g;->a(LEi/v;)LEi/v;

    .line 133
    .line 134
    .line 135
    move-result-object p3

    .line 136
    if-eqz p3, :cond_7

    .line 137
    .line 138
    const/4 p3, 0x2

    .line 139
    invoke-static {p0, p3}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    move-object v0, p1

    .line 144
    check-cast v0, LEi/v;

    .line 145
    .line 146
    invoke-interface {v0}, LEi/v;->a()LEi/v;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    const-string v1, "getOriginal(...)"

    .line 151
    .line 152
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-static {v0, p3}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p3

    .line 159
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result p0

    .line 163
    if-eqz p0, :cond_7

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :cond_7
    :goto_2
    sget-object p0, Lgj/i$b;->INCOMPATIBLE:Lgj/i$b;

    .line 167
    .line 168
    return-object p0

    .line 169
    :cond_8
    :goto_3
    invoke-static {p1, p2}, LNi/t$a;->a(LEi/a;LEi/a;)Z

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    if-eqz p0, :cond_9

    .line 174
    .line 175
    sget-object p0, Lgj/i$b;->INCOMPATIBLE:Lgj/i$b;

    .line 176
    .line 177
    return-object p0

    .line 178
    :cond_9
    sget-object p0, Lgj/i$b;->UNKNOWN:Lgj/i$b;

    .line 179
    .line 180
    return-object p0
.end method
