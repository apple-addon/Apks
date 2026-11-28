.class public final Lrj/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LBi/b;


# instance fields
.field public final b:Lrj/d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lrj/d;

    .line 5
    .line 6
    invoke-direct {v0}, Lrj/d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lrj/b;->b:Lrj/d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Ltj/c;LEi/D;Ljava/lang/Iterable;LGi/c;LGi/a;Z)LEi/M;
    .locals 14

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    const-string v0, "builtInsModule"

    .line 4
    .line 5
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "classDescriptorFactories"

    .line 9
    .line 10
    move-object/from16 v6, p3

    .line 11
    .line 12
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "platformDependentDeclarationFilter"

    .line 16
    .line 17
    move-object/from16 v9, p4

    .line 18
    .line 19
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "additionalClassPartsProvider"

    .line 23
    .line 24
    move-object/from16 v8, p5

    .line 25
    .line 26
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, LBi/s;->q:Ljava/util/Set;

    .line 30
    .line 31
    new-instance v3, Lb0/A1;

    .line 32
    .line 33
    iget-object p0, p0, Lrj/b;->b:Lrj/d;

    .line 34
    .line 35
    invoke-direct {v3, p0}, Lb0/A1;-><init>(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const-string p0, "packageFqNames"

    .line 39
    .line 40
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    check-cast v0, Ljava/lang/Iterable;

    .line 44
    .line 45
    new-instance p0, Ljava/util/ArrayList;

    .line 46
    .line 47
    const/16 v4, 0xa

    .line 48
    .line 49
    invoke-static {v0, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    invoke-direct {p0, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-eqz v4, :cond_1

    .line 65
    .line 66
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    check-cast v4, Ldj/c;

    .line 71
    .line 72
    sget-object v5, Lrj/a;->m:Lrj/a;

    .line 73
    .line 74
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {v4}, Lrj/a;->a(Ldj/c;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    invoke-virtual {v3, v5}, Lb0/A1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    check-cast v7, Ljava/io/InputStream;

    .line 86
    .line 87
    if-eqz v7, :cond_0

    .line 88
    .line 89
    invoke-static {v4, p1, v2, v7}, Lrj/c$a;->a(Ldj/c;Ltj/c;LEi/D;Ljava/io/InputStream;)Lrj/c;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 98
    .line 99
    const-string v0, "Resource not found in classpath: "

    .line 100
    .line 101
    invoke-static {v0, v5}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw p0

    .line 109
    :cond_1
    new-instance v5, LEi/M;

    .line 110
    .line 111
    invoke-direct {v5, p0}, LEi/M;-><init>(Ljava/util/ArrayList;)V

    .line 112
    .line 113
    .line 114
    new-instance v7, LEi/H;

    .line 115
    .line 116
    invoke-direct {v7, p1, v2}, LEi/H;-><init>(Ltj/c;LEi/D;)V

    .line 117
    .line 118
    .line 119
    new-instance v0, Lqj/l;

    .line 120
    .line 121
    new-instance v3, Lcom/google/android/gms/internal/cast/B0;

    .line 122
    .line 123
    invoke-direct {v3, v5}, Lcom/google/android/gms/internal/cast/B0;-><init>(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    new-instance v4, Lqj/e;

    .line 127
    .line 128
    sget-object v10, Lrj/a;->m:Lrj/a;

    .line 129
    .line 130
    invoke-direct {v4, v2, v7, v10}, Lqj/e;-><init>(LEi/D;LEi/H;Lrj/a;)V

    .line 131
    .line 132
    .line 133
    new-instance v12, LW/K;

    .line 134
    .line 135
    invoke-direct {v12, p1}, LW/K;-><init>(Ltj/c;)V

    .line 136
    .line 137
    .line 138
    iget-object v10, v10, Lpj/a;->a:Lej/f;

    .line 139
    .line 140
    const/4 v11, 0x0

    .line 141
    const/high16 v13, 0xd0000

    .line 142
    .line 143
    move-object v1, p1

    .line 144
    invoke-direct/range {v0 .. v13}, Lqj/l;-><init>(Ltj/c;LEi/D;Lcom/google/android/gms/internal/cast/B0;Lqj/e;LEi/O;Ljava/lang/Iterable;LEi/H;LGi/a;LGi/c;Lej/f;Lvj/o;LW/K;I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-eqz v1, :cond_2

    .line 156
    .line 157
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    check-cast v1, Lrj/c;

    .line 162
    .line 163
    invoke-virtual {v1, v0}, Lqj/p;->N0(Lqj/l;)V

    .line 164
    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_2
    return-object v5
.end method
