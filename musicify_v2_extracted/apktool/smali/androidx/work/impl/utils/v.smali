.class public final synthetic Landroidx/work/impl/utils/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Landroidx/work/impl/utils/v;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/work/impl/utils/v;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/work/impl/utils/v;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Landroidx/work/impl/utils/v;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Landroidx/work/impl/utils/v;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/work/impl/utils/v;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lkotlin/jvm/internal/E;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/work/impl/utils/v;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lm0/q;

    .line 13
    .line 14
    iget-object p0, p0, Landroidx/work/impl/utils/v;->d:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lkotlin/jvm/internal/E;

    .line 17
    .line 18
    invoke-static {v0, p0, v1}, Lm0/q;->h(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_0
    iget-object v0, p0, Landroidx/work/impl/utils/v;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Loi/l;

    .line 27
    .line 28
    iget-object v1, p0, Landroidx/work/impl/utils/v;->c:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Lj8/C;

    .line 31
    .line 32
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Landroidx/work/impl/utils/v;->d:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p0, Loi/l;

    .line 38
    .line 39
    invoke-interface {p0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_1
    iget-object v0, p0, Landroidx/work/impl/utils/v;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Landroidx/work/impl/utils/w;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Landroidx/work/impl/utils/v;->c:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v1, Ljava/util/UUID;

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    iget-object p0, p0, Landroidx/work/impl/utils/v;->d:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p0, Landroidx/work/b;

    .line 70
    .line 71
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    iget-object v0, v0, Landroidx/work/impl/utils/w;->a:Landroidx/work/impl/WorkDatabase;

    .line 78
    .line 79
    invoke-virtual {v0}, Landroidx/room/w;->beginTransaction()V

    .line 80
    .line 81
    .line 82
    :try_start_0
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-interface {v1, v2}, LU5/A;->i(Ljava/lang/String;)LU5/z;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-eqz v1, :cond_1

    .line 91
    .line 92
    iget-object v1, v1, LU5/z;->b:LM5/C$b;

    .line 93
    .line 94
    sget-object v3, LM5/C$b;->RUNNING:LM5/C$b;

    .line 95
    .line 96
    if-ne v1, v3, :cond_0

    .line 97
    .line 98
    new-instance v1, LU5/v;

    .line 99
    .line 100
    invoke-direct {v1, v2, p0}, LU5/v;-><init>(Ljava/lang/String;Landroidx/work/b;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->f()LU5/w;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-interface {p0, v1}, LU5/w;->c(LU5/v;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :catchall_0
    move-exception p0

    .line 112
    goto :goto_1

    .line 113
    :cond_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    :goto_0
    invoke-virtual {v0}, Landroidx/room/w;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0}, Landroidx/room/w;->endTransaction()V

    .line 124
    .line 125
    .line 126
    const/4 p0, 0x0

    .line 127
    return-object p0

    .line 128
    :cond_1
    :try_start_1
    const-string p0, "Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result."

    .line 129
    .line 130
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 131
    .line 132
    invoke-direct {v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 136
    :goto_1
    :try_start_2
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 144
    :catchall_1
    move-exception p0

    .line 145
    invoke-virtual {v0}, Landroidx/room/w;->endTransaction()V

    .line 146
    .line 147
    .line 148
    throw p0

    .line 149
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
