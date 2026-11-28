.class public final Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001a\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;",
        "Lbk/c;",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "delegate",
        "Lbk/c;",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;

.field private static final delegate:Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lbk/c<",
            "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
            ">;"
        }
    .end annotation
.end field

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;->serializer()Lbk/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;->delegate:Lbk/c;

    .line 15
    .line 16
    invoke-interface {v0}, Lbk/j;->getDescriptor()Ldk/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "<this>"

    .line 21
    .line 22
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0}, Ldk/e;->b()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v1, Lfk/j0;

    .line 33
    .line 34
    invoke-direct {v1, v0}, Lfk/j0;-><init>(Ldk/e;)V

    .line 35
    .line 36
    .line 37
    move-object v0, v1

    .line 38
    :goto_0
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;->descriptor:Ldk/e;

    .line 39
    .line 40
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
.method public deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 4

    const-string p0, "decoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p0, p1, Lgk/k;

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    check-cast p1, Lgk/k;

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-nez p1, :cond_1

    goto/16 :goto_3

    .line 3
    :cond_1
    invoke-interface {p1}, Lgk/k;->A()Lgk/l;

    move-result-object p0

    .line 4
    instance-of v1, p0, Lgk/y;

    if-eqz v1, :cond_2

    .line 5
    move-object v1, p0

    check-cast v1, Ljava/util/Map;

    const-string v2, "url"

    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-interface {p1}, Lgk/k;->g()Lgk/c;

    move-result-object p1

    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;->delegate:Lbk/c;

    invoke-virtual {p1, v0, p0}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    return-object p0

    .line 6
    :cond_2
    instance-of v1, p0, Lgk/d;

    if-nez v1, :cond_3

    goto :goto_3

    .line 7
    :cond_3
    check-cast p0, Lgk/d;

    .line 8
    iget-object p0, p0, Lgk/d;->a:Ljava/util/List;

    .line 9
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    .line 10
    :cond_4
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lgk/l;

    .line 11
    instance-of v2, v1, Lgk/y;

    if-eqz v2, :cond_4

    .line 12
    check-cast v1, Lgk/y;

    const-string v2, "content"

    invoke-virtual {v1, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lgk/l;

    if-nez v1, :cond_5

    goto :goto_1

    .line 13
    :cond_5
    instance-of v2, v1, Lgk/d;

    if-eqz v2, :cond_4

    .line 14
    check-cast v1, Lgk/d;

    .line 15
    iget-object v1, v1, Lgk/d;->a:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    .line 16
    :cond_6
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lgk/l;

    .line 17
    instance-of v3, v2, Lgk/y;

    if-eqz v3, :cond_6

    .line 18
    check-cast v2, Lgk/y;

    const-string v3, "artwork"

    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lgk/l;

    if-nez v2, :cond_7

    goto :goto_2

    .line 19
    :cond_7
    instance-of v3, v2, Lgk/y;

    if-eqz v3, :cond_6

    .line 20
    invoke-interface {p1}, Lgk/k;->g()Lgk/c;

    move-result-object p0

    sget-object p1, Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;->delegate:Lbk/c;

    invoke-virtual {p0, p1, v2}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    return-object p0

    :cond_8
    :goto_3
    return-object v0
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_0

    .line 2
    invoke-interface {p1}, Lek/d;->b0()V

    return-void

    :cond_0
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;->delegate:Lbk/c;

    invoke-interface {p0, p1, p2}, Lbk/j;->serialize(Lek/d;Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V

    return-void
.end method
