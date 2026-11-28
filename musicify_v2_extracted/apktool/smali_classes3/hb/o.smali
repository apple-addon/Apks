.class public final synthetic Lhb/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/songcredits2/viewmodel/a;

.field public final synthetic b:Loi/a;

.field public final synthetic c:Loi/a;

.field public final synthetic d:Loi/p;

.field public final synthetic e:Loi/p;

.field public final synthetic f:LN8/d;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/songcredits2/viewmodel/a;Loi/a;Loi/a;Loi/p;Loi/p;LN8/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/o;->a:Lcom/apple/android/music/songcredits2/viewmodel/a;

    .line 5
    .line 6
    iput-object p2, p0, Lhb/o;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lhb/o;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, Lhb/o;->d:Loi/p;

    .line 11
    .line 12
    iput-object p5, p0, Lhb/o;->e:Loi/p;

    .line 13
    .line 14
    iput-object p6, p0, Lhb/o;->f:LN8/d;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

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
    new-instance v0, Lhb/q$b;

    .line 9
    .line 10
    iget-object v1, p0, Lhb/o;->b:Loi/a;

    .line 11
    .line 12
    iget-object v2, p0, Lhb/o;->a:Lcom/apple/android/music/songcredits2/viewmodel/a;

    .line 13
    .line 14
    invoke-direct {v0, v2, v1}, Lhb/q$b;-><init>(Lcom/apple/android/music/songcredits2/viewmodel/a;Loi/a;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, LH0/h;

    .line 18
    .line 19
    const v3, 0x3ac04d5b

    .line 20
    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    invoke-direct {v1, v3, v0, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    const/4 v3, 0x3

    .line 28
    invoke-static {p1, v0, v1, v3}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 29
    .line 30
    .line 31
    check-cast v2, Lcom/apple/android/music/songcredits2/viewmodel/a$c;

    .line 32
    .line 33
    iget-boolean v1, v2, Lcom/apple/android/music/songcredits2/viewmodel/a$c;->b:Z

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    new-instance v1, Lhb/q$c;

    .line 38
    .line 39
    iget-object v5, p0, Lhb/o;->c:Loi/a;

    .line 40
    .line 41
    invoke-direct {v1, v5}, Lhb/q$c;-><init>(Loi/a;)V

    .line 42
    .line 43
    .line 44
    new-instance v5, LH0/h;

    .line 45
    .line 46
    const v6, -0x380f4b20    # -123241.75f

    .line 47
    .line 48
    .line 49
    invoke-direct {v5, v6, v1, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1, v0, v5, v3}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 53
    .line 54
    .line 55
    :cond_0
    iget-object v1, v2, Lcom/apple/android/music/songcredits2/viewmodel/a$c;->c:Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const/4 v2, 0x0

    .line 62
    move v11, v2

    .line 63
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_4

    .line 68
    .line 69
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    add-int/lit8 v12, v11, 0x1

    .line 74
    .line 75
    if-ltz v11, :cond_3

    .line 76
    .line 77
    move-object v6, v2

    .line 78
    check-cast v6, Lib/c;

    .line 79
    .line 80
    iget-object v7, v6, Lib/c;->c:Ljava/util/ArrayList;

    .line 81
    .line 82
    if-eqz v7, :cond_2

    .line 83
    .line 84
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_1

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_1
    new-instance v5, Lhb/q$d;

    .line 92
    .line 93
    iget-object v9, p0, Lhb/o;->e:Loi/p;

    .line 94
    .line 95
    iget-object v10, p0, Lhb/o;->f:LN8/d;

    .line 96
    .line 97
    iget-object v8, p0, Lhb/o;->d:Loi/p;

    .line 98
    .line 99
    invoke-direct/range {v5 .. v11}, Lhb/q$d;-><init>(Lib/c;Ljava/util/ArrayList;Loi/p;Loi/p;LN8/d;I)V

    .line 100
    .line 101
    .line 102
    new-instance v2, LH0/h;

    .line 103
    .line 104
    const v6, -0x7d49dca3

    .line 105
    .line 106
    .line 107
    invoke-direct {v2, v6, v5, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 108
    .line 109
    .line 110
    invoke-static {p1, v0, v2, v3}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 111
    .line 112
    .line 113
    :cond_2
    :goto_1
    move v11, v12

    .line 114
    goto :goto_0

    .line 115
    :cond_3
    invoke-static {}, Lbi/o;->z()V

    .line 116
    .line 117
    .line 118
    throw v0

    .line 119
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 120
    .line 121
    return-object p0
.end method
