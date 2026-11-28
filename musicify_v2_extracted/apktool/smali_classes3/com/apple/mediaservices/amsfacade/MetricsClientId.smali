.class public final Lcom/apple/mediaservices/amsfacade/MetricsClientId;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0007\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR(\u0010\r\u001a\u0004\u0018\u00010\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\t8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000b\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsfacade/MetricsClientId;",
        "",
        "<init>",
        "()V",
        "LNj/G;",
        "scope",
        "",
        "refresh",
        "(LNj/G;)V",
        "",
        "TAG",
        "Ljava/lang/String;",
        "value",
        "cachedId",
        "getCachedId",
        "()Ljava/lang/String;",
        "app_fuseRelease"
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

.field public static final INSTANCE:Lcom/apple/mediaservices/amsfacade/MetricsClientId;

.field private static final TAG:Ljava/lang/String; = "MetricsClientId"

.field private static volatile cachedId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/MetricsClientId;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsfacade/MetricsClientId;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsfacade/MetricsClientId;->INSTANCE:Lcom/apple/mediaservices/amsfacade/MetricsClientId;

    .line 7
    .line 8
    const/16 v0, 0x8

    .line 9
    .line 10
    sput v0, Lcom/apple/mediaservices/amsfacade/MetricsClientId;->$stable:I

    .line 11
    .line 12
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

.method public static final synthetic access$setCachedId$p(Ljava/lang/String;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/mediaservices/amsfacade/MetricsClientId;->cachedId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final getCachedId()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amsfacade/MetricsClientId;->cachedId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final refresh(LNj/G;)V
    .locals 3

    .line 1
    const-string p0, "scope"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 7
    .line 8
    sget-object p0, LXj/b;->b:LXj/b;

    .line 9
    .line 10
    new-instance v0, Lcom/apple/mediaservices/amsfacade/MetricsClientId$refresh$1;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amsfacade/MetricsClientId$refresh$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-static {p1, p0, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method
