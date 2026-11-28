.class final Lcom/facebook/internal/FacebookRequestErrorClassification$Companion$defaultErrorClassification$2;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/a;


# annotations
.annotation runtime Lac/I;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "Lcom/facebook/internal/FacebookRequestErrorClassification;",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/internal/FacebookRequestErrorClassification;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/a<",
        "Lcom/facebook/internal/FacebookRequestErrorClassification;",
        ">;"
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/facebook/internal/FacebookRequestErrorClassification$Companion$defaultErrorClassification$2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/facebook/internal/FacebookRequestErrorClassification$Companion$defaultErrorClassification$2;

    invoke-direct {v0}, Lcom/facebook/internal/FacebookRequestErrorClassification$Companion$defaultErrorClassification$2;-><init>()V

    sput-object v0, Lcom/facebook/internal/FacebookRequestErrorClassification$Companion$defaultErrorClassification$2;->INSTANCE:Lcom/facebook/internal/FacebookRequestErrorClassification$Companion$defaultErrorClassification$2;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lzc/N;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/facebook/internal/FacebookRequestErrorClassification;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 2
    sget-object v0, Lcom/facebook/internal/FacebookRequestErrorClassification;->Companion:Lcom/facebook/internal/FacebookRequestErrorClassification$Companion;

    invoke-static {v0}, Lcom/facebook/internal/FacebookRequestErrorClassification$Companion;->access$getDefaultErrorClassificationImpl(Lcom/facebook/internal/FacebookRequestErrorClassification$Companion;)Lcom/facebook/internal/FacebookRequestErrorClassification;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/internal/FacebookRequestErrorClassification$Companion$defaultErrorClassification$2;->invoke()Lcom/facebook/internal/FacebookRequestErrorClassification;

    move-result-object v0

    return-object v0
.end method
