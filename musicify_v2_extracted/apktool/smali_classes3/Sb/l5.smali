.class public final LSb/l5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lt8/c;


# instance fields
.field public final synthetic a:LSb/i5;


# direct methods
.method public constructor <init>(LSb/i5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/l5;->a:LSb/i5;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getIdForDownloadProgress()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, LSb/l5;->a:LSb/i5;

    .line 2
    .line 3
    iget-wide v0, p0, LSb/i5;->h:J

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final onDownloadProgressChanged(F)V
    .locals 2

    .line 1
    new-instance v0, LSb/j5;

    .line 2
    .line 3
    iget-object p0, p0, LSb/l5;->a:LSb/i5;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p0, p1, v1}, LSb/j5;-><init>(Ljava/lang/Object;FI)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0, v0}, LSb/i5;->c(LSb/i5;Loi/a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onDownloadStateChanged(Lt8/b;Lt8/d;)V
    .locals 2

    .line 1
    const-string v0, "newState"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lt8/d;->SERVICE_DOWNLOAD_NUMBER_UPDATE:Lt8/d;

    .line 7
    .line 8
    if-ne p2, v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, LSb/k5;

    .line 12
    .line 13
    iget-object p0, p0, LSb/l5;->a:LSb/i5;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, p0, p1, p2, v1}, LSb/k5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0, v0}, LSb/i5;->c(LSb/i5;Loi/a;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final shouldReceiveDownloadProgress()Z
    .locals 4

    .line 1
    iget-object p0, p0, LSb/l5;->a:LSb/i5;

    .line 2
    .line 3
    iget-wide v0, p0, LSb/i5;->h:J

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long p0, v0, v2

    .line 8
    .line 9
    if-lez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method
