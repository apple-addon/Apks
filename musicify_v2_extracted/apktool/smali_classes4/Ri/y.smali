.class public final LRi/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LRi/y;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LRi/y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, LRi/y;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRi/y;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lyi/y$a;

    .line 9
    .line 10
    invoke-virtual {p0}, Lyi/y$a;->a()Ljava/util/Collection;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Lyi/y$a;->n:[Lvi/l;

    .line 15
    .line 16
    const/16 v2, 0xa

    .line 17
    .line 18
    aget-object v1, v1, v2

    .line 19
    .line 20
    iget-object p0, p0, Lyi/y$a;->i:Lyi/j0$a;

    .line 21
    .line 22
    invoke-virtual {p0}, Lyi/j0$a;->invoke()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string v1, "getValue(...)"

    .line 27
    .line 28
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    check-cast p0, Ljava/util/Collection;

    .line 32
    .line 33
    check-cast p0, Ljava/lang/Iterable;

    .line 34
    .line 35
    invoke-static {p0, v0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :pswitch_0
    new-instance v0, Ljava/util/HashMap;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, LRi/y;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, LRi/z;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    sget-object v1, LRi/z;->H:[Lvi/l;

    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    aget-object v1, v1, v2

    .line 56
    .line 57
    iget-object p0, p0, LRi/z;->k:Ltj/i;

    .line 58
    .line 59
    invoke-static {p0, v1}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Ljava/util/Map;

    .line 64
    .line 65
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_4

    .line 78
    .line 79
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    check-cast v1, Ljava/util/Map$Entry;

    .line 84
    .line 85
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    check-cast v2, Ljava/lang/String;

    .line 90
    .line 91
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    check-cast v1, LWi/u;

    .line 96
    .line 97
    invoke-static {v2}, Llj/b;->c(Ljava/lang/String;)Llj/b;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-interface {v1}, LWi/u;->b()LXi/a;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    iget-object v3, v1, LXi/a;->a:LXi/a$a;

    .line 106
    .line 107
    sget-object v4, LRi/z$a;->a:[I

    .line 108
    .line 109
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    aget v3, v4, v3

    .line 114
    .line 115
    const/4 v4, 0x1

    .line 116
    if-eq v3, v4, :cond_1

    .line 117
    .line 118
    const/4 v1, 0x2

    .line 119
    if-eq v3, v1, :cond_0

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_0
    invoke-virtual {v0, v2, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_1
    iget-object v3, v1, LXi/a;->a:LXi/a$a;

    .line 127
    .line 128
    sget-object v4, LXi/a$a;->MULTIFILE_CLASS_PART:LXi/a$a;

    .line 129
    .line 130
    if-ne v3, v4, :cond_2

    .line 131
    .line 132
    iget-object v1, v1, LXi/a;->f:Ljava/lang/String;

    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_2
    const/4 v1, 0x0

    .line 136
    :goto_1
    if-nez v1, :cond_3

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_3
    invoke-static {v1}, Llj/b;->c(Ljava/lang/String;)Llj/b;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_4
    return-object v0

    .line 148
    nop

    .line 149
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
