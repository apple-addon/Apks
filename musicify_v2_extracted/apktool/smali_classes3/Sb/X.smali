.class public final synthetic LSb/X;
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
    iput p2, p0, LSb/X;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/X;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LSb/X;->c:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, LSb/X;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LSb/X;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lz0/p0;

    .line 9
    .line 10
    iget-object v1, v0, Lz0/p0;->a:Lz0/n0;

    .line 11
    .line 12
    iget-object p0, p0, LSb/X;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lz0/q;

    .line 15
    .line 16
    iget-object v2, v0, Lz0/p0;->g:Lz0/J0;

    .line 17
    .line 18
    iget-object v0, v0, Lz0/p0;->b:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-virtual {p0, v1, v2, v0}, Lz0/q;->j0(Lz0/n0;Lz0/J0;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0

    .line 26
    :pswitch_0
    iget-object v0, p0, LSb/X;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Lla/M1;

    .line 29
    .line 30
    iget-object v0, v0, Lla/M1;->d:Lla/S;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 38
    .line 39
    iget-object p0, p0, LSb/X;->c:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Ljava/util/List;

    .line 42
    .line 43
    invoke-virtual {v0, v1, p0, v2}, Lla/S;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_1
    iget-object v0, p0, LSb/X;->b:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lla/d;

    .line 52
    .line 53
    iget-object v0, v0, Lla/d;->f:LU5/V;

    .line 54
    .line 55
    iget-object p0, p0, LSb/X;->c:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 58
    .line 59
    invoke-virtual {v0, p0}, LU5/V;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_2
    iget-object v0, p0, LSb/X;->b:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Lcom/apple/android/music/ui/modal/Y0;

    .line 68
    .line 69
    iget-object v0, v0, Lcom/apple/android/music/ui/modal/Y0;->a:Lxh/Q;

    .line 70
    .line 71
    iget-object v0, v0, Lxh/Q;->a:Lxh/o;

    .line 72
    .line 73
    iget-object v0, v0, Lxh/o;->h:Lz0/M;

    .line 74
    .line 75
    invoke-virtual {v0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lcom/apple/android/music/ui/modal/u0;

    .line 80
    .line 81
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/fragment/i1$a;->a:[I

    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    aget v0, v1, v0

    .line 88
    .line 89
    const/4 v1, 0x1

    .line 90
    iget-object p0, p0, LSb/X;->c:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 93
    .line 94
    if-eq v0, v1, :cond_2

    .line 95
    .line 96
    const/4 v1, 0x2

    .line 97
    if-eq v0, v1, :cond_1

    .line 98
    .line 99
    const/4 p0, 0x3

    .line 100
    if-ne v0, p0, :cond_0

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_0
    new-instance p0, Lai/n;

    .line 104
    .line 105
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 106
    .line 107
    .line 108
    throw p0

    .line 109
    :cond_1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->f:Ljava/util/HashMap;

    .line 110
    .line 111
    invoke-static {p0, v0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_2
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 116
    .line 117
    invoke-static {p0, v0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 118
    .line 119
    .line 120
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :pswitch_3
    iget-object v0, p0, LSb/X;->c:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v0, Lz0/t0;

    .line 126
    .line 127
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    check-cast v1, Ljava/lang/Boolean;

    .line 132
    .line 133
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    xor-int/lit8 v1, v1, 0x1

    .line 138
    .line 139
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Ljava/lang/Boolean;

    .line 151
    .line 152
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    iget-object p0, p0, LSb/X;->b:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast p0, Loi/l;

    .line 158
    .line 159
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    .line 164
    return-object p0

    .line 165
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
