.class public final LY0/b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LY0/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LY0/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, LY0/b;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Le/b;

    .line 7
    .line 8
    const-string v0, "backEvent"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LY0/b;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Le/y;

    .line 16
    .line 17
    iget-object v0, p0, Le/y;->c:Le/t;

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    iget-object p0, p0, Le/y;->b:Lbi/l;

    .line 22
    .line 23
    invoke-virtual {p0}, Lbi/l;->d()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0, v0}, Ljava/util/AbstractList;->listIterator(I)Ljava/util/ListIterator;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    :cond_0
    invoke-interface {p0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-interface {p0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    move-object v1, v0

    .line 42
    check-cast v1, Le/t;

    .line 43
    .line 44
    iget-boolean v1, v1, Le/t;->a:Z

    .line 45
    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 v0, 0x0

    .line 50
    :goto_0
    check-cast v0, Le/t;

    .line 51
    .line 52
    :cond_2
    if-eqz v0, :cond_3

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Le/t;->c(Le/b;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0

    .line 60
    :pswitch_0
    check-cast p1, LX0/e;

    .line 61
    .line 62
    iget-object p0, p0, LY0/b;->b:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, LY0/e;

    .line 65
    .line 66
    iget-object v0, p0, LY0/e;->l:LV0/k;

    .line 67
    .line 68
    iget-boolean v1, p0, LY0/e;->n:Z

    .line 69
    .line 70
    if-eqz v1, :cond_4

    .line 71
    .line 72
    iget-boolean v1, p0, LY0/e;->w:Z

    .line 73
    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v1}, LX0/a$b;->d()J

    .line 83
    .line 84
    .line 85
    move-result-wide v2

    .line 86
    invoke-virtual {v1}, LX0/a$b;->a()LV0/x;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-interface {v4}, LV0/x;->save()V

    .line 91
    .line 92
    .line 93
    :try_start_0
    iget-object v4, v1, LX0/a$b;->a:LX0/b;

    .line 94
    .line 95
    const/4 v5, 0x1

    .line 96
    invoke-virtual {v4, v0, v5}, LX0/b;->f(LV0/k;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, p1}, LY0/e;->d(LX0/e;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    .line 101
    .line 102
    invoke-static {v1, v2, v3}, LH/a;->i(LX0/a$b;J)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :catchall_0
    move-exception p0

    .line 107
    invoke-static {v1, v2, v3}, LH/a;->i(LX0/a$b;J)V

    .line 108
    .line 109
    .line 110
    throw p0

    .line 111
    :cond_4
    invoke-virtual {p0, p1}, LY0/e;->d(LX0/e;)V

    .line 112
    .line 113
    .line 114
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    .line 116
    return-object p0

    .line 117
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
