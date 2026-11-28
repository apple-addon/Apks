.class final Lru/rustore/sdk/core/util/RuStoreUtils$openRuStoreDownloadInstruction$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/core/util/RuStoreUtils;->openRuStoreDownloadInstruction(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic B:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/core/util/RuStoreUtils$openRuStoreDownloadInstruction$1;->B:Landroid/content/Context;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lru/rustore/sdk/core/util/RuStoreUtils$openRuStoreDownloadInstruction$1;->invoke()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    sget-object v0, Lru/rustore/sdk/core/util/RuStoreUtils;->INSTANCE:Lru/rustore/sdk/core/util/RuStoreUtils;

    iget-object v1, p0, Lru/rustore/sdk/core/util/RuStoreUtils$openRuStoreDownloadInstruction$1;->B:Landroid/content/Context;

    invoke-static {v0, v1}, Lru/rustore/sdk/core/util/RuStoreUtils;->access$showOpenAppError(Lru/rustore/sdk/core/util/RuStoreUtils;Landroid/content/Context;)V

    return-void
.end method
