.class public final Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->updateProfileImage(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.social.lightidentity.JoinSocialSessionModel$updateProfileImage$1"
    f = "JoinSocialSessionModel.kt"
    l = {
        0x96,
        0x9a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Landroid/net/Uri;

.field public b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->c:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->d:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->d:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;-><init>(Ljava/lang/String;Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->d:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v5, :cond_1

    .line 13
    .line 14
    if-ne v1, v3, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->a:Landroid/net/Uri;

    .line 29
    .line 30
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->c:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v2, v1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$readImageBytes(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;Landroid/net/Uri;)[B

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_8

    .line 51
    .line 52
    array-length v6, p1

    .line 53
    if-nez v6, :cond_3

    .line 54
    .line 55
    goto :goto_4

    .line 56
    :cond_3
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 57
    .line 58
    .line 59
    iput-object v1, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->a:Landroid/net/Uri;

    .line 60
    .line 61
    iput v5, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->b:I

    .line 62
    .line 63
    const-string v6, "photo_upload.png"

    .line 64
    .line 65
    invoke-static {p0, v6, p1}, LMb/p;->m(Lgi/c;Ljava/lang/String;[B)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v0, :cond_4

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_4
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;

    .line 73
    .line 74
    invoke-static {v5}, Lja/T0;->n(Z)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    sget-object v7, Lja/T0;->j:LO2/e$a;

    .line 86
    .line 87
    invoke-virtual {v6, v7, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;->getToken()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {v2, p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->setImageToken(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iput-object v4, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->a:Landroid/net/Uri;

    .line 98
    .line 99
    iput v3, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;->b:I

    .line 100
    .line 101
    invoke-virtual {v2, p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->checkSocialProfile(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    if-ne p1, v0, :cond_5

    .line 106
    .line 107
    :goto_1
    return-object v0

    .line 108
    :cond_5
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 109
    .line 110
    if-eqz p1, :cond_7

    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    if-eqz p0, :cond_6

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_6
    const/4 v5, 0x0

    .line 120
    :goto_3
    invoke-static {v5}, Lja/T0;->l(Z)V

    .line 121
    .line 122
    .line 123
    :cond_7
    invoke-virtual {v2}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->createLiteProfile()V

    .line 124
    .line 125
    .line 126
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object p0

    .line 129
    :cond_8
    :goto_4
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getTAG$cp()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v4, v4}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->proceedWithSession(Ljava/lang/String;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p0
.end method
