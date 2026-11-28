.class public final Lkb/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lkb/h;

.field public static final b:Lcom/google/gson/Gson;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lkb/h;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lkb/h;->a:Lkb/h;

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/model/serialization/GsonFactory;->createGson()Lcom/google/gson/Gson;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Lkb/h;->b:Lcom/google/gson/Gson;

    .line 13
    .line 14
    return-void
.end method

.method public static a(Lcom/apple/android/music/storeapi/model/responses/connect/FollowRecommendationsResponse;)Lcom/apple/android/music/model/FollowRecommendationsResponse;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lkb/h;->b:Lcom/google/gson/Gson;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-class v1, Lcom/apple/android/music/model/FollowRecommendationsResponse;

    .line 13
    .line 14
    invoke-virtual {v0, p0, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "fromJson(...)"

    .line 19
    .line 20
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast p0, Lcom/apple/android/music/model/FollowRecommendationsResponse;

    .line 24
    .line 25
    return-object p0
.end method

.method public static b(Lcom/apple/android/music/storeapi/model/responses/connect/FollowsResponse;)Lcom/apple/android/music/model/FollowsResponse;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lkb/h;->b:Lcom/google/gson/Gson;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-class v1, Lcom/apple/android/music/model/FollowsResponse;

    .line 13
    .line 14
    invoke-virtual {v0, p0, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "fromJson(...)"

    .line 19
    .line 20
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast p0, Lcom/apple/android/music/model/FollowsResponse;

    .line 24
    .line 25
    return-object p0
.end method
