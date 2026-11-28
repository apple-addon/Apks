.class public final LMb/p;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LMb/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LMb/c;

    .line 7
    .line 8
    iget v1, v0, LMb/c;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LMb/c;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/c;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LMb/c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/c;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LMb/c;->a:Lcom/apple/android/music/storeapi/model/responses/social/RecommendedFriendsResponse$Companion;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, Lcom/apple/android/music/storeapi/model/responses/social/RecommendedFriendsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/social/RecommendedFriendsResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "musicFriends/recommendedFriends"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 67
    .line 68
    .line 69
    const-string v4, "v"

    .line 70
    .line 71
    const-string v5, "1"

    .line 72
    .line 73
    invoke-virtual {v2, v4, v5}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const-string v4, "id"

    .line 77
    .line 78
    invoke-virtual {v2, v4, p0}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 82
    .line 83
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    iput-object p1, v0, LMb/c;->a:Lcom/apple/android/music/storeapi/model/responses/social/RecommendedFriendsResponse$Companion;

    .line 88
    .line 89
    iput v3, v0, LMb/c;->c:I

    .line 90
    .line 91
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    if-ne p0, v1, :cond_3

    .line 96
    .line 97
    return-object v1

    .line 98
    :cond_3
    move-object v6, p1

    .line 99
    move-object p1, p0

    .line 100
    move-object p0, v6

    .line 101
    :goto_1
    check-cast p1, Ltb/f;

    .line 102
    .line 103
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/social/RecommendedFriendsResponse$Companion;->toRecommendedFriendsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/RecommendedFriendsResponse;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0
.end method

