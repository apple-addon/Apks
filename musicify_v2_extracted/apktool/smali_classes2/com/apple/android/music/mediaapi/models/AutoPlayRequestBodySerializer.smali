.class public final Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\r\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;",
        "Lbk/c;",
        "Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;",
        "<init>",
        "()V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;)V",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [Ldk/e;

    .line 10
    .line 11
    const-string v2, "AutoPlayRequestBody"

    .line 12
    .line 13
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    new-instance v6, Ldk/a;

    .line 20
    .line 21
    invoke-direct {v6, v2}, Ldk/a;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v6}, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;->descriptor$lambda$0(Ldk/a;)Lkotlin/Unit;

    .line 25
    .line 26
    .line 27
    new-instance v1, Ldk/f;

    .line 28
    .line 29
    sget-object v3, Ldk/j$a;->a:Ldk/j$a;

    .line 30
    .line 31
    iget-object v4, v6, Ldk/a;->c:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-static {v0}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-direct/range {v1 .. v6}, Ldk/f;-><init>(Ljava/lang/String;Ldk/i;ILjava/util/List;Ldk/a;)V

    .line 42
    .line 43
    .line 44
    sput-object v1, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;->descriptor:Ldk/e;

    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 48
    .line 49
    const-string v1, "Blank serial names are prohibited"

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0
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

.method private static final descriptor$lambda$0(Ldk/a;)Lkotlin/Unit;
    .locals 3

    .line 1
    const-string v0, "$this$buildClassSerialDescriptor"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lgk/l;->Companion:Lgk/l$a;

    .line 7
    .line 8
    invoke-virtual {v0}, Lgk/l$a;->serializer()Lbk/c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "element"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lfk/d;

    .line 18
    .line 19
    invoke-interface {v0}, Lbk/j;->getDescriptor()Ldk/e;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {v1, v0}, Lfk/d;-><init>(Ldk/e;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "data"

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-virtual {p0, v0, v1, v2}, Ldk/a;->a(Ljava/lang/String;Ldk/e;Z)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method

.method private static final serialize$lambda$8$lambda$7(Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;Lgk/e;)Lkotlin/Unit;
    .locals 2

    .line 1
    const-string v0, "$this$putJsonArray"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;->getData()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/Iterable;

    .line 11
    .line 12
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 27
    .line 28
    new-instance v1, Lgk/z;

    .line 29
    .line 30
    invoke-direct {v1}, Lgk/z;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1}, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;->serialize$lambda$8$lambda$7$lambda$6$lambda$5(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgk/z;)Lkotlin/Unit;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Lgk/z;->a()Lgk/y;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p1, v0}, Lgk/e;->a(Lgk/l;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method

.method private static final serialize$lambda$8$lambda$7$lambda$6$lambda$5(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgk/z;)Lkotlin/Unit;
    .locals 3

    .line 1
    const-string v0, "$this$addJsonObject"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, ""

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    move-object v0, v1

    .line 15
    :cond_0
    const-string v2, "id"

    .line 16
    .line 17
    invoke-static {p1, v2, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move-object v1, v0

    .line 28
    :goto_0
    const-string v0, "type"

    .line 29
    .line 30
    invoke-static {p1, v0, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    new-instance v0, Lgk/z;

    .line 46
    .line 47
    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-static {p0, v0}, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;->serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgk/z;)Lkotlin/Unit;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const-string v0, "meta"

    .line 58
    .line 59
    invoke-virtual {p1, p0, v0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 60
    .line 61
    .line 62
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method

.method private static final serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgk/z;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$putJsonObject"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lgk/z;

    .line 7
    .line 8
    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v0}, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;->serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgk/z;)Lkotlin/Unit;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "container"

    .line 19
    .line 20
    invoke-virtual {p1, p0, v0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method

.method private static final serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgk/z;)Lkotlin/Unit;
    .locals 3

    .line 1
    const-string v0, "$this$putJsonObject"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, ""

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    move-object v0, v1

    .line 15
    :cond_0
    const-string v2, "id"

    .line 16
    .line 17
    invoke-static {p1, v2, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-nez p0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move-object v1, p0

    .line 28
    :goto_0
    const-string p0, "type"

    .line 29
    .line 30
    invoke-static {p1, p0, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method


# virtual methods
.method public deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;
    .locals 0

    const-string p0, "decoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance p0, Lai/o;

    .line 3
    const-string p1, "Not needed"

    invoke-direct {p0, p1}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 4
    throw p0
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;)V
    .locals 1

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p0, p1, Lgk/p;

    if-eqz p0, :cond_0

    check-cast p1, Lgk/p;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    .line 3
    new-instance p0, Lgk/z;

    invoke-direct {p0}, Lgk/z;-><init>()V

    .line 4
    new-instance v0, Lgk/e;

    invoke-direct {v0}, Lgk/e;-><init>()V

    .line 5
    invoke-static {p2, v0}, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;->serialize$lambda$8$lambda$7(Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;Lgk/e;)Lkotlin/Unit;

    .line 6
    invoke-virtual {v0}, Lgk/e;->b()Lgk/d;

    move-result-object p2

    .line 7
    const-string v0, "data"

    invoke-virtual {p0, p2, v0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 8
    invoke-virtual {p0}, Lgk/z;->a()Lgk/y;

    move-result-object p0

    .line 9
    invoke-interface {p1, p0}, Lgk/p;->E(Lgk/l;)V

    return-void

    .line 10
    :cond_1
    new-instance p0, Lbk/i;

    .line 11
    const-string p1, "This serializer can only be used with JSON"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 12
    throw p0
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;)V

    return-void
.end method
