.class public final synthetic LD1/y;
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
    iput p2, p0, LD1/y;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LD1/y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LD1/y;->c:Ljava/lang/Object;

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
    iget v0, p0, LD1/y;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LD1/y;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 9
    .line 10
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;

    .line 11
    .line 12
    iget-object p0, p0, LD1/y;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Loi/l;

    .line 15
    .line 16
    invoke-static {p0, v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->b(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 22
    .line 23
    iget-object p1, p0, LD1/y;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p1, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;->h:Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;->getUpsellTitle(Ljava/util/Map;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move-object v1, v2

    .line 42
    :goto_0
    invoke-virtual {v0, v1}, Lq8/d5;->r0(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, LD1/y;->c:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Lkotlin/jvm/internal/F;

    .line 48
    .line 49
    iget-object v0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lq8/I1;

    .line 52
    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    iget-object v1, p1, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;->h:Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;

    .line 56
    .line 57
    if-eqz v1, :cond_1

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    if-eqz v1, :cond_1

    .line 64
    .line 65
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    move-object v1, v2

    .line 71
    :goto_1
    invoke-virtual {v0, v1}, Lq8/I1;->setTitle(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    iget-object v0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v0, Lq8/I1;

    .line 77
    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    iget-object v1, p1, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;->h:Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;

    .line 81
    .line 82
    if-eqz v1, :cond_3

    .line 83
    .line 84
    invoke-virtual {v1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-eqz v1, :cond_3

    .line 89
    .line 90
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    :cond_3
    invoke-virtual {v0, v2}, Lq8/I1;->setImageUrl(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    :cond_4
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast p0, Lq8/I1;

    .line 100
    .line 101
    if-eqz p0, :cond_5

    .line 102
    .line 103
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 104
    .line 105
    .line 106
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 111
    .line 112
    .line 113
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0

    .line 116
    :pswitch_1
    iget-object v0, p0, LD1/y;->b:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v0, LD1/z;

    .line 119
    .line 120
    iget-object p0, p0, LD1/y;->c:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast p0, LD1/x;

    .line 123
    .line 124
    check-cast p1, LD1/A;

    .line 125
    .line 126
    iget-object v1, v0, LD1/z;->a:LH1/n;

    .line 127
    .line 128
    monitor-enter v1

    .line 129
    :try_start_0
    invoke-interface {p1}, LD1/A;->c()Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_6

    .line 134
    .line 135
    iget-object v0, v0, LD1/z;->b:LF/w;

    .line 136
    .line 137
    invoke-virtual {v0, p0, p1}, LF/w;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    check-cast p0, LD1/A;

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :catchall_0
    move-exception p0

    .line 145
    goto :goto_3

    .line 146
    :cond_6
    iget-object p1, v0, LD1/z;->b:LF/w;

    .line 147
    .line 148
    invoke-virtual {p1, p0}, LF/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    check-cast p0, LD1/A;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 153
    .line 154
    :goto_2
    monitor-exit v1

    .line 155
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 156
    .line 157
    return-object p0

    .line 158
    :goto_3
    monitor-exit v1

    .line 159
    throw p0

    .line 160
    nop

    .line 161
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