.method public static final b(ZLgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LMb/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LMb/d;

    .line 7
    .line 8
    iget v1, v0, LMb/d;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LMb/d;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/d;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LMb/d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/d;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LMb/d;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialBadgeResponse$Companion;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, LG4/f;->b(Ljava/lang/Object;)Ltb/c$a;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string v2, "musicFriends/socialBadging"

    .line 55
    .line 56
    iput-object v2, p1, Ltb/c$a;->a:Ljava/lang/String;

    .line 57
    .line 58
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 59
    .line 60
    invoke-virtual {p1, v2}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 61
    .line 62
    .line 63
    const-string v2, "v"

    .line 64
    .line 65
    const-string v4, "1"

    .line 66
    .line 67
    invoke-virtual {p1, v2, v4}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string v2, "isSocialEnabled"

    .line 71
    .line 72
    const-string v4, "true"

    .line 73
    .line 74
    invoke-virtual {p1, v2, v4}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iput-boolean v3, p1, Ltb/c$a;->f:Z

    .line 78
    .line 79
    iget-object v2, p1, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 80
    .line 81
    invoke-virtual {v2, v3}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->enableCache(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 82
    .line 83
    .line 84
    if-eqz p0, :cond_3

    .line 85
    .line 86
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 87
    .line 88
    .line 89
    move-result-wide v4

    .line 90
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    const-string v2, "time"

    .line 95
    .line 96
    invoke-virtual {p1, v2, p0}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/social/SocialBadgeResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/social/SocialBadgeResponse$Companion;

    .line 100
    .line 101
    invoke-virtual {p1}, Ltb/c$a;->a()Ltb/b;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iput-object p0, v0, LMb/d;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialBadgeResponse$Companion;

    .line 106
    .line 107
    iput v3, v0, LMb/d;->c:I

    .line 108
    .line 109
    invoke-static {p1, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-ne p1, v1, :cond_4

    .line 114
    .line 115
    return-object v1

    .line 116
    :cond_4
    :goto_1
    check-cast p1, Ltb/f;

    .line 117
    .line 118
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/social/SocialBadgeResponse$Companion;->toSocialBadgeResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialBadgeResponse;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0
.end method

.method public static final c(Ljava/lang/String;ZLgi/c;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p2, LMb/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LMb/e;

    .line 7
    .line 8
    iget v1, v0, LMb/e;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LMb/e;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/e;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LMb/e;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/e;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LMb/e;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse$Companion;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p2}, LG4/f;->b(Ljava/lang/Object;)Ltb/c$a;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    const-string v2, "musicFriends/socialProfile"

    .line 55
    .line 56
    iput-object v2, p2, Ltb/c$a;->a:Ljava/lang/String;

    .line 57
    .line 58
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 59
    .line 60
    invoke-virtual {p2, v2}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 61
    .line 62
    .line 63
    const-string v2, "v"

    .line 64
    .line 65
    const-string v4, "1"

    .line 66
    .line 67
    invoke-virtual {p2, v2, v4}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const-string v2, "includeHiddenEngagement"

    .line 75
    .line 76
    invoke-virtual {p2, v2, p1}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iput-boolean v3, p2, Ltb/c$a;->f:Z

    .line 80
    .line 81
    if-eqz p0, :cond_3

    .line 82
    .line 83
    const-string p1, "handle"

    .line 84
    .line 85
    invoke-virtual {p2, p1, p0}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse$Companion;

    .line 89
    .line 90
    invoke-virtual {p2}, Ltb/c$a;->a()Ltb/b;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    iput-object p0, v0, LMb/e;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse$Companion;

    .line 95
    .line 96
    iput v3, v0, LMb/e;->c:I

    .line 97
    .line 98
    invoke-static {p1, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    if-ne p2, v1, :cond_4

    .line 103
    .line 104
    return-object v1

    .line 105
    :cond_4
    :goto_1
    check-cast p2, Ltb/f;

    .line 106
    .line 107
    invoke-static {p2}, LH1/n;->i(Ltb/f;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, p2}, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse$Companion;->toSocialProfileResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    return-object p0
.end method

.method public static final d(Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p0, LMb/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LMb/f;

    .line 7
    .line 8
    iget v1, v0, LMb/f;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LMb/f;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/f;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LMb/f;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/f;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object v0, v0, LMb/f;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse$Companion;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "musicFriends/getListeningToSettings"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 67
    .line 68
    .line 69
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 70
    .line 71
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    iput-object p0, v0, LMb/f;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse$Companion;

    .line 76
    .line 77
    iput v3, v0, LMb/f;->c:I

    .line 78
    .line 79
    invoke-static {v2, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    if-ne v0, v1, :cond_3

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_3
    move-object v5, v0

    .line 87
    move-object v0, p0

    .line 88
    move-object p0, v5

    .line 89
    :goto_1
    check-cast p0, Ltb/f;

    .line 90
    .line 91
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse$Companion;->toSocialProfileAdditionalSettingsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileAdditionalSettingsResponse;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0
.end method

.method public static final e(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LMb/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LMb/g;

    .line 7
    .line 8
    iget v1, v0, LMb/g;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LMb/g;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/g;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LMb/g;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/g;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LMb/g;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse$Companion;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, LG4/f;->b(Ljava/lang/Object;)Ltb/c$a;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string v2, "musicFriends/followRequests"

    .line 55
    .line 56
    iput-object v2, p1, Ltb/c$a;->a:Ljava/lang/String;

    .line 57
    .line 58
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 59
    .line 60
    invoke-virtual {p1, v2}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 61
    .line 62
    .line 63
    iput-boolean v3, p1, Ltb/c$a;->f:Z

    .line 64
    .line 65
    if-eqz p0, :cond_3

    .line 66
    .line 67
    const-string v2, "offsetId"

    .line 68
    .line 69
    invoke-virtual {p1, v2, p0}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :cond_3
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse$Companion;

    .line 73
    .line 74
    invoke-virtual {p1}, Ltb/c$a;->a()Ltb/b;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iput-object p0, v0, LMb/g;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse$Companion;

    .line 79
    .line 80
    iput v3, v0, LMb/g;->c:I

    .line 81
    .line 82
    invoke-static {p1, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-ne p1, v1, :cond_4

    .line 87
    .line 88
    return-object v1

    .line 89
    :cond_4
    :goto_1
    check-cast p1, Ltb/f;

    .line 90
    .line 91
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse$Companion;->toSocialProfileFollowRequestsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0
.end method

.method public static final f(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p2, LMb/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LMb/h;

    .line 7
    .line 8
    iget v1, v0, LMb/h;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LMb/h;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/h;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LMb/h;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/h;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LMb/h;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse$Companion;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p2, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    new-instance v4, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    const-string v5, "musicFriends/"

    .line 63
    .line 64
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    const-string v4, "keyName"

    .line 75
    .line 76
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iput-object p0, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 80
    .line 81
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 82
    .line 83
    invoke-virtual {v2, p0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 84
    .line 85
    .line 86
    sget-object p0, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 87
    .line 88
    invoke-virtual {p1, p0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    const-string p1, "getBytes(...)"

    .line 93
    .line 94
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2, p0}, Ltb/c$a;->b([B)V

    .line 98
    .line 99
    .line 100
    const-string p0, "Content-Type"

    .line 101
    .line 102
    const-string p1, "application/json; charset=UTF-8"

    .line 103
    .line 104
    invoke-virtual {v2, p0, p1}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 108
    .line 109
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    iput-object p2, v0, LMb/h;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse$Companion;

    .line 114
    .line 115
    iput v3, v0, LMb/h;->c:I

    .line 116
    .line 117
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    if-ne p0, v1, :cond_3

    .line 122
    .line 123
    return-object v1

    .line 124
    :cond_3
    move-object v6, p2

    .line 125
    move-object p2, p0

    .line 126
    move-object p0, v6

    .line 127
    :goto_1
    check-cast p2, Ltb/f;

    .line 128
    .line 129
    invoke-static {p2}, LH1/n;->i(Ltb/f;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, p2}, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse$Companion;->toSocialProfileFollowResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    return-object p0
.end method

.method public static final g(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LMb/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LMb/i;

    .line 7
    .line 8
    iget v1, v0, LMb/i;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LMb/i;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/i;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LMb/i;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/i;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LMb/i;->a:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "musicFriends/setListeningToSettings"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 67
    .line 68
    .line 69
    sget-object v4, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 70
    .line 71
    invoke-virtual {p0, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    const-string v4, "getBytes(...)"

    .line 76
    .line 77
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, p0}, Ltb/c$a;->b([B)V

    .line 81
    .line 82
    .line 83
    const-string p0, "Content-Type"

    .line 84
    .line 85
    const-string v4, "application/json; charset=UTF-8"

    .line 86
    .line 87
    invoke-virtual {v2, p0, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 91
    .line 92
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    iput-object p1, v0, LMb/i;->a:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 97
    .line 98
    iput v3, v0, LMb/i;->c:I

    .line 99
    .line 100
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    if-ne p0, v1, :cond_3

    .line 105
    .line 106
    return-object v1

    .line 107
    :cond_3
    move-object v5, p1

    .line 108
    move-object p1, p0

    .line 109
    move-object p0, v5

    .line 110
    :goto_1
    check-cast p1, Ltb/f;

    .line 111
    .line 112
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;->toBaseResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    return-object p0
.end method

.method public static final h(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LMb/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LMb/j;

    .line 7
    .line 8
    iget v1, v0, LMb/j;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LMb/j;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/j;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LMb/j;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/j;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LMb/j;->a:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "musicFriends/updateListeningToPreferences"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 67
    .line 68
    .line 69
    sget-object v4, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 70
    .line 71
    invoke-virtual {p0, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    const-string v4, "getBytes(...)"

    .line 76
    .line 77
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, p0}, Ltb/c$a;->b([B)V

    .line 81
    .line 82
    .line 83
    const-string p0, "Content-Type"

    .line 84
    .line 85
    const-string v4, "application/json; charset=UTF-8"

    .line 86
    .line 87
    invoke-virtual {v2, p0, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 91
    .line 92
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    iput-object p1, v0, LMb/j;->a:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 97
    .line 98
    iput v3, v0, LMb/j;->c:I

    .line 99
    .line 100
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    if-ne p0, v1, :cond_3

    .line 105
    .line 106
    return-object v1

    .line 107
    :cond_3
    move-object v5, p1

    .line 108
    move-object p1, p0

    .line 109
    move-object p0, v5

    .line 110
    :goto_1
    check-cast p1, Ltb/f;

    .line 111
    .line 112
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;->toBaseResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    return-object p0
.end method

.method public static final i(Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p0, LMb/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LMb/k;

    .line 7
    .line 8
    iget v1, v0, LMb/k;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LMb/k;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/k;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LMb/k;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/k;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object v0, v0, LMb/k;->a:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "musicFriends/offboard"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 67
    .line 68
    .line 69
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 70
    .line 71
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    iput-object p0, v0, LMb/k;->a:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 76
    .line 77
    iput v3, v0, LMb/k;->c:I

    .line 78
    .line 79
    invoke-static {v2, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    if-ne v0, v1, :cond_3

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_3
    move-object v5, v0

    .line 87
    move-object v0, p0

    .line 88
    move-object p0, v5

    .line 89
    :goto_1
    check-cast p0, Ltb/f;

    .line 90
    .line 91
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;->toBaseResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0
.end method

.method public static final j(Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p0, LMb/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LMb/l;

    .line 7
    .line 8
    iget v1, v0, LMb/l;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LMb/l;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/l;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LMb/l;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/l;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object v0, v0, LMb/l;->a:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "musicFriends/onboard"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 67
    .line 68
    .line 69
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 70
    .line 71
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    iput-object p0, v0, LMb/l;->a:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 76
    .line 77
    iput v3, v0, LMb/l;->c:I

    .line 78
    .line 79
    invoke-static {v2, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    if-ne v0, v1, :cond_3

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_3
    move-object v5, v0

    .line 87
    move-object v0, p0

    .line 88
    move-object p0, v5

    .line 89
    :goto_1
    check-cast p0, Ltb/f;

    .line 90
    .line 91
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;->toBaseResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0
.end method

.method public static final k(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LMb/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LMb/m;

    .line 7
    .line 8
    iget v1, v0, LMb/m;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LMb/m;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/m;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LMb/m;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/m;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LMb/m;->a:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, p0}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 64
    .line 65
    invoke-virtual {v2, p0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 66
    .line 67
    .line 68
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 69
    .line 70
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    iput-object p1, v0, LMb/m;->a:Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;

    .line 75
    .line 76
    iput v3, v0, LMb/m;->c:I

    .line 77
    .line 78
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-ne p0, v1, :cond_3

    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_3
    move-object v4, p1

    .line 86
    move-object p1, p0

    .line 87
    move-object p0, v4

    .line 88
    :goto_1
    check-cast p1, Ltb/f;

    .line 89
    .line 90
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;->toBaseResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0
.end method

.method public static final l(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LMb/n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LMb/n;

    .line 7
    .line 8
    iget v1, v0, LMb/n;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LMb/n;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/n;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LMb/n;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/n;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LMb/n;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse$Companion;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "musicFriends/followRequest"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 67
    .line 68
    .line 69
    sget-object v4, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 70
    .line 71
    invoke-virtual {p0, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    const-string v4, "getBytes(...)"

    .line 76
    .line 77
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, p0}, Ltb/c$a;->b([B)V

    .line 81
    .line 82
    .line 83
    const-string p0, "Content-Type"

    .line 84
    .line 85
    const-string v4, "application/json; charset=UTF-8"

    .line 86
    .line 87
    invoke-virtual {v2, p0, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 91
    .line 92
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    iput-object p1, v0, LMb/n;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse$Companion;

    .line 97
    .line 98
    iput v3, v0, LMb/n;->c:I

    .line 99
    .line 100
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    if-ne p0, v1, :cond_3

    .line 105
    .line 106
    return-object v1

    .line 107
    :cond_3
    move-object v5, p1

    .line 108
    move-object p1, p0

    .line 109
    move-object p0, v5

    .line 110
    :goto_1
    check-cast p1, Ltb/f;

    .line 111
    .line 112
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse$Companion;->toSocialProfileFollowResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    return-object p0
.end method

.method public static final m(Lgi/c;Ljava/lang/String;[B)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p0, LMb/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LMb/o;

    .line 7
    .line 8
    iget v1, v0, LMb/o;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LMb/o;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LMb/o;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LMb/o;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LMb/o;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, LMb/o;->a:Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse$Companion;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "directUploaderRichPostImage"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2, p2}, Ltb/c$a;->b([B)V

    .line 70
    .line 71
    .line 72
    const-string v4, "Content-Type"

    .line 73
    .line 74
    const-string v5, "image/png"

    .line 75
    .line 76
    invoke-virtual {v2, v4, v5}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    array-length p2, p2

    .line 80
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    const-string v4, "Content-Length"

    .line 85
    .line 86
    invoke-virtual {v2, v4, p2}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string p2, "X-Original-Filename"

    .line 90
    .line 91
    invoke-virtual {v2, p2, p1}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iput-boolean v3, v2, Ltb/c$a;->f:Z

    .line 95
    .line 96
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    iput-object p0, v0, LMb/o;->a:Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse$Companion;

    .line 101
    .line 102
    iput v3, v0, LMb/o;->c:I

    .line 103
    .line 104
    invoke-static {p1, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    if-ne p1, v1, :cond_3

    .line 109
    .line 110
    return-object v1

    .line 111
    :cond_3
    move-object v6, p1

    .line 112
    move-object p1, p0

    .line 113
    move-object p0, v6

    .line 114
    :goto_1
    check-cast p0, Ltb/f;

    .line 115
    .line 116
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse$Companion;->toProfileImageUpdateResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    return-object p0
.end method
