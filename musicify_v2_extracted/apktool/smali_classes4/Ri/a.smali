.class public final LRi/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final a:LRi/b;


# direct methods
.method public constructor <init>(LRi/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRi/a;->a:LRi/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LUi/q;

    .line 2
    .line 3
    const-string v0, "m"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LRi/a;->a:LRi/b;

    .line 9
    .line 10
    iget-object p0, p0, LRi/b;->b:Loi/l;

    .line 11
    .line 12
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    const/4 v0, 0x0

    .line 23
    if-eqz p0, :cond_a

    .line 24
    .line 25
    invoke-interface {p1}, LUi/p;->i()LKi/t;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    iget-object p0, p0, LKi/t;->a:Ljava/lang/Class;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Class;->isInterface()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    const/4 v1, 0x1

    .line 36
    if-eqz p0, :cond_9

    .line 37
    .line 38
    invoke-interface {p1}, LUi/s;->getName()Ldj/f;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Ldj/f;->e()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    const v3, -0x69e9ad94

    .line 51
    .line 52
    .line 53
    if-eq v2, v3, :cond_7

    .line 54
    .line 55
    const v3, -0x4d378041

    .line 56
    .line 57
    .line 58
    if-eq v2, v3, :cond_1

    .line 59
    .line 60
    const v3, 0x8cdac1b

    .line 61
    .line 62
    .line 63
    if-eq v2, v3, :cond_0

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_0
    const-string v2, "hashCode"

    .line 67
    .line 68
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    if-nez p0, :cond_8

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    const-string v2, "equals"

    .line 76
    .line 77
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-nez p0, :cond_2

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-interface {p1}, LUi/q;->g()Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {p0}, Lbi/v;->B0(Ljava/util/List;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    check-cast p0, LUi/z;

    .line 93
    .line 94
    const/4 p1, 0x0

    .line 95
    if-eqz p0, :cond_3

    .line 96
    .line 97
    invoke-interface {p0}, LUi/z;->getType()LUi/w;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    goto :goto_0

    .line 102
    :cond_3
    move-object p0, p1

    .line 103
    :goto_0
    instance-of v2, p0, LUi/j;

    .line 104
    .line 105
    if-eqz v2, :cond_4

    .line 106
    .line 107
    move-object p1, p0

    .line 108
    check-cast p1, LUi/j;

    .line 109
    .line 110
    :cond_4
    if-nez p1, :cond_5

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_5
    invoke-interface {p1}, LUi/j;->a()LUi/i;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    instance-of p1, p0, LUi/g;

    .line 118
    .line 119
    if-eqz p1, :cond_6

    .line 120
    .line 121
    check-cast p0, LUi/g;

    .line 122
    .line 123
    invoke-interface {p0}, LUi/g;->c()Ldj/c;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    if-eqz p0, :cond_6

    .line 128
    .line 129
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 130
    .line 131
    iget-object p0, p0, Ldj/d;->a:Ljava/lang/String;

    .line 132
    .line 133
    const-string p1, "java.lang.Object"

    .line 134
    .line 135
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    if-eqz p0, :cond_6

    .line 140
    .line 141
    move p0, v1

    .line 142
    goto :goto_2

    .line 143
    :cond_6
    :goto_1
    move p0, v0

    .line 144
    goto :goto_2

    .line 145
    :cond_7
    const-string v2, "toString"

    .line 146
    .line 147
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result p0

    .line 151
    if-eqz p0, :cond_6

    .line 152
    .line 153
    :cond_8
    invoke-interface {p1}, LUi/q;->g()Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    check-cast p0, Ljava/util/ArrayList;

    .line 158
    .line 159
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 160
    .line 161
    .line 162
    move-result p0

    .line 163
    :goto_2
    if-eqz p0, :cond_9

    .line 164
    .line 165
    move p0, v1

    .line 166
    goto :goto_3

    .line 167
    :cond_9
    move p0, v0

    .line 168
    :goto_3
    if-nez p0, :cond_a

    .line 169
    .line 170
    move v0, v1

    .line 171
    :cond_a
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    return-object p0
.end method
