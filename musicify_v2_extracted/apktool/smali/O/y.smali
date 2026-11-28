.class public final synthetic LO/y;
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
    iput p4, p0, LO/y;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LO/y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LO/y;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LO/y;->d:Ljava/lang/Object;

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
    .locals 9

    .line 1
    iget v0, p0, LO/y;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO/y;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/lang/String;

    .line 9
    .line 10
    iget-object v1, p0, LO/y;->d:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lcom/apple/android/music/mli/MLIViewModel;

    .line 13
    .line 14
    iget-object p0, p0, LO/y;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    invoke-static {p0, v0, v1}, Lcom/apple/android/music/mli/MLIViewModel;->a(Ljava/lang/ref/WeakReference;Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel;)Lkotlin/Unit;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_0
    iget-object v0, p0, LO/y;->b:Ljava/lang/Object;

    .line 24
    .line 25
    move-object v1, v0

    .line 26
    check-cast v1, LO/w;

    .line 27
    .line 28
    iget-object v0, v1, LO/w;->V:LO/s;

    .line 29
    .line 30
    :goto_0
    iget-object v2, v0, LO/s;->a:LB0/c;

    .line 31
    .line 32
    iget v3, v2, LB0/c;->c:I

    .line 33
    .line 34
    const/4 v8, 0x1

    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    if-eqz v3, :cond_1

    .line 38
    .line 39
    add-int/lit8 v3, v3, -0x1

    .line 40
    .line 41
    iget-object v2, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 42
    .line 43
    aget-object v2, v2, v3

    .line 44
    .line 45
    check-cast v2, LO/w$a;

    .line 46
    .line 47
    iget-object v2, v2, LO/w$a;->a:LY/h$a$a;

    .line 48
    .line 49
    invoke-virtual {v2}, LY/h$a$a;->invoke()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, LU0/d;

    .line 54
    .line 55
    if-nez v2, :cond_0

    .line 56
    .line 57
    move v2, v8

    .line 58
    goto :goto_1

    .line 59
    :cond_0
    const-wide/16 v3, 0x0

    .line 60
    .line 61
    const-wide/16 v5, 0x0

    .line 62
    .line 63
    const/4 v7, 0x3

    .line 64
    invoke-static/range {v1 .. v7}, LO/w;->s2(LO/w;LU0/d;JJI)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    :goto_1
    if-eqz v2, :cond_2

    .line 69
    .line 70
    iget-object v2, v0, LO/s;->a:LB0/c;

    .line 71
    .line 72
    iget v3, v2, LB0/c;->c:I

    .line 73
    .line 74
    sub-int/2addr v3, v8

    .line 75
    invoke-virtual {v2, v3}, LB0/c;->t(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, LO/w$a;

    .line 80
    .line 81
    iget-object v2, v2, LO/w$a;->b:LNj/l;

    .line 82
    .line 83
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    invoke-virtual {v2, v3}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 90
    .line 91
    const-string v0, "MutableVector is empty."

    .line 92
    .line 93
    invoke-direct {p0, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p0

    .line 97
    :cond_2
    iget-boolean v0, v1, LO/w;->W:Z

    .line 98
    .line 99
    if-eqz v0, :cond_4

    .line 100
    .line 101
    iget-object v0, v1, LO/w;->U:LF7/m;

    .line 102
    .line 103
    invoke-virtual {v0}, LF7/m;->invoke()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    move-object v2, v0

    .line 108
    check-cast v2, LU0/d;

    .line 109
    .line 110
    const/4 v0, 0x0

    .line 111
    if-eqz v2, :cond_3

    .line 112
    .line 113
    const-wide/16 v3, 0x0

    .line 114
    .line 115
    const-wide/16 v5, 0x0

    .line 116
    .line 117
    const/4 v7, 0x3

    .line 118
    invoke-static/range {v1 .. v7}, LO/w;->s2(LO/w;LU0/d;JJI)Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    if-ne v2, v8, :cond_3

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_3
    move v8, v0

    .line 126
    :goto_2
    if-eqz v8, :cond_4

    .line 127
    .line 128
    iput-boolean v0, v1, LO/w;->W:Z

    .line 129
    .line 130
    :cond_4
    const-wide/16 v2, 0x0

    .line 131
    .line 132
    iget-object v0, p0, LO/y;->d:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v0, LO/t;

    .line 135
    .line 136
    invoke-static {v1, v0, v2, v3}, LO/w;->r2(LO/w;LO/t;J)F

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    iget-object p0, p0, LO/y;->c:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast p0, LO/B1;

    .line 143
    .line 144
    iput v0, p0, LO/B1;->e:F

    .line 145
    .line 146
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    .line 148
    return-object p0

    .line 149
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
