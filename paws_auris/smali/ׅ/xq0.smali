.class public final Lׅ/xq0;
.super Lׅ/vq0;
.source "_"


# instance fields
.field public final synthetic X:Lׅ/yq0;


# direct methods
.method public constructor <init>(Lׅ/yq0;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/xq0;->X:Lׅ/yq0;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lׅ/vq0;-><init>(Lׅ/wq0;Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onLoadChildren(Ljava/lang/String;Landroid/service/media/MediaBrowserService$Result;Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-static {p3}, Lׅ/ft0;->о(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/xq0;->X:Lׅ/yq0;

    .line 5
    .line 6
    iget-object v1, v0, Lׅ/yq0;->Р:Lׅ/er0;

    .line 7
    .line 8
    iget-object v2, v1, Lׅ/er0;->X:Lׅ/sq0;

    .line 9
    .line 10
    new-instance v3, Lׅ/yf0;

    .line 11
    .line 12
    const/16 v4, 0x8

    .line 13
    .line 14
    invoke-direct {v3, v4, p2}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    new-instance p2, Lׅ/tq0;

    .line 18
    .line 19
    invoke-direct {p2, v0, p1, v3, p3}, Lׅ/tq0;-><init>(Lׅ/yq0;Ljava/lang/String;Lׅ/yf0;Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    iput-object v2, v1, Lׅ/er0;->K:Lׅ/sq0;

    .line 23
    .line 24
    invoke-virtual {v1, p1, p2}, Lׅ/er0;->А(Ljava/lang/String;Lׅ/ar0;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    iput-object p1, v1, Lׅ/er0;->K:Lׅ/sq0;

    .line 29
    .line 30
    iput-object p1, v1, Lׅ/er0;->K:Lׅ/sq0;

    .line 31
    .line 32
    return-void
.end method
