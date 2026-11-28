.class public final Lla/r0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:F


# direct methods
.method public constructor <init>(J)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lla/r0;->a:J

    .line 5
    .line 6
    const v0, 0x3df5c28f    # 0.12f

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p2, v0}, LV0/y;->b(JF)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Lla/r0;->b:J

    .line 14
    .line 15
    const v0, 0x3e23d70a    # 0.16f

    .line 16
    .line 17
    .line 18
    invoke-static {p1, p2, v0}, LV0/y;->b(JF)J

    .line 19
    .line 20
    .line 21
    move-result-wide p1

    .line 22
    iput-wide p1, p0, Lla/r0;->c:J

    .line 23
    .line 24
    sget p1, Lla/F1;->e:F

    .line 25
    .line 26
    iput p1, p0, Lla/r0;->d:F

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lla/r0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lla/r0;

    .line 12
    .line 13
    iget-wide v3, p0, Lla/r0;->a:J

    .line 14
    .line 15
    iget-wide p0, p1, Lla/r0;->a:J

    .line 16
    .line 17
    invoke-static {v3, v4, p0, p1}, LV0/y;->c(JJ)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    sget v0, LV0/y;->j:I

    .line 2
    .line 3
    iget-wide v0, p0, Lla/r0;->a:J

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-wide v0, p0, Lla/r0;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LV0/y;->i(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "ArtistHeaderBadgeStyle(tintColor="

    .line 8
    .line 9
    const-string v1, ")"

    .line 10
    .line 11
    invoke-static {v0, p0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
