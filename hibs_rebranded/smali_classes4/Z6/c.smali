.class public final LZ6/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:J = 0x5L

.field public static final b:J = 0x1L

.field public static final c:J = 0xaL


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(ZIJ)J
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    if-ltz p1, :cond_1

    .line 4
    .line 5
    const/16 v2, 0x24

    .line 6
    .line 7
    if-eq p1, v2, :cond_1

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/16 p0, 0x23

    .line 12
    .line 13
    if-ne p1, p0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-wide/16 p0, 0xa

    .line 17
    .line 18
    invoke-static {v0, v1, p2, p3}, Ljava/lang/Math;->max(JJ)J

    .line 19
    .line 20
    .line 21
    move-result-wide p2

    .line 22
    sub-long/2addr p0, p2

    .line 23
    invoke-static {v0, v1, p0, p1}, Ljava/lang/Math;->max(JJ)J

    .line 24
    .line 25
    .line 26
    move-result-wide p0

    .line 27
    return-wide p0

    .line 28
    :cond_1
    :goto_0
    return-wide v0
.end method

.method public static b(ZZI)J
    .locals 5

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    if-lt p2, v0, :cond_4

    .line 6
    .line 7
    const/16 v0, 0x25

    .line 8
    .line 9
    if-le p2, v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const-wide/16 v3, 0x1

    .line 13
    .line 14
    if-eqz p0, :cond_2

    .line 15
    .line 16
    const/16 p0, 0x23

    .line 17
    .line 18
    if-ne p2, p0, :cond_1

    .line 19
    .line 20
    move-wide v1, v3

    .line 21
    :cond_1
    return-wide v1

    .line 22
    :cond_2
    const/16 p0, 0x24

    .line 23
    .line 24
    if-ne p2, p0, :cond_3

    .line 25
    .line 26
    if-nez p1, :cond_3

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_3
    const-wide/16 v3, 0x5

    .line 30
    .line 31
    :goto_0
    return-wide v3

    .line 32
    :cond_4
    :goto_1
    return-wide v1
.end method
