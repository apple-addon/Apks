.class public final LWb/C$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LWb/C;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(F)LWb/C;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v1, p0, v0

    .line 3
    .line 4
    if-lez v1, :cond_0

    .line 5
    .line 6
    sget-object p0, LWb/C;->Start:LWb/C;

    .line 7
    .line 8
    return-object p0

    .line 9
    :cond_0
    cmpg-float p0, p0, v0

    .line 10
    .line 11
    if-gez p0, :cond_1

    .line 12
    .line 13
    sget-object p0, LWb/C;->End:LWb/C;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_1
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method
