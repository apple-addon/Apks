.class public final synthetic Lbb/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewStub$OnInflateListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/lightidentity/a;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/SocialProfile;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/social/lightidentity/a;ZLcom/apple/android/music/mediaapi/models/SocialProfile;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbb/f;->a:Lcom/apple/android/music/social/lightidentity/a;

    .line 5
    .line 6
    iput-boolean p2, p0, Lbb/f;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lbb/f;->c:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onInflate(Landroid/view/ViewStub;Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-static {p2}, Landroidx/databinding/g;->a(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lq8/i7;

    .line 6
    .line 7
    iget-object v0, p0, Lbb/f;->a:Lcom/apple/android/music/social/lightidentity/a;

    .line 8
    .line 9
    iput-object p1, v0, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p1, Lq8/i7;->d0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    new-instance v1, Lcom/apple/android/music/social/lightidentity/a$a$a;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Lcom/apple/android/music/social/lightidentity/a$a$a;-><init>(Lcom/apple/android/music/social/lightidentity/a;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-static {}, LA/b;->g()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iget-object v1, p0, Lbb/f;->c:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-static {}, Lcom/apple/android/music/utils/i;->j()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    if-eqz p1, :cond_9

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-boolean p0, p0, Lbb/f;->b:Z

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    if-eqz p0, :cond_3

    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    move-object v3, v2

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    invoke-static {}, Lcom/apple/android/music/utils/i;->j()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    :goto_0
    invoke-virtual {p1, v3}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->setUserName(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    if-eqz p0, :cond_5

    .line 67
    .line 68
    iget-object p0, v0, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 69
    .line 70
    if-eqz p0, :cond_5

    .line 71
    .line 72
    if-eqz v1, :cond_4

    .line 73
    .line 74
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    :cond_4
    invoke-virtual {p0, v2}, Lq8/i7;->o0(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    :cond_5
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUserName()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    if-eqz p0, :cond_7

    .line 90
    .line 91
    iget-object p0, v0, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 92
    .line 93
    if-eqz p0, :cond_6

    .line 94
    .line 95
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUserName()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p0, p1}, Lq8/i7;->p0(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :cond_6
    iget-object p0, v0, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 107
    .line 108
    if-eqz p0, :cond_7

    .line 109
    .line 110
    iget-object p0, p0, Lq8/i7;->a0:Lcom/apple/android/music/common/views/Monogram;

    .line 111
    .line 112
    if-eqz p0, :cond_7

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUserName()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/Monogram;->a(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    :cond_7
    iget-object p0, v0, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 126
    .line 127
    if-eqz p0, :cond_8

    .line 128
    .line 129
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-virtual {p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUpsellHeader()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {p0, p1}, Lq8/i7;->setTitle(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    :cond_8
    iget-object p0, v0, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 141
    .line 142
    if-eqz p0, :cond_9

    .line 143
    .line 144
    iget-object p0, p0, Lq8/i7;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 145
    .line 146
    if-eqz p0, :cond_9

    .line 147
    .line 148
    new-instance p1, Lbb/g;

    .line 149
    .line 150
    const/4 v2, 0x0

    .line 151
    invoke-direct {p1, v0, v2}, Lbb/g;-><init>(Ljava/lang/Object;I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 155
    .line 156
    .line 157
    :cond_9
    invoke-virtual {v0, p2, v1}, Lcom/apple/android/music/social/lightidentity/a;->d1(Landroid/view/View;Lcom/apple/android/music/mediaapi/models/SocialProfile;)V

    .line 158
    .line 159
    .line 160
    return-void
.end method
