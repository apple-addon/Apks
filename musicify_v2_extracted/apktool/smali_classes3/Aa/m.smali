.class public final synthetic LAa/m;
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
    iput p2, p0, LAa/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LAa/m;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LAa/m;->c:Ljava/lang/Object;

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
    .locals 6

    .line 1
    iget-object v0, p0, LAa/m;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LAa/m;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LAa/m;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, LOa/d;

    .line 11
    .line 12
    const-string p0, "selectedSort"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v1, Loi/l;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    check-cast v0, Loi/a;

    .line 23
    .line 24
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_0
    check-cast p1, Lc3/b$a;

    .line 31
    .line 32
    sget p0, Landroidx/glance/appwidget/a;->b:I

    .line 33
    .line 34
    invoke-static {}, Lc3/b$g;->w()Lc3/b$g$a;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast v1, Landroidx/glance/appwidget/a;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 49
    .line 50
    .line 51
    iget-object v2, p0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 52
    .line 53
    check-cast v2, Lc3/b$g;

    .line 54
    .line 55
    invoke-static {v2, v1}, Lc3/b$g;->r(Lc3/b$g;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    check-cast v0, [I

    .line 59
    .line 60
    invoke-static {v0}, Lbi/n;->k0([I)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Ljava/lang/Iterable;

    .line 65
    .line 66
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 70
    .line 71
    check-cast v1, Lc3/b$g;

    .line 72
    .line 73
    invoke-static {v1, v0}, Lc3/b$g;->s(Lc3/b$g;Ljava/lang/Iterable;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->c()Landroidx/glance/appwidget/protobuf/x;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Lc3/b$g;

    .line 81
    .line 82
    invoke-virtual {p1}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 83
    .line 84
    .line 85
    iget-object p1, p1, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 86
    .line 87
    check-cast p1, Lc3/b;

    .line 88
    .line 89
    invoke-static {p1, p0}, Lc3/b;->r(Lc3/b;Lc3/b$g;)V

    .line 90
    .line 91
    .line 92
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object p0

    .line 95
    :pswitch_1
    check-cast p1, LV0/M;

    .line 96
    .line 97
    const-string p0, "$this$graphicsLayer"

    .line 98
    .line 99
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    check-cast v1, LV0/n;

    .line 103
    .line 104
    invoke-interface {p1, v1}, LV0/M;->L(LV0/b0;)V

    .line 105
    .line 106
    .line 107
    check-cast v0, LTa/k0;

    .line 108
    .line 109
    iget-object p0, v0, LTa/k0;->a:LTa/b$d;

    .line 110
    .line 111
    invoke-virtual {p0}, LTa/b;->b()Lkotlin/Pair;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {p0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    check-cast p0, Ljava/lang/Number;

    .line 120
    .line 121
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    invoke-interface {p1, p0}, LV0/M;->r(F)V

    .line 126
    .line 127
    .line 128
    const/4 p0, 0x1

    .line 129
    invoke-interface {p1, p0}, LV0/M;->P(I)V

    .line 130
    .line 131
    .line 132
    const/4 p0, 0x0

    .line 133
    invoke-interface {p1, p0}, LV0/M;->v0(Z)V

    .line 134
    .line 135
    .line 136
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 137
    .line 138
    return-object p0

    .line 139
    :pswitch_2
    check-cast p1, Ljava/lang/Throwable;

    .line 140
    .line 141
    check-cast v1, LOj/d;

    .line 142
    .line 143
    iget-object p0, v1, LOj/d;->b:Landroid/os/Handler;

    .line 144
    .line 145
    check-cast v0, LJ4/w;

    .line 146
    .line 147
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 148
    .line 149
    .line 150
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 151
    .line 152
    return-object p0

    .line 153
    :pswitch_3
    check-cast p1, LV/M;

    .line 154
    .line 155
    const-string p0, "$this$StackedGridScreen"

    .line 156
    .line 157
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    check-cast v0, Lcom/apple/android/music/room2/b$c;

    .line 161
    .line 162
    iget-object p0, v0, Lcom/apple/android/music/room2/b$c;->a:Ljava/lang/String;

    .line 163
    .line 164
    move-object v0, v1

    .line 165
    check-cast v0, Lcom/apple/android/music/room2/PathRoomFragment;

    .line 166
    .line 167
    if-nez p0, :cond_0

    .line 168
    .line 169
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    if-eqz p0, :cond_1

    .line 174
    .line 175
    const-string v1, "intent_key_action_bar_title"

    .line 176
    .line 177
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    :cond_0
    :goto_0
    move-object v2, p0

    .line 182
    goto :goto_1

    .line 183
    :cond_1
    const/4 p0, 0x0

    .line 184
    goto :goto_0

    .line 185
    :goto_1
    const/4 v4, 0x2

    .line 186
    const/4 v5, 0x0

    .line 187
    const/4 v3, 0x0

    .line 188
    move-object v1, p1

    .line 189
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/room2/PathRoomFragment;->headers$default(Lcom/apple/android/music/room2/PathRoomFragment;LV/M;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 193
    .line 194
    return-object p0

    .line 195
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
