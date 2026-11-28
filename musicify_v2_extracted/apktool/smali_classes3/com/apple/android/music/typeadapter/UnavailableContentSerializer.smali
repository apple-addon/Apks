.class public final Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Ljava/util/List<",
        "+",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;",
        "Lbk/c;",
        "",
        "",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Ljava/util/List;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Ljava/util/List;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "SV_DataModel_release"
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
.field public static final INSTANCE:Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;->INSTANCE:Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [Ldk/e;

    .line 10
    .line 11
    const-string v1, "UnavailableContent"

    .line 12
    .line 13
    invoke-static {v1, v0}, Ldk/h;->b(Ljava/lang/String;[Ldk/e;)Ldk/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;->descriptor:Ldk/e;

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
.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;->deserialize(Lek/c;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public deserialize(Lek/c;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lek/c;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string p0, "decoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p0, p1, Lgk/k;

    if-eqz p0, :cond_0

    check-cast p1, Lgk/k;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_6

    .line 3
    invoke-interface {p1}, Lgk/k;->A()Lgk/l;

    move-result-object p0

    .line 4
    instance-of p1, p0, Lgk/w;

    sget-object v0, Lbi/x;->a:Lbi/x;

    if-eqz p1, :cond_1

    return-object v0

    .line 5
    :cond_1
    instance-of p1, p0, Lgk/y;

    if-nez p1, :cond_2

    return-object v0

    .line 6
    :cond_2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    check-cast p0, Lgk/y;

    .line 8
    iget-object p0, p0, Lgk/y;->a:Ljava/util/Map;

    .line 9
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    .line 10
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_3
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgk/l;

    .line 11
    instance-of v2, v0, Lgk/B;

    if-eqz v2, :cond_3

    check-cast v0, Lgk/B;

    invoke-static {v0}, Lgk/m;->i(Lgk/B;)Ljava/lang/Integer;

    move-result-object v0

    if-nez v0, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_3

    .line 12
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_5
    return-object p1

    .line 13
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This serializer can only be used with JSON"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/util/List;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;->serialize(Lek/d;Ljava/util/List;)V

    return-void
.end method

.method public serialize(Lek/d;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lek/d;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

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
    new-instance p0, Lgk/y;

    sget-object p2, Lbi/y;->a:Lbi/y;

    invoke-direct {p0, p2}, Lgk/y;-><init>(Ljava/util/Map;)V

    invoke-interface {p1, p0}, Lgk/p;->E(Lgk/l;)V

    return-void

    .line 4
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This serializer can only be used with JSON"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
