.class public final synthetic LK/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LK/x;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/x;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LK/x;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, LK/x;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lx0/F;

    .line 7
    .line 8
    iget-object v1, p0, LK/x;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lw0/i6;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v0, v1, v2}, Lx0/F;-><init>(Lw0/i6;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x3

    .line 17
    iget-object p0, p0, LK/x;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, LNj/G;

    .line 20
    .line 21
    invoke-static {p0, v2, v2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 22
    .line 23
    .line 24
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_0
    iget-object v0, p0, LK/x;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, LN8/d;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object p0, p0, LK/x;->c:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, p0}, LN8/d;->j(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_1
    iget-object v0, p0, LK/x;->b:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Lg0/b;

    .line 46
    .line 47
    iget-object v1, v0, Lg0/b;->g:LY9/i;

    .line 48
    .line 49
    new-instance v2, LSb/G2;

    .line 50
    .line 51
    iget-object p0, p0, LK/x;->c:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p0, Li0/h;

    .line 54
    .line 55
    const/4 v3, 0x3

    .line 56
    invoke-direct {v2, v0, v3, p0}, LSb/G2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    new-instance p0, Lkotlin/jvm/internal/F;

    .line 60
    .line 61
    invoke-direct {p0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 62
    .line 63
    .line 64
    new-instance v3, LL1/i;

    .line 65
    .line 66
    const/4 v4, 0x4

    .line 67
    invoke-direct {v3, p0, v4, v2}, LL1/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object v0, v0, Lg0/b;->e:LM0/t;

    .line 71
    .line 72
    const-string v2, "positioner"

    .line 73
    .line 74
    invoke-virtual {v0, v2, v1, v3}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 75
    .line 76
    .line 77
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 78
    .line 79
    if-eqz p0, :cond_1

    .line 80
    .line 81
    check-cast p0, LU0/d;

    .line 82
    .line 83
    return-object p0

    .line 84
    :cond_1
    const-string p0, "result"

    .line 85
    .line 86
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const/4 p0, 0x0

    .line 90
    throw p0

    .line 91
    :pswitch_2
    iget-object v0, p0, LK/x;->c:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v0, Lz0/t0;

    .line 94
    .line 95
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Ljava/lang/String;

    .line 100
    .line 101
    iget-object p0, p0, LK/x;->b:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast p0, Loi/l;

    .line 104
    .line 105
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    return-object p0

    .line 111
    :pswitch_3
    iget-object v0, p0, LK/x;->b:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, LY9/f;

    .line 114
    .line 115
    iget-object v1, v0, LY9/f;->a:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v0, v0, LY9/f;->c:Ljava/util/AbstractSet;

    .line 118
    .line 119
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    if-eqz v1, :cond_2

    .line 128
    .line 129
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 134
    .line 135
    iget-object v2, p0, LK/x;->c:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v2, Loi/l;

    .line 138
    .line 139
    invoke-interface {v2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 144
    .line 145
    return-object p0

    .line 146
    :pswitch_4
    iget-object v0, p0, LK/x;->b:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v0, LK/y;

    .line 149
    .line 150
    iget-object v1, v0, LK/y;->T:LV0/f0;

    .line 151
    .line 152
    iget-object p0, p0, LK/x;->c:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast p0, Lo1/H;

    .line 155
    .line 156
    iget-object v2, p0, Lo1/H;->a:LX0/a;

    .line 157
    .line 158
    invoke-interface {v2}, LX0/e;->c()J

    .line 159
    .line 160
    .line 161
    move-result-wide v2

    .line 162
    invoke-virtual {p0}, Lo1/H;->getLayoutDirection()LO1/n;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    invoke-interface {v1, v2, v3, v4, p0}, LV0/f0;->a(JLO1/n;LO1/c;)LV0/U;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    iput-object p0, v0, LK/y;->Y:LV0/U;

    .line 171
    .line 172
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    return-object p0

    .line 175
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
