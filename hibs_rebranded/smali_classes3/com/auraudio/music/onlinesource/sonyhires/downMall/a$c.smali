.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;
.super Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

.field public b:I

.field public final synthetic c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCompleted()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 2
    .line 3
    const-string v1, "downloaded"

    .line 4
    .line 5
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->b:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->n(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onErroe(Ljava/lang/String;I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 2
    .line 3
    const-string p2, "not_download"

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->b:I

    .line 6
    .line 7
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->n(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onLoading(JJ)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x3e8

    .line 2
    .line 3
    mul-long p1, p1, v0

    .line 4
    .line 5
    div-long/2addr p1, p3

    .line 6
    long-to-double p1, p1

    .line 7
    const-wide/high16 p3, 0x4024000000000000L    # 10.0

    .line 8
    .line 9
    div-double/2addr p1, p3

    .line 10
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 11
    .line 12
    if-nez p3, :cond_0

    .line 13
    .line 14
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 15
    .line 16
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->c(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    iget p4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->b:I

    .line 21
    .line 22
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object p4

    .line 26
    invoke-interface {p3, p4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    check-cast p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;

    .line 31
    .line 32
    if-eqz p3, :cond_0

    .line 33
    .line 34
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->a(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    iput-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 39
    .line 40
    :cond_0
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 41
    .line 42
    if-eqz p3, :cond_1

    .line 43
    .line 44
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 45
    .line 46
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->o(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/app/Activity;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    if-eqz p3, :cond_1

    .line 51
    .line 52
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 53
    .line 54
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->o(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/app/Activity;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    invoke-virtual {p3}, Landroid/app/Activity;->isFinishing()Z

    .line 59
    .line 60
    .line 61
    move-result p3

    .line 62
    if-nez p3, :cond_1

    .line 63
    .line 64
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 65
    .line 66
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->o(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/app/Activity;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    new-instance p4, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c$a;

    .line 71
    .line 72
    invoke-direct {p4, p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;D)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p3, p4}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    return-void
.end method

.method public onPause()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 2
    .line 3
    const-string v1, "not_download"

    .line 4
    .line 5
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->b:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->n(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onStart()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 2
    .line 3
    const-string v1, "downloading"

    .line 4
    .line 5
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->b:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->n(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onStop()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 2
    .line 3
    const-string v1, "not_download"

    .line 4
    .line 5
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->b:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->n(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
