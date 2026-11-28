.class public final synthetic Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;",
        "",
        "Lbk/c;",
        "childSerializers",
        "()[Lbk/c;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse"

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 14
    .line 15
    .line 16
    const-string v0, "results"

    .line 17
    .line 18
    invoke-virtual {v1, v0, v3}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 19
    .line 20
    .line 21
    sput-object v1, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$$serializer;->descriptor:Ldk/e;

    .line 22
    .line 23
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final childSerializers()[Lbk/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results$$serializer;

    .line 2
    .line 3
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v0, 0x1

    .line 8
    new-array v0, v0, [Lbk/c;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    aput-object p0, v0, v1

    .line 12
    .line 13
    return-object v0
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;
    .locals 8

    const-string p0, "decoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object p1

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    move v3, v0

    move v4, v1

    move-object v5, v2

    :goto_0
    if-eqz v3, :cond_2

    invoke-interface {p1, p0}, Lek/a;->v0(Ldk/e;)I

    move-result v6

    const/4 v7, -0x1

    if-eq v6, v7, :cond_1

    if-nez v6, :cond_0

    sget-object v4, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results$$serializer;

    invoke-interface {p1, p0, v1, v4, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;

    move v4, v0

    goto :goto_0

    :cond_0
    new-instance p0, Lbk/k;

    invoke-direct {p0, v6}, Lbk/k;-><init>(I)V

    throw p0

    :cond_1
    move v3, v1

    goto :goto_0

    :cond_2
    invoke-interface {p1, p0}, Lek/a;->c(Ldk/e;)V

    new-instance p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;

    invoke-direct {p0, v4, v5, v2}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;-><init>(ILcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;Lfk/k0;)V

    return-object p0
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;->write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$$serializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;)V

    return-void
.end method

.method public bridge synthetic typeParametersSerializers()[Lbk/c;
    .locals 0

    .line 1
    sget-object p0, Lfk/c0;->a:[Lbk/c;

    .line 2
    .line 3
    return-object p0
.end method
