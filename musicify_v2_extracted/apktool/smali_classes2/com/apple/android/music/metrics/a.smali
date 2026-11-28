.class public final Lcom/apple/android/music/metrics/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LN8/q;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:LN8/q;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;LN8/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/metrics/a;->b:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/metrics/a;->a:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/metrics/a;->c:LN8/q;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final getMetricImpressionLogger()LN8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/metrics/a;->c:LN8/q;

    .line 2
    .line 3
    invoke-interface {p0}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/metrics/a;->b:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "_"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/metrics/a;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/metrics/a;->c:LN8/q;

    .line 2
    .line 3
    invoke-interface {p0}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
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
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/metrics/a;->a:Ljava/lang/String;

    .line 2
    .line 3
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
    iget-object p0, p0, Lcom/apple/android/music/metrics/a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/metrics/a;->c:LN8/q;

    .line 2
    .line 3
    invoke-interface {p0}, LN8/q;->getMetricPageUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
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
    iget-object p0, p0, Lcom/apple/android/music/metrics/a;->c:LN8/q;

    .line 2
    .line 3
    invoke-interface {p0}, LN8/q;->isMetricImpressionEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final isPageReadyForMetric()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/metrics/a;->c:LN8/q;

    .line 2
    .line 3
    invoke-interface {p0}, LN8/q;->isPageReadyForMetric()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
