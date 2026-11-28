.class final Lru/rustore/sdk/analytics/AnalyticsEventProvider$postAnalyticsEvent$2;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/analytics/AnalyticsEventProvider;->postAnalyticsEvent(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic B:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lkotlin/jvm/internal/Ref$ObjectRef;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/analytics/AnalyticsEventProvider$postAnalyticsEvent$2;->B:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/analytics/AnalyticsEventProvider$postAnalyticsEvent$2;->A:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lru/rustore/sdk/core/exception/RuStoreException;

    invoke-virtual {p0, p1}, Lru/rustore/sdk/analytics/AnalyticsEventProvider$postAnalyticsEvent$2;->invoke(Lru/rustore/sdk/core/exception/RuStoreException;)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public final invoke(Lru/rustore/sdk/core/exception/RuStoreException;)V
    .locals 1

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lru/rustore/sdk/analytics/AnalyticsEventProvider$postAnalyticsEvent$2;->A:Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object p1, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    check-cast p1, Landroid/content/ServiceConnection;

    iget-object v0, p0, Lru/rustore/sdk/analytics/AnalyticsEventProvider$postAnalyticsEvent$2;->B:Landroid/content/Context;

    invoke-static {v0, p1}, Lru/rustore/sdk/core/util/ContextExtKt;->unbindServiceSafely(Landroid/content/Context;Landroid/content/ServiceConnection;)V

    return-void
.end method
