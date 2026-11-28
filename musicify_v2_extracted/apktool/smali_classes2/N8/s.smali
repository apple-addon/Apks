.class public final LN8/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LN8/q;
.implements Lcom/apple/android/music/model/extensions/Delegator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LN8/q;",
        "Lcom/apple/android/music/model/extensions/Delegator<",
        "LN8/q;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LN8/e;

.field public final synthetic b:LN8/e;

.field public final synthetic c:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>(LN8/e;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN8/s;->b:LN8/e;

    .line 5
    .line 6
    iput-object p2, p0, LN8/s;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput-object p1, p0, LN8/s;->a:LN8/e;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final getDelegate()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LN8/s;->b:LN8/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricImpressionLogger()LN8/d;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, LN8/s;->getMetricPageId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "NowPlaying_"

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LN8/s;->a:LN8/e;

    .line 2
    .line 3
    iget-object p0, p0, LN8/e;->c:LN8/q;

    .line 4
    .line 5
    invoke-interface {p0}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, LN8/s;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getId(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getMetricPageSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LN8/s;->a:LN8/e;

    .line 2
    .line 3
    invoke-virtual {p0}, LN8/e;->getMetricPageType()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LN8/s;->a:LN8/e;

    .line 2
    .line 3
    iget-object p0, p0, LN8/e;->c:LN8/q;

    .line 4
    .line 5
    invoke-interface {p0}, LN8/q;->getMetricPageUrl()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final getRefApp()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getRefUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final isMetricEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final isPageReadyForMetric()Z
    .locals 0

    .line 1
    iget-object p0, p0, LN8/s;->a:LN8/e;

    .line 2
    .line 3
    iget-object p0, p0, LN8/e;->c:LN8/q;

    .line 4
    .line 5
    invoke-interface {p0}, LN8/q;->isPageReadyForMetric()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
