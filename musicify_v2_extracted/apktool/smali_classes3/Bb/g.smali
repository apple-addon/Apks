.class public final LBb/g;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p0, LBb/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LBb/a;

    .line 7
    .line 8
    iget v1, v0, LBb/a;->c:I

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
    iput v1, v0, LBb/a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LBb/a;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LBb/a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LBb/a;->c:I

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
    iget-object v0, v0, LBb/a;->a:Lcom/apple/android/music/storeapi/model/responses/update/SoftwareUpdatesResponse$Companion;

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
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/update/SoftwareUpdatesResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/update/SoftwareUpdatesResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "android-app-versions"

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
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iput-object p0, v0, LBb/a;->a:Lcom/apple/android/music/storeapi/model/responses/update/SoftwareUpdatesResponse$Companion;

    .line 74
    .line 75
    iput v3, v0, LBb/a;->c:I

    .line 76
    .line 77
    invoke-static {v2, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-ne v0, v1, :cond_3

    .line 82
    .line 83
    return-object v1

    .line 84
    :cond_3
    move-object v5, v0

    .line 85
    move-object v0, p0

    .line 86
    move-object p0, v5

    .line 87
    :goto_1
    check-cast p0, Ltb/f;

    .line 88
    .line 89
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/model/responses/update/SoftwareUpdatesResponse$Companion;->toSoftwareUpdatesResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/update/SoftwareUpdatesResponse;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
.end method

.method public static final b(Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p0, LBb/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LBb/b;

    .line 7
    .line 8
    iget v1, v0, LBb/b;->c:I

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
    iput v1, v0, LBb/b;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LBb/b;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LBb/b;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LBb/b;->c:I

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
    iget-object v0, v0, LBb/b;->a:Lcom/apple/android/music/storeapi/model/responses/connect/FollowRecommendationsResponse$Companion;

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
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/connect/FollowRecommendationsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/connect/FollowRecommendationsResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "musicConnect/recommendedEntities"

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
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iput-object p0, v0, LBb/b;->a:Lcom/apple/android/music/storeapi/model/responses/connect/FollowRecommendationsResponse$Companion;

    .line 74
    .line 75
    iput v3, v0, LBb/b;->c:I

    .line 76
    .line 77
    invoke-static {v2, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-ne v0, v1, :cond_3

    .line 82
    .line 83
    return-object v1

    .line 84
    :cond_3
    move-object v5, v0

    .line 85
    move-object v0, p0

    .line 86
    move-object p0, v5

    .line 87
    :goto_1
    check-cast p0, Ltb/f;

    .line 88
    .line 89
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/model/responses/connect/FollowRecommendationsResponse$Companion;->toFollowRecommendationsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/connect/FollowRecommendationsResponse;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
.end method

.method public static final c(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p3, LBb/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LBb/c;

    .line 7
    .line 8
    iget v1, v0, LBb/c;->b:I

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
    iput v1, v0, LBb/c;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LBb/c;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LBb/c;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LBb/c;->b:I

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
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p3, Ltb/c$a;

    .line 52
    .line 53
    invoke-direct {p3}, Ltb/c$a;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p3, p0}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 60
    .line 61
    invoke-virtual {p3, p0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p3, p1}, Ltb/c$a;->h(Ljava/util/HashMap;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p3, p2}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p3}, Ltb/c$a;->a()Ltb/b;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    iput v3, v0, LBb/c;->b:I

    .line 75
    .line 76
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    if-ne p3, v1, :cond_3

    .line 81
    .line 82
    return-object v1

    .line 83
    :cond_3
    :goto_1
    check-cast p3, Ltb/f;

    .line 84
    .line 85
    invoke-static {p3}, LH1/n;->i(Ltb/f;)V

    .line 86
    .line 87
    .line 88
    iget-object p0, p3, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    if-nez p0, :cond_4

    .line 95
    .line 96
    const-string p0, ""

    .line 97
    .line 98
    :cond_4
    return-object p0
.end method

.method public static final d(Lgi/c;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p0, LBb/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LBb/d;

    .line 7
    .line 8
    iget v1, v0, LBb/d;->c:I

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
    iput v1, v0, LBb/d;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LBb/d;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LBb/d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LBb/d;->c:I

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
    iget-object v0, v0, LBb/d;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSuggestedHandlesResponse$Companion;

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
    invoke-static {p0}, LG4/f;->b(Ljava/lang/Object;)Ltb/c$a;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    const-string v2, "musicSubscription/profile-suggested-handle"

    .line 55
    .line 56
    iput-object v2, p0, Ltb/c$a;->a:Ljava/lang/String;

    .line 57
    .line 58
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 59
    .line 60
    invoke-virtual {p0, v2}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 61
    .line 62
    .line 63
    sget-object v2, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSuggestedHandlesResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSuggestedHandlesResponse$Companion;

    .line 64
    .line 65
    invoke-virtual {p0}, Ltb/c$a;->a()Ltb/b;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    iput-object v2, v0, LBb/d;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSuggestedHandlesResponse$Companion;

    .line 70
    .line 71
    iput v3, v0, LBb/d;->c:I

    .line 72
    .line 73
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    if-ne p0, v1, :cond_3

    .line 78
    .line 79
    return-object v1

    .line 80
    :cond_3
    move-object v0, v2

    .line 81
    :goto_1
    check-cast p0, Ltb/f;

    .line 82
    .line 83
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSuggestedHandlesResponse$Companion;->toSocialProfileSuggestedHandlesResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSuggestedHandlesResponse;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0
.end method

.method public static final e(Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p0, LBb/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LBb/e;

    .line 7
    .line 8
    iget v1, v0, LBb/e;->c:I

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
    iput v1, v0, LBb/e;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LBb/e;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LBb/e;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LBb/e;->c:I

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
    iget-object v0, v0, LBb/e;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse$Companion;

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
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "musicFriends/getPrivateSocialPlaylists"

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
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iput-object p0, v0, LBb/e;->a:Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse$Companion;

    .line 74
    .line 75
    iput v3, v0, LBb/e;->c:I

    .line 76
    .line 77
    invoke-static {v2, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-ne v0, v1, :cond_3

    .line 82
    .line 83
    return-object v1

    .line 84
    :cond_3
    move-object v5, v0

    .line 85
    move-object v0, p0

    .line 86
    move-object p0, v5

    .line 87
    :goto_1
    check-cast p0, Ltb/f;

    .line 88
    .line 89
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse$Companion;->toSocialPlaylistResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
.end method

.method public static final f(Lgi/c;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p0, LBb/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LBb/f;

    .line 7
    .line 8
    iget v1, v0, LBb/f;->b:I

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
    iput v1, v0, LBb/f;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LBb/f;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LBb/f;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LBb/f;->b:I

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
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, Ltb/c$a;

    .line 52
    .line 53
    invoke-direct {p0}, Ltb/c$a;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p1}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sget-object p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, p3}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 65
    .line 66
    .line 67
    if-eqz p2, :cond_3

    .line 68
    .line 69
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 70
    .line 71
    invoke-virtual {p2, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    const-string p2, "getBytes(...)"

    .line 76
    .line 77
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    const/4 p1, 0x0

    .line 82
    new-array p1, p1, [B

    .line 83
    .line 84
    :goto_1
    invoke-virtual {p0, p1}, Ltb/c$a;->b([B)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Ltb/c$a;->a()Ltb/b;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    iput v3, v0, LBb/f;->b:I

    .line 92
    .line 93
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    if-ne p0, v1, :cond_4

    .line 98
    .line 99
    return-object v1

    .line 100
    :cond_4
    :goto_2
    check-cast p0, Ltb/f;

    .line 101
    .line 102
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 103
    .line 104
    .line 105
    iget-object p0, p0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    if-nez p0, :cond_5

    .line 112
    .line 113
    const-string p0, ""

    .line 114
    .line 115
    :cond_5
    return-object p0
.end method
