.class public final Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u0006R\u0011\u0010\r\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\u0006\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;",
        "",
        "<init>",
        "()V",
        "Lai/z;",
        "getAnisetteV15DefaultMachineAccount-s-VKNKU",
        "()J",
        "AnisetteV15DefaultMachineAccount",
        "getAnisetteV30DefaultMachineAccount-s-VKNKU",
        "AnisetteV30DefaultMachineAccount",
        "getAnisetteV30DefaultMachineAccountQA1-s-VKNKU",
        "AnisetteV30DefaultMachineAccountQA1",
        "getAnisetteV30DefaultMachineAccountQA2-s-VKNKU",
        "AnisetteV30DefaultMachineAccountQA2",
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


# static fields
.field static final synthetic $$INSTANCE:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;->$$INSTANCE:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;

    .line 7
    .line 8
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
.method public final getAnisetteV15DefaultMachineAccount-s-VKNKU()J
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;->AnisetteV15DefaultMachineAccount()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final getAnisetteV30DefaultMachineAccount-s-VKNKU()J
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;->AnisetteV30DefaultMachineAccount()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final getAnisetteV30DefaultMachineAccountQA1-s-VKNKU()J
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;->AnisetteV30DefaultMachineAccountQA1()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final getAnisetteV30DefaultMachineAccountQA2-s-VKNKU()J
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;->AnisetteV30DefaultMachineAccountQA2()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method
