.class public final synthetic LF7/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LF7/c;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF7/c;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LF7/c;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LF7/c;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lo0/i;

    .line 11
    .line 12
    iget-object p0, v2, Lo0/i;->d:Lo0/m;

    .line 13
    .line 14
    iget-object p0, p0, Lo0/m;->a:Lm1/A;

    .line 15
    .line 16
    return-object p0

    .line 17
    :pswitch_0
    check-cast v2, Llb/b;

    .line 18
    .line 19
    iget-object p0, v2, Llb/b;->d:Lai/t;

    .line 20
    .line 21
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_1
    check-cast v2, Loi/a;

    .line 29
    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v0, "Error approving follow request "

    .line 41
    .line 42
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    check-cast v2, Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :pswitch_3
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 56
    .line 57
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 58
    .line 59
    invoke-static {v2, v0, v1, v0}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v1}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->v1(Z)V

    .line 63
    .line 64
    .line 65
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0

    .line 68
    :pswitch_4
    check-cast v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 69
    .line 70
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isAdded()Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-eqz p0, :cond_1

    .line 75
    .line 76
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 81
    .line 82
    .line 83
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0

    .line 86
    :pswitch_5
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/b;->n0:I

    .line 87
    .line 88
    new-instance p0, Lic/a;

    .line 89
    .line 90
    check-cast v2, Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 91
    .line 92
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 97
    .line 98
    .line 99
    invoke-direct {p0, v0}, Lic/a;-><init>(Landroidx/fragment/app/t;)V

    .line 100
    .line 101
    .line 102
    return-object p0

    .line 103
    :pswitch_6
    sget-object p0, Lcom/apple/android/music/player2/m;->LANGUAGES:Lcom/apple/android/music/player2/m;

    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/apple/android/music/player2/m;->getId()I

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    check-cast v2, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 110
    .line 111
    invoke-virtual {v2, p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setBottomSheetMenuId(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setShowBottomSheet(Z)V

    .line 115
    .line 116
    .line 117
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0

    .line 120
    :pswitch_7
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 121
    .line 122
    check-cast v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library2/LibraryViewModel;->setIgnoreAllLibraryImportUpdates(Z)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyProgressBannerChanged(Lcom/apple/android/music/library2/a;)V

    .line 136
    .line 137
    .line 138
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0

    .line 141
    :pswitch_8
    check-cast v2, LX/d;

    .line 142
    .line 143
    invoke-virtual {v2}, LX/d;->o()I

    .line 144
    .line 145
    .line 146
    move-result p0

    .line 147
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    return-object p0

    .line 152
    :pswitch_9
    check-cast v2, LI/c;

    .line 153
    .line 154
    invoke-virtual {v2}, LI/c;->d()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    check-cast p0, Ljava/lang/Number;

    .line 159
    .line 160
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    return-object p0

    .line 169
    :pswitch_a
    new-instance p0, LU/k;

    .line 170
    .line 171
    check-cast v2, Lz0/t0;

    .line 172
    .line 173
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    check-cast v0, Loi/l;

    .line 178
    .line 179
    invoke-direct {p0, v0}, LU/k;-><init>(Loi/l;)V

    .line 180
    .line 181
    .line 182
    return-object p0

    .line 183
    :pswitch_b
    check-cast v2, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 184
    .line 185
    invoke-static {v2}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->o(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;)LQj/x0;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    return-object p0

    .line 190
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
