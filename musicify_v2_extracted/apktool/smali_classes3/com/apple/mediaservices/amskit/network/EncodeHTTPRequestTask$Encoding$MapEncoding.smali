.class public abstract Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;
.super Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "MapEncoding"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u00002\u00020\u0001B\u0011\u0008\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u0082\u0001\u0003\u0008\t\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;",
        "e",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;)V",
        "getE$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Json;",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Percent;",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Plist;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final e:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;


# direct methods
.method private constructor <init>(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;-><init>(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;Lkotlin/jvm/internal/g;)V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;->e:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;-><init>(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;)V

    return-void
.end method


# virtual methods
.method public final getE$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;->e:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;

    .line 2
    .line 3
    return-object p0
.end method
