.class public final synthetic LXb/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LXb/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LXb/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LXb/b;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LXb/b;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, LXb/b;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LV0/M;

    .line 7
    .line 8
    const-string v0, "$this$graphicsLayer"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LXb/b;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Loi/a;

    .line 16
    .line 17
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-interface {p1, v0}, LV0/M;->r(F)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, LXb/b;->c:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Loi/a;

    .line 33
    .line 34
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Ljava/lang/Number;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-interface {p1, v0}, LV0/M;->F(F)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, LXb/b;->d:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p0, Lz0/t0;

    .line 50
    .line 51
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, LV0/b0;

    .line 56
    .line 57
    invoke-interface {p1, p0}, LV0/M;->L(LV0/b0;)V

    .line 58
    .line 59
    .line 60
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0

    .line 63
    :pswitch_0
    iget-object v0, p0, LXb/b;->d:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;

    .line 66
    .line 67
    check-cast p1, Lo5/a;

    .line 68
    .line 69
    iget-object v1, p0, LXb/b;->b:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v1, Ljava/lang/String;

    .line 72
    .line 73
    iget-object p0, p0, LXb/b;->c:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p0, Landroidx/room/z;

    .line 76
    .line 77
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->e(Ljava/lang/String;Landroidx/room/z;Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lo5/a;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0

    .line 82
    :pswitch_1
    check-cast p1, Lz1/Q;

    .line 83
    .line 84
    const-string v0, "textResult"

    .line 85
    .line 86
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Lz1/Q;->d()Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iget-object v1, p0, LXb/b;->b:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v1, Ljava/lang/String;

    .line 96
    .line 97
    if-nez v0, :cond_0

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_0
    iget-object p1, p1, Lz1/Q;->b:Lz1/s;

    .line 101
    .line 102
    iget v0, p1, Lz1/s;->f:I

    .line 103
    .line 104
    const/4 v2, 0x1

    .line 105
    sub-int/2addr v0, v2

    .line 106
    invoke-virtual {p1, v0, v2}, Lz1/s;->c(IZ)I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    iget-object v0, p0, LXb/b;->c:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v0, Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    iget-object p0, p0, LXb/b;->d:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast p0, Ljava/lang/String;

    .line 121
    .line 122
    invoke-static {p1, p0}, LGj/B;->q0(ILjava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-static {p1, v1}, LGj/B;->q0(ILjava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {p0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    if-eqz v4, :cond_1

    .line 135
    .line 136
    sub-int/2addr p1, v0

    .line 137
    invoke-static {v2, p1}, Ljava/lang/Integer;->max(II)I

    .line 138
    .line 139
    .line 140
    move-result p0

    .line 141
    invoke-static {p0, v1}, LGj/B;->q0(ILjava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    goto :goto_0

    .line 146
    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 147
    .line 148
    .line 149
    move-result p0

    .line 150
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    sub-int/2addr p0, v3

    .line 155
    sub-int/2addr v0, p0

    .line 156
    sub-int/2addr p1, v0

    .line 157
    sub-int/2addr p1, v2

    .line 158
    invoke-static {v2, p1}, Ljava/lang/Integer;->max(II)I

    .line 159
    .line 160
    .line 161
    move-result p0

    .line 162
    invoke-static {p0, v1}, LGj/B;->q0(ILjava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    :goto_0
    const-string p1, "\u2026"

    .line 167
    .line 168
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    :goto_1
    return-object v1

    .line 173
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
