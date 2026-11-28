.class public final Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lcom/apple/android/music/mediaapi/models/internals/Description;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\r\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;",
        "Lbk/c;",
        "Lcom/apple/android/music/mediaapi/models/internals/Description;",
        "<init>",
        "()V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Description;",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Description;)V",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [Ldk/e;

    .line 10
    .line 11
    const-string v2, "Description"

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
    invoke-static {v6}, Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;->descriptor$lambda$0(Ldk/a;)Lkotlin/Unit;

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
    sput-object v1, Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;->descriptor:Ldk/e;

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
    .locals 4

    .line 1
    const-string v0, "$this$buildClassSerialDescriptor"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 7
    .line 8
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Lbk/j;->getDescriptor()Ldk/e;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "standard"

    .line 17
    .line 18
    const/4 v3, 0x4

    .line 19
    invoke-static {p0, v2, v1, v3}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Lbk/j;->getDescriptor()Ldk/e;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "short"

    .line 31
    .line 32
    invoke-static {p0, v1, v0, v3}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method


# virtual methods
.method public deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Description;
    .locals 3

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
    if-eqz p1, :cond_7

    .line 3
    invoke-interface {p1}, Lgk/k;->A()Lgk/l;

    move-result-object p0

    .line 4
    instance-of p1, p0, Lgk/B;

    if-eqz p1, :cond_1

    .line 5
    new-instance p1, Lcom/apple/android/music/mediaapi/models/internals/Description;

    check-cast p0, Lgk/B;

    invoke-virtual {p0}, Lgk/B;->d()Ljava/lang/String;

    move-result-object p0

    const/4 v1, 0x2

    invoke-direct {p1, p0, v0, v1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Description;-><init>(Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    return-object p1

    .line 6
    :cond_1
    instance-of p1, p0, Lgk/y;

    if-eqz p1, :cond_6

    .line 7
    new-instance p1, Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 8
    invoke-static {p0}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v1

    const-string v2, "standard"

    invoke-virtual {v1, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lgk/l;

    if-eqz v1, :cond_3

    invoke-static {v1}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object v1

    .line 9
    instance-of v2, v1, Lgk/w;

    if-eqz v2, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :cond_3
    :goto_1
    move-object v1, v0

    .line 10
    :goto_2
    invoke-static {p0}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object p0

    const-string v2, "short"

    invoke-virtual {p0, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lgk/l;

    if-eqz p0, :cond_5

    invoke-static {p0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object p0

    .line 11
    instance-of v2, p0, Lgk/w;

    if-eqz v2, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p0}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v0

    .line 12
    :cond_5
    :goto_3
    invoke-direct {p1, v1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Description;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object p1

    .line 13
    :cond_6
    new-instance p0, Lcom/apple/android/music/mediaapi/models/internals/Description;

    const/4 p1, 0x3

    invoke-direct {p0, v0, v0, p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Description;-><init>(Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    return-object p0

    .line 14
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Expected JSON decoder"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Description;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Description;)V
    .locals 2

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
    if-eqz p1, :cond_3

    .line 3
    new-instance p0, Lgk/z;

    invoke-direct {p0}, Lgk/z;-><init>()V

    .line 4
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Description;->getStandard()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string v1, "standard"

    invoke-static {p0, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    :cond_1
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Description;->getShort()Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_2

    const-string v0, "short"

    invoke-static {p0, v0, p2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    :cond_2
    invoke-virtual {p0}, Lgk/z;->a()Lgk/y;

    move-result-object p0

    .line 7
    invoke-interface {p1, p0}, Lgk/p;->E(Lgk/l;)V

    return-void

    .line 8
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Expected JSON encoder"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Description;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Description;)V

    return-void
.end method
