.class final Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1;->presentPrivacySplash(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$1;->INSTANCE:Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$1;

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

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$1;->invoke(Ljava/lang/Throwable;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 0

    .line 2
    sget-object p0, Lcom/apple/android/music/utils/W;->a:LPj/c;

    sget-object p0, Lcom/apple/android/music/utils/T;->a:Lcom/apple/android/music/utils/T;

    invoke-static {p0}, Lcom/apple/android/music/utils/W;->a(Lcom/apple/android/music/utils/V;)V

    return-void
.end method
