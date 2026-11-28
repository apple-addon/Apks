.class public Lvb/h;
.super Lvb/d;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lvb/d;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public M0([BI)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x4

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    sub-int/2addr p2, p2

    .line 9
    return p2

    .line 10
    :cond_0
    new-instance p1, Llb/h;

    .line 11
    .line 12
    const-string p2, "Expected structureSize = 4"

    .line 13
    .line 14
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public W0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
