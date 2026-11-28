.class public final LNi/r;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LNi/b;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LNi/b;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Ljava/lang/Object;

.field public static final d:Ljava/lang/Object;

.field public static final e:Ljava/util/LinkedHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    sget-object v0, LNi/b;->FIELD:LNi/b;

    .line 2
    .line 3
    sget-object v1, LNi/b;->METHOD_RETURN_TYPE:LNi/b;

    .line 4
    .line 5
    sget-object v2, LNi/b;->VALUE_PARAMETER:LNi/b;

    .line 6
    .line 7
    sget-object v3, LNi/b;->TYPE_PARAMETER_BOUNDS:LNi/b;

    .line 8
    .line 9
    sget-object v4, LNi/b;->TYPE_USE:LNi/b;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [LNi/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, LNi/r;->a:Ljava/util/List;

    .line 20
    .line 21
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    sput-object v1, LNi/r;->b:Ljava/util/List;

    .line 26
    .line 27
    sget-object v2, LNi/C;->a:Ldj/c;

    .line 28
    .line 29
    new-instance v3, LNi/q;

    .line 30
    .line 31
    new-instance v4, LVi/l;

    .line 32
    .line 33
    sget-object v5, LVi/k;->NOT_NULL:LVi/k;

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    invoke-direct {v4, v5, v6}, LVi/l;-><init>(LVi/k;Z)V

    .line 37
    .line 38
    .line 39
    check-cast v0, Ljava/util/Collection;

    .line 40
    .line 41
    invoke-direct {v3, v4, v0, v6}, LNi/q;-><init>(LVi/l;Ljava/util/Collection;Z)V

    .line 42
    .line 43
    .line 44
    new-instance v4, Lkotlin/Pair;

    .line 45
    .line 46
    invoke-direct {v4, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    sget-object v2, LNi/C;->b:Ldj/c;

    .line 50
    .line 51
    new-instance v3, LNi/q;

    .line 52
    .line 53
    new-instance v7, LVi/l;

    .line 54
    .line 55
    invoke-direct {v7, v5, v6}, LVi/l;-><init>(LVi/k;Z)V

    .line 56
    .line 57
    .line 58
    invoke-direct {v3, v7, v0, v6}, LNi/q;-><init>(LVi/l;Ljava/util/Collection;Z)V

    .line 59
    .line 60
    .line 61
    new-instance v7, Lkotlin/Pair;

    .line 62
    .line 63
    invoke-direct {v7, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    sget-object v2, LNi/C;->c:Ldj/c;

    .line 67
    .line 68
    new-instance v3, LNi/q;

    .line 69
    .line 70
    new-instance v8, LVi/l;

    .line 71
    .line 72
    sget-object v9, LVi/k;->FORCE_FLEXIBILITY:LVi/k;

    .line 73
    .line 74
    invoke-direct {v8, v9, v6}, LVi/l;-><init>(LVi/k;Z)V

    .line 75
    .line 76
    .line 77
    invoke-direct {v3, v8, v0}, LNi/q;-><init>(LVi/l;Ljava/util/Collection;)V

    .line 78
    .line 79
    .line 80
    new-instance v0, Lkotlin/Pair;

    .line 81
    .line 82
    invoke-direct {v0, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    filled-new-array {v4, v7, v0}, [Lkotlin/Pair;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    sput-object v0, LNi/r;->c:Ljava/lang/Object;

    .line 94
    .line 95
    sget-object v2, LNi/C;->h:Ldj/c;

    .line 96
    .line 97
    new-instance v3, LNi/q;

    .line 98
    .line 99
    new-instance v4, LVi/l;

    .line 100
    .line 101
    invoke-direct {v4, v5, v6}, LVi/l;-><init>(LVi/k;Z)V

    .line 102
    .line 103
    .line 104
    check-cast v1, Ljava/util/Collection;

    .line 105
    .line 106
    invoke-direct {v3, v4, v1}, LNi/q;-><init>(LVi/l;Ljava/util/Collection;)V

    .line 107
    .line 108
    .line 109
    new-instance v4, Lkotlin/Pair;

    .line 110
    .line 111
    invoke-direct {v4, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    sget-object v2, LNi/C;->i:Ldj/c;

    .line 115
    .line 116
    new-instance v3, LNi/q;

    .line 117
    .line 118
    new-instance v5, LVi/l;

    .line 119
    .line 120
    sget-object v7, LVi/k;->NULLABLE:LVi/k;

    .line 121
    .line 122
    invoke-direct {v5, v7, v6}, LVi/l;-><init>(LVi/k;Z)V

    .line 123
    .line 124
    .line 125
    invoke-direct {v3, v5, v1}, LNi/q;-><init>(LVi/l;Ljava/util/Collection;)V

    .line 126
    .line 127
    .line 128
    new-instance v1, Lkotlin/Pair;

    .line 129
    .line 130
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    filled-new-array {v4, v1}, [Lkotlin/Pair;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-static {v1}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    sput-object v1, LNi/r;->d:Ljava/lang/Object;

    .line 142
    .line 143
    invoke-static {v0, v1}, Lbi/H;->v(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    sput-object v0, LNi/r;->e:Ljava/util/LinkedHashMap;

    .line 148
    .line 149
    return-void
.end method
