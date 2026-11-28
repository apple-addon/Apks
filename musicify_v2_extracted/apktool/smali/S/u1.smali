.class public final synthetic LS/u1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LS/u1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LS/u1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LS/u1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, LS/u1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lmh/g;

    .line 7
    .line 8
    const-string v0, "area"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LS/u1;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lmh/k;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, LS/u1;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lmh/u;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    iget-object p1, p1, Lmh/g;->c:Lz0/z0;

    .line 27
    .line 28
    invoke-virtual {p1}, Lz0/p1;->a()F

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iget p0, p0, Lmh/u;->M:F

    .line 33
    .line 34
    cmpg-float p0, p1, p0

    .line 35
    .line 36
    if-gez p0, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 p0, 0x0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 42
    :goto_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :pswitch_0
    check-cast p1, Ljava/lang/String;

    .line 48
    .line 49
    const-string v0, "it"

    .line 50
    .line 51
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 55
    .line 56
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SUBMIT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 57
    .line 58
    const/4 v9, 0x0

    .line 59
    const/4 v10, 0x0

    .line 60
    iget-object p1, p0, LS/u1;->b:Ljava/lang/Object;

    .line 61
    .line 62
    move-object v1, p1

    .line 63
    check-cast v1, LN8/q;

    .line 64
    .line 65
    const-string v4, "Search"

    .line 66
    .line 67
    const/4 v5, 0x0

    .line 68
    const/4 v6, 0x0

    .line 69
    const/4 v7, 0x0

    .line 70
    const/4 v8, 0x0

    .line 71
    const/16 v11, 0x3f0

    .line 72
    .line 73
    invoke-static/range {v1 .. v11}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 74
    .line 75
    .line 76
    const/4 p1, 0x0

    .line 77
    iget-object p0, p0, LS/u1;->c:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p0, LT0/o;

    .line 80
    .line 81
    invoke-interface {p0, p1}, LT0/o;->x(Z)V

    .line 82
    .line 83
    .line 84
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0

    .line 87
    :pswitch_1
    check-cast p1, Lo5/a;

    .line 88
    .line 89
    iget-object v0, p0, LS/u1;->b:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;

    .line 92
    .line 93
    iget-object p0, p0, LS/u1;->c:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast p0, Ljava/util/List;

    .line 96
    .line 97
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->h(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Ljava/util/List;Lo5/a;)Lkotlin/Unit;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    :pswitch_2
    check-cast p1, Lcom/apple/android/music/model/Link;

    .line 103
    .line 104
    const-string v0, "selectedGenre"

    .line 105
    .line 106
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, LS/u1;->b:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v0, Loi/l;

    .line 112
    .line 113
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    iget-object p0, p0, LS/u1;->c:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast p0, Loi/a;

    .line 119
    .line 120
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0

    .line 126
    :pswitch_3
    check-cast p1, Lz0/S;

    .line 127
    .line 128
    iget-object p1, p0, LS/u1;->b:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast p1, LS/w1;

    .line 131
    .line 132
    iget-object p0, p0, LS/u1;->c:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast p0, Landroid/view/View;

    .line 135
    .line 136
    invoke-virtual {p1, p0}, LS/w1;->a(Landroid/view/View;)V

    .line 137
    .line 138
    .line 139
    new-instance v0, LS/v1;

    .line 140
    .line 141
    invoke-direct {v0, p1, p0}, LS/v1;-><init>(LS/w1;Landroid/view/View;)V

    .line 142
    .line 143
    .line 144
    return-object v0

    .line 145
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
