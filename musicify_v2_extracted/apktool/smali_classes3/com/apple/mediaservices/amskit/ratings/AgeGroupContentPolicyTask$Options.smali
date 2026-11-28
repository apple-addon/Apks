.class public final Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Options"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \u00082\u00020\u0001:\u0001\u0008B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;",
        "",
        "native",
        "Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;)V",
        "getNative$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;",
        "Companion",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options$Companion;


# instance fields
.field private final native:Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;->Companion:Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;)V
    .locals 1

    .line 1
    const-string v0, "native"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;->native:Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;->native:Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;

    .line 2
    .line 3
    return-object p0
.end method
