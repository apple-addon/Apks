.class public final synthetic Lcb/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lz0/D1;

.field public final synthetic d:Loi/l;


# direct methods
.method public synthetic constructor <init>(ZLjava/util/List;Lz0/D1;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcb/E;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcb/E;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/E;->c:Lz0/D1;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/E;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, LU/E;

    .line 2
    .line 3
    const-string v0, "$this$LazyColumn"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p0, Lcb/E;->a:Z

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcb/c;->a:LH0/h;

    .line 14
    .line 15
    const/4 v2, 0x3

    .line 16
    invoke-static {p1, v1, v0, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcb/E;->b:Ljava/util/List;

    .line 20
    .line 21
    move-object v2, v0

    .line 22
    check-cast v2, Ljava/lang/Iterable;

    .line 23
    .line 24
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const/4 v3, 0x0

    .line 29
    move v4, v3

    .line 30
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_6

    .line 35
    .line 36
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    add-int/lit8 v6, v4, 0x1

    .line 41
    .line 42
    if-ltz v4, :cond_5

    .line 43
    .line 44
    check-cast v5, Lab/a;

    .line 45
    .line 46
    add-int/lit8 v4, v4, -0x1

    .line 47
    .line 48
    invoke-static {v4, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Lab/a;

    .line 53
    .line 54
    invoke-static {v6, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    check-cast v7, Lab/a;

    .line 59
    .line 60
    instance-of v4, v4, Lab/a$b;

    .line 61
    .line 62
    const/4 v8, 0x1

    .line 63
    if-eqz v7, :cond_2

    .line 64
    .line 65
    instance-of v7, v7, Lab/a$b;

    .line 66
    .line 67
    if-eqz v7, :cond_1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    move v7, v3

    .line 71
    goto :goto_2

    .line 72
    :cond_2
    :goto_1
    move v7, v8

    .line 73
    :goto_2
    instance-of v9, v5, Lab/a$b;

    .line 74
    .line 75
    if-eqz v9, :cond_3

    .line 76
    .line 77
    move-object v4, v5

    .line 78
    check-cast v4, Lab/a$b;

    .line 79
    .line 80
    iget-object v4, v4, Lab/a$b;->a:Ljava/lang/String;

    .line 81
    .line 82
    const-string v7, "header_"

    .line 83
    .line 84
    invoke-static {v7, v4}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    new-instance v7, Lcb/L$a;

    .line 89
    .line 90
    iget-object v9, p0, Lcb/E;->c:Lz0/D1;

    .line 91
    .line 92
    check-cast v5, Lab/a$b;

    .line 93
    .line 94
    invoke-direct {v7, v5, v9}, Lcb/L$a;-><init>(Lab/a$b;Lz0/D1;)V

    .line 95
    .line 96
    .line 97
    new-instance v5, LH0/h;

    .line 98
    .line 99
    const v9, 0x5d73124a

    .line 100
    .line 101
    .line 102
    invoke-direct {v5, v9, v7, v8}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 103
    .line 104
    .line 105
    invoke-interface {p1, v4, v5}, LU/E;->e(Ljava/lang/String;LH0/h;)V

    .line 106
    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_3
    instance-of v9, v5, Lab/a$a;

    .line 110
    .line 111
    if-eqz v9, :cond_4

    .line 112
    .line 113
    move-object v9, v5

    .line 114
    check-cast v9, Lab/a$a;

    .line 115
    .line 116
    iget-object v9, v9, Lab/a$a;->a:Ljava/lang/String;

    .line 117
    .line 118
    new-instance v10, Lcb/L$b;

    .line 119
    .line 120
    iget-object v11, p0, Lcb/E;->d:Loi/l;

    .line 121
    .line 122
    check-cast v5, Lab/a$a;

    .line 123
    .line 124
    invoke-direct {v10, v5, v4, v7, v11}, Lcb/L$b;-><init>(Lab/a$a;ZZLoi/l;)V

    .line 125
    .line 126
    .line 127
    new-instance v4, LH0/h;

    .line 128
    .line 129
    const v5, -0x37c74659

    .line 130
    .line 131
    .line 132
    invoke-direct {v4, v5, v10, v8}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 133
    .line 134
    .line 135
    const/4 v5, 0x2

    .line 136
    invoke-static {p1, v9, v4, v5}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 137
    .line 138
    .line 139
    :goto_3
    move v4, v6

    .line 140
    goto :goto_0

    .line 141
    :cond_4
    new-instance p0, Lai/n;

    .line 142
    .line 143
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 144
    .line 145
    .line 146
    throw p0

    .line 147
    :cond_5
    invoke-static {}, Lbi/o;->z()V

    .line 148
    .line 149
    .line 150
    throw v1

    .line 151
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 152
    .line 153
    return-object p0
.end method
