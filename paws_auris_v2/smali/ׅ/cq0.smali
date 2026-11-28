.class public final Lׅ/cq0;
.super Lׅ/aq0;
.source "_"


# instance fields
.field public final synthetic X:Lׅ/dq0;


# direct methods
.method public constructor <init>(Lׅ/dq0;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/cq0;->X:Lׅ/dq0;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lׅ/aq0;-><init>(Lׅ/bq0;Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onLoadChildren(Ljava/lang/String;Landroid/service/media/MediaBrowserService$Result;Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-static {p3}, Lׅ/ls0;->g(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/cq0;->X:Lׅ/dq0;

    .line 5
    .line 6
    iget-object v1, v0, Lׅ/dq0;->Р:Lׅ/kq0;

    .line 7
    .line 8
    iget-object v2, v1, Lׅ/kq0;->X:Lׅ/xp0;

    .line 9
    .line 10
    new-instance v3, Lׅ/ul0;

    .line 11
    .line 12
    const/4 v4, 0x4

    .line 13
    invoke-direct {v3, v4, p2}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    new-instance p2, Lׅ/yp0;

    .line 17
    .line 18
    invoke-direct {p2, v0, p1, v3, p3}, Lׅ/yp0;-><init>(Lׅ/dq0;Ljava/lang/String;Lׅ/ul0;Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    iput-object v2, v1, Lׅ/kq0;->K:Lׅ/xp0;

    .line 22
    .line 23
    invoke-virtual {v1, p1, p2}, Lׅ/kq0;->А(Ljava/lang/String;Lׅ/fq0;)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    iput-object p1, v1, Lׅ/kq0;->K:Lׅ/xp0;

    .line 28
    .line 29
    iput-object p1, v1, Lׅ/kq0;->K:Lׅ/xp0;

    .line 30
    .line 31
    return-void
.end method
