.class public final Lׅ/tq0;
.super Lׅ/ar0;
.source "_"


# instance fields
.field public final synthetic A:I

.field public final synthetic х:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/tq0;->A:I

    iput-object p3, p0, Lׅ/tq0;->х:Ljava/lang/Object;

    invoke-direct {p0, p1}, Lׅ/ar0;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Lׅ/yq0;Ljava/lang/String;Lׅ/yf0;Landroid/os/Bundle;)V
    .locals 0

    const/4 p1, 0x1

    iput p1, p0, Lׅ/tq0;->A:I

    .line 2
    iput-object p3, p0, Lׅ/tq0;->х:Ljava/lang/Object;

    invoke-direct {p0, p2}, Lׅ/ar0;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final А(Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/tq0;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/util/List;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/tq0;->х:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Landroid/support/v4/os/ResultReceiver;

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    const/4 p1, -0x1

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, p1, v1}, Landroid/support/v4/os/ResultReceiver;->К(ILandroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v1, Landroid/os/Bundle;

    .line 21
    .line 22
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    new-array v3, v2, [Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 27
    .line 28
    invoke-interface {p1, v3}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, [Landroid/os/Parcelable;

    .line 33
    .line 34
    const-string v3, "search_results"

    .line 35
    .line 36
    invoke-virtual {v1, v3, p1}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v2, v1}, Landroid/support/v4/os/ResultReceiver;->К(ILandroid/os/Bundle;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void

    .line 43
    :pswitch_0
    check-cast p1, Ljava/util/List;

    .line 44
    .line 45
    iget-object v0, p0, Lׅ/tq0;->х:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Lׅ/yf0;

    .line 48
    .line 49
    if-nez p1, :cond_1

    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    invoke-virtual {v0, p1}, Lׅ/yf0;->о(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_2

    .line 74
    .line 75
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 80
    .line 81
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    const/4 v4, 0x0

    .line 86
    invoke-virtual {v2, v3, v4}, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;->writeToParcel(Landroid/os/Parcel;I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    invoke-virtual {v0, v1}, Lׅ/yf0;->о(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :goto_2
    return-void

    .line 97
    :pswitch_1
    check-cast p1, Ljava/util/List;

    .line 98
    .line 99
    if-nez p1, :cond_4

    .line 100
    .line 101
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 102
    .line 103
    const/16 v0, 0x18

    .line 104
    .line 105
    if-lt p1, v0, :cond_3

    .line 106
    .line 107
    const/4 p1, 0x0

    .line 108
    goto :goto_4

    .line 109
    :cond_3
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_4
    new-instance v0, Ljava/util/ArrayList;

    .line 113
    .line 114
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 119
    .line 120
    .line 121
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-eqz v1, :cond_5

    .line 130
    .line 131
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    check-cast v1, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 136
    .line 137
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    const/4 v3, 0x0

    .line 142
    invoke-virtual {v1, v2, v3}, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;->writeToParcel(Landroid/os/Parcel;I)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_5
    move-object p1, v0

    .line 150
    :goto_4
    iget-object v0, p0, Lׅ/tq0;->х:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v0, Lׅ/yf0;

    .line 153
    .line 154
    invoke-virtual {v0, p1}, Lׅ/yf0;->о(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    nop

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public В()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/tq0;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/ar0;->В()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object v0, p0, Lׅ/tq0;->х:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lׅ/yf0;

    .line 13
    .line 14
    iget-object v0, v0, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Landroid/service/media/MediaBrowserService$Result;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/service/media/MediaBrowserService$Result;->detach()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget-object v0, p0, Lׅ/tq0;->х:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lׅ/yf0;

    .line 25
    .line 26
    iget-object v0, v0, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Landroid/service/media/MediaBrowserService$Result;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/service/media/MediaBrowserService$Result;->detach()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
