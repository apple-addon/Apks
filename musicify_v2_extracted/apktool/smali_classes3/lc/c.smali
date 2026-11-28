.class public final Llc/c;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# virtual methods
.method public final b(I)I
    .locals 2

    .line 1
    const/16 p0, 0x13c

    .line 2
    .line 3
    if-eq p1, p0, :cond_6

    .line 4
    .line 5
    const/16 p0, 0x142

    .line 6
    .line 7
    if-eq p1, p0, :cond_5

    .line 8
    .line 9
    const/16 p0, 0x14c

    .line 10
    .line 11
    const v0, 0x7f0d03a4

    .line 12
    .line 13
    .line 14
    if-eq p1, p0, :cond_4

    .line 15
    .line 16
    const/16 p0, 0x159

    .line 17
    .line 18
    const v1, 0x7f0d076e

    .line 19
    .line 20
    .line 21
    if-eq p1, p0, :cond_3

    .line 22
    .line 23
    const/16 p0, 0x181

    .line 24
    .line 25
    if-eq p1, p0, :cond_3

    .line 26
    .line 27
    const/16 p0, 0x183

    .line 28
    .line 29
    if-eq p1, p0, :cond_2

    .line 30
    .line 31
    const/16 p0, 0x187

    .line 32
    .line 33
    if-eq p1, p0, :cond_5

    .line 34
    .line 35
    const/16 p0, 0x192

    .line 36
    .line 37
    if-eq p1, p0, :cond_1

    .line 38
    .line 39
    const/16 p0, 0x197

    .line 40
    .line 41
    if-eq p1, p0, :cond_0

    .line 42
    .line 43
    const p0, 0x7f0d0765

    .line 44
    .line 45
    .line 46
    packed-switch p1, :pswitch_data_0

    .line 47
    .line 48
    .line 49
    packed-switch p1, :pswitch_data_1

    .line 50
    .line 51
    .line 52
    const p0, 0x7f0d0214

    .line 53
    .line 54
    .line 55
    return p0

    .line 56
    :pswitch_0
    return v0

    .line 57
    :pswitch_1
    return p0

    .line 58
    :pswitch_2
    const p0, 0x7f0d0766

    .line 59
    .line 60
    .line 61
    :pswitch_3
    return p0

    .line 62
    :pswitch_4
    const p0, 0x7f0d076a

    .line 63
    .line 64
    .line 65
    return p0

    .line 66
    :cond_0
    const p0, 0x7f0d04a9

    .line 67
    .line 68
    .line 69
    return p0

    .line 70
    :cond_1
    const p0, 0x7f0d03a2

    .line 71
    .line 72
    .line 73
    return p0

    .line 74
    :cond_2
    const p0, 0x7f0d076d

    .line 75
    .line 76
    .line 77
    return p0

    .line 78
    :cond_3
    return v1

    .line 79
    :cond_4
    :pswitch_5
    return v0

    .line 80
    :cond_5
    const p0, 0x7f0d03db

    .line 81
    .line 82
    .line 83
    return p0

    .line 84
    :cond_6
    const p0, 0x7f0d072c

    .line 85
    .line 86
    .line 87
    return p0

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0x146
        :pswitch_4
        :pswitch_3
        :pswitch_5
    .end packed-switch

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    :pswitch_data_1
    .packed-switch 0x2328
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 4

    .line 1
    instance-of p0, p2, Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    if-eqz p0, :cond_8

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/model/PageModule;

    .line 7
    .line 8
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    const/16 v0, 0x146

    .line 13
    .line 14
    const/16 v1, 0x9

    .line 15
    .line 16
    const/16 v2, 0x2329

    .line 17
    .line 18
    if-eq p0, v0, :cond_2

    .line 19
    .line 20
    const/16 v0, 0x147

    .line 21
    .line 22
    if-eq p0, v0, :cond_2

    .line 23
    .line 24
    const/16 v0, 0x184

    .line 25
    .line 26
    if-eq p0, v0, :cond_0

    .line 27
    .line 28
    const/16 v0, 0x191

    .line 29
    .line 30
    if-eq p0, v0, :cond_2

    .line 31
    .line 32
    goto/16 :goto_0

    .line 33
    .line 34
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 53
    .line 54
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-ne p1, v1, :cond_1

    .line 59
    .line 60
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getDisplayType()Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    sget-object p2, Lcom/apple/android/music/model/PageModule$DisplayType;->COMPACT:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 65
    .line 66
    if-ne p1, p2, :cond_1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    return v2

    .line 70
    :cond_2
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_7

    .line 79
    .line 80
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-eqz v0, :cond_7

    .line 89
    .line 90
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 99
    .line 100
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getDisplayType()Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    sget-object v3, Lcom/apple/android/music/model/PageModule$DisplayType;->EXPANDED:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 109
    .line 110
    if-ne v0, v3, :cond_4

    .line 111
    .line 112
    const/4 v0, 0x3

    .line 113
    if-eq p1, v0, :cond_3

    .line 114
    .line 115
    const/4 v0, 0x4

    .line 116
    if-ne p1, v0, :cond_4

    .line 117
    .line 118
    :cond_3
    const/16 p0, 0x2328

    .line 119
    .line 120
    return p0

    .line 121
    :cond_4
    if-ne p1, v1, :cond_5

    .line 122
    .line 123
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getDisplayType()Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    if-ne p2, v3, :cond_5

    .line 128
    .line 129
    return v2

    .line 130
    :cond_5
    const/4 p2, 0x6

    .line 131
    if-eq p1, p2, :cond_6

    .line 132
    .line 133
    const/16 p2, 0xb

    .line 134
    .line 135
    if-eq p1, p2, :cond_6

    .line 136
    .line 137
    const/16 p2, 0xc

    .line 138
    .line 139
    if-eq p1, p2, :cond_6

    .line 140
    .line 141
    const/16 p2, 0xa

    .line 142
    .line 143
    if-ne p1, p2, :cond_7

    .line 144
    .line 145
    :cond_6
    const/16 p0, 0x232a

    .line 146
    .line 147
    :cond_7
    :goto_0
    return p0

    .line 148
    :cond_8
    return p1
.end method
