.class public final synthetic LBa/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LBa/Z;->a:I

    iput-object p3, p0, LBa/Z;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LBa/Z;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBa/Z;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LBa/Z;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LBa/Z;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Lz0/n;

    .line 10
    .line 11
    check-cast p2, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    check-cast v1, Loi/a;

    .line 21
    .line 22
    invoke-static {v1, p1, p0}, Lw7/g;->a(Loi/a;Lz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_0
    check-cast p1, LD7/n;

    .line 29
    .line 30
    check-cast p2, LD7/d;

    .line 31
    .line 32
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 33
    .line 34
    const-string p0, "identity"

    .line 35
    .line 36
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string p0, "action"

    .line 40
    .line 41
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    check-cast v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    iget-object p1, p1, LD7/n;->a:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getItemById(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    if-nez p0, :cond_0

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_0
    sget-object p1, LE7/g;->a:LE7/g;

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_1

    .line 75
    .line 76
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-ne p1, v0, :cond_1

    .line 83
    .line 84
    new-instance p1, LE7/z;

    .line 85
    .line 86
    invoke-direct {p1, p2}, LE7/z;-><init>(LD7/d;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    sget-object p1, LE7/A;->a:LE7/A;

    .line 91
    .line 92
    :goto_0
    instance-of p2, p1, LE7/z;

    .line 93
    .line 94
    if-eqz p2, :cond_4

    .line 95
    .line 96
    check-cast p1, LE7/z;

    .line 97
    .line 98
    iget-object p1, p1, LE7/z;->a:LD7/d;

    .line 99
    .line 100
    sget-object p2, LD7/d$d;->a:LD7/d$d;

    .line 101
    .line 102
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_3

    .line 107
    .line 108
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->z1()Lo7/E;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-virtual {p2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    const/4 v1, 0x0

    .line 121
    if-ne p2, v0, :cond_2

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_2
    move v0, v1

    .line 125
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    const/4 p2, 0x0

    .line 129
    invoke-virtual {p0, p2, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/common/r;->v0(Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_3
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->z1()Lo7/E;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    invoke-virtual {p1, p0, p2}, Lo7/E;->K0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;)V

    .line 146
    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_4
    sget-object p0, LE7/A;->a:LE7/A;

    .line 150
    .line 151
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result p0

    .line 155
    if-eqz p0, :cond_6

    .line 156
    .line 157
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    if-eqz p0, :cond_5

    .line 162
    .line 163
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 164
    .line 165
    .line 166
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 167
    .line 168
    return-object p0

    .line 169
    :cond_6
    new-instance p0, Lai/n;

    .line 170
    .line 171
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 172
    .line 173
    .line 174
    throw p0

    .line 175
    :pswitch_1
    check-cast p1, Lz0/n;

    .line 176
    .line 177
    check-cast p2, Ljava/lang/Integer;

    .line 178
    .line 179
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    .line 181
    .line 182
    const/4 p0, 0x7

    .line 183
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 184
    .line 185
    .line 186
    move-result p0

    .line 187
    check-cast v1, LBa/j0;

    .line 188
    .line 189
    invoke-virtual {v1, p1, p0}, LBa/j0;->b(Lz0/n;I)V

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
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
