.class public final synthetic LF7/z;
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
    iput p2, p0, LF7/z;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF7/z;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LF7/z;->c:Ljava/lang/Object;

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
    .locals 4

    .line 1
    iget v0, p0, LF7/z;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LF7/z;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object p0, p0, LF7/z;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Ly7/I;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_0
    iget-object v0, p0, LF7/z;->c:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lq0/U;

    .line 27
    .line 28
    iget-object v1, v0, Lq0/U;->a:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object p0, p0, LF7/z;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Lq0/E0;

    .line 33
    .line 34
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_0

    .line 39
    .line 40
    iget-object v1, v0, Lq0/U;->b:Ljava/util/ArrayList;

    .line 41
    .line 42
    new-instance v2, LSb/k0;

    .line 43
    .line 44
    const/4 v3, 0x7

    .line 45
    invoke-direct {v2, p0, v3}, LSb/k0;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    invoke-static {v1, v2}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 49
    .line 50
    .line 51
    iget-object p0, v0, Lq0/U;->c:Lz0/Q0;

    .line 52
    .line 53
    if-eqz p0, :cond_0

    .line 54
    .line 55
    invoke-interface {p0}, Lz0/Q0;->invalidate()V

    .line 56
    .line 57
    .line 58
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0

    .line 61
    :pswitch_1
    iget-object v0, p0, LF7/z;->b:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Lla/d;

    .line 64
    .line 65
    iget-object v0, v0, Lla/d;->e:LGj/l;

    .line 66
    .line 67
    iget-object p0, p0, LF7/z;->c:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 70
    .line 71
    invoke-virtual {v0, p0}, LGj/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0

    .line 77
    :pswitch_2
    iget-object v0, p0, LF7/z;->b:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 80
    .line 81
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getLoadingText()Lz0/t0;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Ljava/lang/CharSequence;

    .line 90
    .line 91
    const/4 v1, 0x1

    .line 92
    if-eqz v0, :cond_2

    .line 93
    .line 94
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_1

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_1
    const/4 v0, 0x0

    .line 102
    goto :goto_1

    .line 103
    :cond_2
    :goto_0
    move v0, v1

    .line 104
    :goto_1
    xor-int/2addr v0, v1

    .line 105
    iget-object p0, p0, LF7/z;->c:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast p0, Lz0/t0;

    .line 108
    .line 109
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 114
    .line 115
    invoke-static {p0}, LTa/a0;->d(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)Z

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-eqz p0, :cond_3

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_3
    move v1, v0

    .line 123
    :goto_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    return-object p0

    .line 128
    :pswitch_3
    iget-object v0, p0, LF7/z;->b:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v0, LSa/O;

    .line 131
    .line 132
    iget-object v0, v0, LSa/O;->a:Ljava/lang/String;

    .line 133
    .line 134
    if-eqz v0, :cond_4

    .line 135
    .line 136
    iget-object p0, p0, LF7/z;->c:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast p0, LSb/w;

    .line 139
    .line 140
    invoke-virtual {p0, v0}, LSb/w;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 144
    .line 145
    return-object p0

    .line 146
    :pswitch_4
    iget-object v0, p0, LF7/z;->c:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v0, Lz0/t0;

    .line 149
    .line 150
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 151
    .line 152
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    iget-object p0, p0, LF7/z;->b:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast p0, Loi/a;

    .line 158
    .line 159
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    .line 164
    return-object p0

    .line 165
    :pswitch_5
    iget-object v0, p0, LF7/z;->b:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast v0, LF7/x;

    .line 168
    .line 169
    iget-object v0, v0, LF7/x;->k:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 170
    .line 171
    iget-object p0, p0, LF7/z;->c:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast p0, LF7/A$a;

    .line 174
    .line 175
    invoke-virtual {v0, p0}, Ljava/util/concurrent/ConcurrentHashMap$KeySetView;->remove(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 179
    .line 180
    .line 181
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 182
    .line 183
    return-object p0

    .line 184
    nop

    .line 185
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
