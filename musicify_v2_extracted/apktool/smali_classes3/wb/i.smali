.class public final Lwb/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lxb/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwb/i$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "**>;"
        }
    .end annotation
.end field

.field public b:Ljava/lang/Double;

.field public c:Ljava/lang/String;


# virtual methods
.method public final a(Lxb/a;Lgi/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p1, p0, Lwb/i;->c:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lwb/i;->b:Ljava/lang/Double;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    double-to-long p0, p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-wide/16 p0, 0x1e

    .line 16
    .line 17
    :goto_0
    invoke-static {p0, p1}, Ljava/lang/Thread;->sleep(J)V

    .line 18
    .line 19
    .line 20
    :cond_1
    sget-object p0, Lxb/d$a;->Success:Lxb/d$a;

    .line 21
    .line 22
    return-object p0
.end method

.method public final type()Lxb/d$c;
    .locals 0

    .line 1
    sget-object p0, Lxb/d$c;->DelayedGoto:Lxb/d$c;

    .line 2
    .line 3
    return-object p0
.end method
