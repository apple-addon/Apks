.class public final synthetic Landroidx/navigation/fragment/f;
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
.method public synthetic constructor <init>(LO4/s;LO4/w$a;Landroidx/navigation/fragment/FragmentNavigator;Landroidx/fragment/app/o;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    iput p1, p0, Landroidx/navigation/fragment/f;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Landroidx/navigation/fragment/f;->b:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/navigation/fragment/f;->c:Ljava/lang/Object;

    iput-object p4, p0, Landroidx/navigation/fragment/f;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Landroidx/navigation/fragment/f;->a:I

    iput-object p1, p0, Landroidx/navigation/fragment/f;->b:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/navigation/fragment/f;->c:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/navigation/fragment/f;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Landroidx/navigation/fragment/f;->a:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Landroidx/navigation/fragment/f;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lcom/apple/android/music/concerts/l;

    .line 11
    .line 12
    check-cast v1, Lcom/apple/android/music/concerts/l$c;

    .line 13
    .line 14
    iget-object v2, v1, Lcom/apple/android/music/concerts/l$c;->a:Ljava/lang/String;

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    iget-object v2, v1, Lcom/apple/android/music/concerts/l$c;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    :cond_0
    move-object v4, v2

    .line 25
    iget-object v2, v1, Lcom/apple/android/music/concerts/l$c;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v8

    .line 31
    iget-object v6, v1, Lcom/apple/android/music/concerts/l$c;->c:Ljava/time/LocalDateTime;

    .line 32
    .line 33
    iget-object v7, v1, Lcom/apple/android/music/concerts/l$c;->d:Ljava/time/ZoneId;

    .line 34
    .line 35
    iget-object v5, v1, Lcom/apple/android/music/concerts/l$c;->b:Ljava/time/LocalDateTime;

    .line 36
    .line 37
    iget-object v1, v0, Landroidx/navigation/fragment/f;->b:Ljava/lang/Object;

    .line 38
    .line 39
    move-object v3, v1

    .line 40
    check-cast v3, Loi/s;

    .line 41
    .line 42
    invoke-interface/range {v3 .. v8}, Loi/s;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    sget-object v10, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 46
    .line 47
    sget-object v11, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 48
    .line 49
    iget-object v0, v0, Landroidx/navigation/fragment/f;->d:Ljava/lang/Object;

    .line 50
    .line 51
    move-object v9, v0

    .line 52
    check-cast v9, LN8/q;

    .line 53
    .line 54
    const/16 v17, 0x0

    .line 55
    .line 56
    const/16 v18, 0x0

    .line 57
    .line 58
    const-string v12, "ConcertDate"

    .line 59
    .line 60
    const/4 v13, 0x0

    .line 61
    const/4 v14, 0x0

    .line 62
    const/4 v15, 0x0

    .line 63
    const/16 v16, 0x0

    .line 64
    .line 65
    const/16 v19, 0x3f0

    .line 66
    .line 67
    invoke-static/range {v9 .. v19}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 68
    .line 69
    .line 70
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    .line 72
    return-object v0

    .line 73
    :pswitch_0
    new-instance v1, Lcom/apple/android/music/player2/v$c;

    .line 74
    .line 75
    iget-object v2, v0, Landroidx/navigation/fragment/f;->c:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v2, Lw0/n4;

    .line 78
    .line 79
    const/4 v3, 0x0

    .line 80
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/player2/v$c;-><init>(Lw0/n4;Lkotlin/coroutines/Continuation;)V

    .line 81
    .line 82
    .line 83
    const/4 v4, 0x3

    .line 84
    iget-object v5, v0, Landroidx/navigation/fragment/f;->b:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v5, LNj/G;

    .line 87
    .line 88
    invoke-static {v5, v3, v3, v1, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    new-instance v3, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;

    .line 93
    .line 94
    iget-object v0, v0, Landroidx/navigation/fragment/f;->d:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 97
    .line 98
    const/4 v4, 0x2

    .line 99
    invoke-direct {v3, v2, v4, v0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v3}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    return-object v0

    .line 107
    :pswitch_1
    iget-object v1, v0, Landroidx/navigation/fragment/f;->b:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v1, LO4/w$a;

    .line 110
    .line 111
    iget-object v2, v1, LO4/U;->f:LQj/l0;

    .line 112
    .line 113
    iget-object v2, v2, LQj/l0;->a:LQj/j0;

    .line 114
    .line 115
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    check-cast v2, Ljava/lang/Iterable;

    .line 120
    .line 121
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    if-eqz v3, :cond_2

    .line 130
    .line 131
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    check-cast v3, LO4/s;

    .line 136
    .line 137
    iget-object v4, v0, Landroidx/navigation/fragment/f;->c:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v4, Landroidx/navigation/fragment/FragmentNavigator;

    .line 140
    .line 141
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    invoke-static {}, Landroidx/navigation/fragment/FragmentNavigator;->n()Z

    .line 145
    .line 146
    .line 147
    move-result v4

    .line 148
    if-eqz v4, :cond_1

    .line 149
    .line 150
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    iget-object v4, v0, Landroidx/navigation/fragment/f;->d:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v4, Landroidx/fragment/app/o;

    .line 156
    .line 157
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    :cond_1
    invoke-virtual {v1, v3}, LO4/w$a;->b(LO4/s;)V

    .line 161
    .line 162
    .line 163
    goto :goto_0

    .line 164
    :cond_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 165
    .line 166
    return-object v0

    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
