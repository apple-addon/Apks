.class public final Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion$build$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion;->build$default(Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;Loi/l;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;",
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
    xi = 0xb0
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion$build$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion$build$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion$build$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion$build$1;->INSTANCE:Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion$build$1;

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


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion$build$1;->invoke(Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;)V
    .locals 0

    .line 1
    const-string p0, "<this>"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
