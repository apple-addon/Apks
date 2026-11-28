.class public final Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;->build$default(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$3;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$3;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$3;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$3;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$3;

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
    check-cast p1, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$3;->invoke(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;)V
    .locals 0

    .line 1
    const-string p0, "<this>"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
