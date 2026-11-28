.class final Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1;->invoke$lambda$4$lambda$3()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic b(Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1;->invoke$lambda$2$lambda$1(Ljava/lang/String;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1;->invoke$lambda$6$lambda$5()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final invoke$lambda$2$lambda$1(Ljava/lang/String;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method private static final invoke$lambda$4$lambda$3()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final invoke$lambda$6$lambda$5()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 8

    and-int/lit8 p0, p2, 0x3

    const/4 p2, 0x2

    if-ne p0, p2, :cond_1

    invoke-interface {p1}, Lz0/n;->j()Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    const-string v2, ""

    const-string v3, ""

    const-string v1, "867-5309"

    const-string v4, ""

    const-string v5, ""

    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getError()Lz0/t0;

    move-result-object p0

    .line 5
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->VerificationFailed:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-string v3, "TMobile"

    const/16 v6, 0xc

    const/4 v7, 0x0

    invoke-direct/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 6
    invoke-interface {p0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    const p0, 0x6e3c21fe

    .line 7
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 8
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object p2

    .line 9
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne p2, v1, :cond_2

    .line 10
    new-instance p2, Lcom/apple/mediaservices/amsuikit/pageview/sheets/d;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 11
    invoke-interface {p1, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 12
    :cond_2
    move-object v3, p2

    check-cast v3, Loi/l;

    .line 13
    invoke-static {p1, p0}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    .line 14
    new-instance p2, Lcom/apple/mediaservices/amsuikit/pageview/sheets/e;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 15
    invoke-interface {p1, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 16
    :cond_3
    move-object v4, p2

    check-cast v4, Loi/a;

    .line 17
    invoke-static {p1, p0}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_4

    .line 18
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    invoke-interface {p1, p0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 20
    :cond_4
    move-object v5, p0

    check-cast v5, Loi/a;

    invoke-interface {p1}, Lz0/n;->J()V

    const/4 v1, 0x0

    const/4 v2, 0x0

    const v7, 0x36db0

    move-object v6, p1

    .line 21
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->access$VerifyView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;Lz0/n;I)V

    return-void
.end method
