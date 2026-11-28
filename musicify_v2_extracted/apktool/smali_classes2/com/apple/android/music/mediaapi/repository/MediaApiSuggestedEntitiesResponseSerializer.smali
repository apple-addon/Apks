.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;",
        "Lbk/c;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [Ldk/e;

    .line 10
    .line 11
    const-string v1, "MediaApiSuggestedEntitiesResponse"

    .line 12
    .line 13
    invoke-static {v1, v0}, Ldk/h;->b(Ljava/lang/String;[Ldk/e;)Ldk/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;->descriptor:Ldk/e;

    .line 18
    .line 19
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
.method public deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;
    .locals 8

    const/4 p0, 0x1

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p1, Lgk/k;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Lgk/k;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_4

    .line 3
    invoke-interface {p1}, Lgk/k;->A()Lgk/l;

    move-result-object v0

    .line 4
    invoke-static {v0}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v0

    .line 5
    const-string v2, "results"

    invoke-virtual {v0, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgk/l;

    if-eqz v0, :cond_1

    invoke-static {v0}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v0

    const-string v2, "suggested"

    invoke-virtual {v0, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgk/l;

    if-eqz v0, :cond_1

    invoke-static {v0}, Lgk/m;->j(Lgk/l;)Lgk/d;

    move-result-object v0

    goto :goto_1

    :cond_1
    move-object v0, v1

    .line 6
    :goto_1
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    invoke-direct {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    if-eqz v0, :cond_3

    .line 7
    iget-object v0, v0, Lgk/d;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    .line 8
    new-array v3, v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    const/4 v4, 0x0

    :goto_2
    if-ge v4, v1, :cond_2

    .line 9
    invoke-interface {p1}, Lgk/k;->g()Lgk/c;

    move-result-object v5

    sget-object v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;->serializer()Lbk/c;

    move-result-object v6

    .line 10
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lgk/l;

    .line 11
    invoke-virtual {v5, v6, v7}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    move-result-object v5

    aput-object v5, v3, v4

    add-int/2addr v4, p0

    goto :goto_2

    :cond_2
    move-object v1, v3

    .line 12
    :cond_3
    invoke-virtual {v2, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 13
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;

    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;-><init>()V

    .line 14
    const-class v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;

    .line 15
    const-string v1, "suggestedEntities"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    .line 16
    invoke-virtual {v0, p0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 17
    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    .line 18
    :cond_4
    new-instance p0, Lbk/i;

    .line 19
    const-string p1, "This serializer can only be used with JSON"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public serialize(Lek/d;Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance p0, Lai/o;

    .line 3
    const-string p1, "Implementation not needed"

    invoke-direct {p0, p1}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 4
    throw p0
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;)V

    return-void
.end method
