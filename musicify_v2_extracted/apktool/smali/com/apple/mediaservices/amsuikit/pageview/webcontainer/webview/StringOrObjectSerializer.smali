.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\r\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR \u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0011\u0012\u0004\u0008\u0014\u0010\u0004\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;",
        "Lbk/c;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;",
        "<init>",
        "()V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;)V",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "getDescriptor$annotations",
        "AMSUIKit_release"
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
.field public static final $stable:I

.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;

    .line 7
    .line 8
    sget-object v0, Ldk/c$b;->a:Ldk/c$b;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    new-array v1, v1, [Ldk/e;

    .line 12
    .line 13
    new-instance v2, LVb/N;

    .line 14
    .line 15
    const/4 v3, 0x4

    .line 16
    invoke-direct {v2, v3}, LVb/N;-><init>(I)V

    .line 17
    .line 18
    .line 19
    const-string v3, "StringOrObject"

    .line 20
    .line 21
    invoke-static {v3, v0, v1, v2}, Ldk/h;->c(Ljava/lang/String;Ldk/i;[Ldk/e;Loi/l;)Ldk/f;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;->descriptor:Ldk/e;

    .line 26
    .line 27
    const/16 v0, 0x8

    .line 28
    .line 29
    sput v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;->$stable:I

    .line 30
    .line 31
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

.method public static synthetic getDescriptor$annotations()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public deserialize(Lek/c;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;
    .locals 2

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
    if-eqz p1, :cond_3

    .line 3
    invoke-interface {p1}, Lgk/k;->A()Lgk/l;

    move-result-object p0

    .line 4
    instance-of v0, p0, Lgk/B;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, Lgk/B;

    invoke-virtual {v0}, Lgk/B;->f()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 5
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;

    invoke-virtual {v0}, Lgk/B;->d()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;-><init>(Ljava/lang/String;)V

    return-object p0

    .line 6
    :cond_1
    instance-of v0, p0, Lgk/y;

    if-eqz v0, :cond_2

    .line 7
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;

    .line 8
    invoke-interface {p1}, Lgk/k;->g()Lgk/c;

    move-result-object p1

    sget-object v1, Lgk/y;->Companion:Lgk/y$a;

    invoke-virtual {v1}, Lgk/y$a;->serializer()Lbk/c;

    move-result-object v1

    invoke-virtual {p1, v1, p0}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lgk/y;

    .line 9
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;-><init>(Lgk/y;)V

    return-object v0

    .line 10
    :cond_2
    new-instance p1, Lbk/i;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unexpected JSON element type: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 11
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 12
    throw p1

    .line 13
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This serializer can be used only with Json"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;->deserialize(Lek/c;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public serialize(Lek/d;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;)V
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
    if-eqz p1, :cond_3

    .line 3
    instance-of p0, p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;

    if-eqz p0, :cond_1

    .line 4
    check-cast p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;->getContent()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    move-result-object p0

    invoke-interface {p1, p0}, Lgk/p;->E(Lgk/l;)V

    return-void

    .line 5
    :cond_1
    instance-of p0, p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;

    if-eqz p0, :cond_2

    .line 6
    invoke-interface {p1}, Lgk/p;->g()Lgk/c;

    move-result-object p0

    sget-object v0, Lgk/y;->Companion:Lgk/y$a;

    invoke-virtual {v0}, Lgk/y$a;->serializer()Lbk/c;

    move-result-object v0

    check-cast p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;->getContent()Lgk/y;

    move-result-object p2

    invoke-virtual {p0, v0, p2}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    move-result-object p0

    .line 7
    invoke-interface {p1, p0}, Lgk/p;->E(Lgk/l;)V

    return-void

    .line 8
    :cond_2
    new-instance p0, Lai/n;

    .line 9
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 10
    throw p0

    .line 11
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This serializer can be used only with Json"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;->serialize(Lek/d;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;)V

    return-void
.end method
