.class public final LN4/t$a;
.super LN4/t$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# virtual methods
.method public final n(LN4/t$b$b;LN4/g$a;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, LN4/t$b;->n(LN4/t$b$b;LN4/g$a;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p1, LN4/t$b$b;->a:Landroid/media/MediaRouter$RouteInfo;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/media/MediaRouter$RouteInfo;->getDeviceType()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    iget-object p1, p2, LN4/g$a;->a:Landroid/os/Bundle;

    .line 11
    .line 12
    const-string p2, "deviceType"

    .line 13
    .line 14
    invoke-virtual {p1, p2, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
