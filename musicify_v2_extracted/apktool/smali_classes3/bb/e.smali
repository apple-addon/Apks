.class public final synthetic Lbb/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/lightidentity/a;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

.field public final synthetic d:Z

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/SocialProfile;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/social/lightidentity/a;ZLcom/apple/android/music/mediaapi/models/PersonalSocialProfile;ZLcom/apple/android/music/mediaapi/models/SocialProfile;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbb/e;->a:Lcom/apple/android/music/social/lightidentity/a;

    .line 5
    .line 6
    iput-boolean p2, p0, Lbb/e;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lbb/e;->c:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 9
    .line 10
    iput-boolean p4, p0, Lbb/e;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lbb/e;->e:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lbb/e;->a:Lcom/apple/android/music/social/lightidentity/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lbb/e;->c:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 7
    .line 8
    const-string v2, "personalSocialProfile"

    .line 9
    .line 10
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v1}, Lcom/apple/android/music/social/lightidentity/a;->g1(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-boolean v2, p0, Lbb/e;->b:Z

    .line 18
    .line 19
    iget-boolean v3, p0, Lbb/e;->d:Z

    .line 20
    .line 21
    iget-object p0, p0, Lbb/e;->e:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 22
    .line 23
    if-eqz v3, :cond_4

    .line 24
    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-static {}, Lcom/apple/android/music/utils/i;->j()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const/4 v3, 0x0

    .line 41
    if-eqz v2, :cond_3

    .line 42
    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    move-object v2, v3

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    invoke-static {}, Lcom/apple/android/music/utils/i;->j()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    :goto_0
    invoke-virtual {v1, v2}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->setUserName(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v3, p0}, Lcom/apple/android/music/social/lightidentity/a;->d1(Landroid/view/View;Lcom/apple/android/music/mediaapi/models/SocialProfile;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_4
    :goto_1
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iget-object v1, v1, Lq8/d5;->b0:Landroidx/databinding/p;

    .line 68
    .line 69
    const-string v3, "insertDynamicInteractiveView"

    .line 70
    .line 71
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-virtual {v4}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUpsellWarningMessage()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-virtual {v3, v4}, Lq8/d5;->t0(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    new-instance v3, Lbb/f;

    .line 90
    .line 91
    invoke-direct {v3, v0, v2, p0}, Lbb/f;-><init>(Lcom/apple/android/music/social/lightidentity/a;ZLcom/apple/android/music/mediaapi/models/SocialProfile;)V

    .line 92
    .line 93
    .line 94
    iget-object p0, v1, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 95
    .line 96
    if-eqz p0, :cond_5

    .line 97
    .line 98
    iput-object v3, v1, Landroidx/databinding/p;->d:Landroid/view/ViewStub$OnInflateListener;

    .line 99
    .line 100
    :cond_5
    invoke-virtual {v1}, Landroidx/databinding/p;->a()Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-nez p0, :cond_7

    .line 105
    .line 106
    iget-object p0, v1, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 107
    .line 108
    if-eqz p0, :cond_6

    .line 109
    .line 110
    const v0, 0x7f0d03c9

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, v0}, Landroid/view/ViewStub;->setLayoutResource(I)V

    .line 114
    .line 115
    .line 116
    :cond_6
    iget-object p0, v1, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 117
    .line 118
    if-eqz p0, :cond_7

    .line 119
    .line 120
    invoke-virtual {p0}, Landroid/view/ViewStub;->inflate()Landroid/view/View;

    .line 121
    .line 122
    .line 123
    :cond_7
    return-void
.end method
