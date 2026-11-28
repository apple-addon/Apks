.class public final synthetic LAa/l;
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
    iput p2, p0, LAa/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LAa/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LAa/l;->c:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget-object v0, p0, LAa/l;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LAa/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LAa/l;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Ljava/lang/Integer;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    check-cast v1, Loi/l;

    .line 16
    .line 17
    invoke-interface {v1, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    check-cast v0, Loi/a;

    .line 21
    .line 22
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_0
    check-cast p1, Lc3/b$a;

    .line 29
    .line 30
    sget p0, Landroidx/glance/appwidget/a;->b:I

    .line 31
    .line 32
    invoke-static {}, Lc3/b$b;->w()Lc3/b$b$a;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast v1, Landroidx/glance/appwidget/a;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 50
    .line 51
    check-cast v2, Lc3/b$b;

    .line 52
    .line 53
    invoke-static {v2, v1}, Lc3/b$b;->r(Lc3/b$b;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    check-cast v0, [I

    .line 57
    .line 58
    invoke-static {v0}, Lbi/n;->k0([I)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Ljava/lang/Iterable;

    .line 63
    .line 64
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 65
    .line 66
    .line 67
    iget-object v1, p0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 68
    .line 69
    check-cast v1, Lc3/b$b;

    .line 70
    .line 71
    invoke-static {v1, v0}, Lc3/b$b;->s(Lc3/b$b;Ljava/lang/Iterable;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->c()Landroidx/glance/appwidget/protobuf/x;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    check-cast p0, Lc3/b$b;

    .line 79
    .line 80
    invoke-virtual {p1}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 81
    .line 82
    .line 83
    iget-object p1, p1, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 84
    .line 85
    check-cast p1, Lc3/b;

    .line 86
    .line 87
    invoke-static {p1, p0}, Lc3/b;->t(Lc3/b;Lc3/b$b;)V

    .line 88
    .line 89
    .line 90
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0

    .line 93
    :pswitch_1
    check-cast p1, LX0/g;

    .line 94
    .line 95
    const-string p0, "$this$colorBlob"

    .line 96
    .line 97
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    check-cast v1, Lkotlin/Pair;

    .line 101
    .line 102
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    check-cast p0, Ljava/lang/Number;

    .line 107
    .line 108
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    const/high16 v2, -0x41800000    # -0.25f

    .line 113
    .line 114
    mul-float/2addr p0, v2

    .line 115
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Ljava/lang/Number;

    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    check-cast v0, LTa/f;

    .line 126
    .line 127
    iget-object v2, v0, LTa/f;->c:LTa/b;

    .line 128
    .line 129
    invoke-virtual {v2}, LTa/b;->b()Lkotlin/Pair;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    invoke-virtual {v2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    check-cast v2, Ljava/lang/Number;

    .line 138
    .line 139
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    neg-float v2, v2

    .line 144
    mul-float/2addr v1, v2

    .line 145
    add-float/2addr v1, p0

    .line 146
    const/4 p0, 0x0

    .line 147
    invoke-interface {p1, p0, v1}, LX0/g;->a(FF)V

    .line 148
    .line 149
    .line 150
    iget-object p0, v0, LTa/f;->b:LTa/b;

    .line 151
    .line 152
    invoke-virtual {p0}, LTa/b;->b()Lkotlin/Pair;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    check-cast v0, Ljava/lang/Number;

    .line 161
    .line 162
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    const v1, 0x3e028f5c    # 0.1275f

    .line 167
    .line 168
    .line 169
    mul-float/2addr v0, v1

    .line 170
    invoke-virtual {p0}, LTa/b;->b()Lkotlin/Pair;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    invoke-virtual {p0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    check-cast p0, Ljava/lang/Number;

    .line 179
    .line 180
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 181
    .line 182
    .line 183
    move-result p0

    .line 184
    const v1, 0x3eb33333    # 0.35f

    .line 185
    .line 186
    .line 187
    mul-float/2addr p0, v1

    .line 188
    invoke-interface {p1}, LX0/g;->t()J

    .line 189
    .line 190
    .line 191
    move-result-wide v1

    .line 192
    invoke-interface {p1, v0, p0, v1, v2}, LX0/g;->b(FFJ)V

    .line 193
    .line 194
    .line 195
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 196
    .line 197
    return-object p0

    .line 198
    :pswitch_2
    check-cast p1, LV/M;

    .line 199
    .line 200
    const-string p0, "$this$StackedGridScreen"

    .line 201
    .line 202
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    check-cast v0, Lcom/apple/android/music/room2/b$c;

    .line 206
    .line 207
    iget-object p0, v0, Lcom/apple/android/music/room2/b$c;->b:Ljava/lang/String;

    .line 208
    .line 209
    check-cast v1, Lcom/apple/android/music/room2/PathRoomFragment;

    .line 210
    .line 211
    iget-object v0, v0, Lcom/apple/android/music/room2/b$c;->c:Ljava/lang/String;

    .line 212
    .line 213
    invoke-virtual {v1, p1, p0, v0}, Lcom/apple/android/music/room2/PathRoomFragment;->headers(LV/M;Ljava/lang/String;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 217
    .line 218
    return-object p0

    .line 219
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
