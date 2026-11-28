.class public final LMf/u;
.super LMf/b$a;
.source "MusicApp"


# instance fields
.field public final a:J


# direct methods
.method public synthetic constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LMf/b$a;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide v0, 0xc46fa3affdL

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    iput-wide v0, p0, LMf/u;->a:J

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, LMf/u;->a:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, LMf/b$a;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    check-cast p1, LMf/b$a;

    .line 9
    .line 10
    invoke-virtual {p1}, LMf/b$a;->a()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iget-wide p0, p0, LMf/u;->a:J

    .line 15
    .line 16
    cmp-long p0, p0, v0

    .line 17
    .line 18
    if-nez p0, :cond_1

    .line 19
    .line 20
    :goto_0
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_1
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final hashCode()I
    .locals 5

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    iget-wide v1, p0, LMf/u;->a:J

    .line 4
    .line 5
    ushr-long v3, v1, v0

    .line 6
    .line 7
    xor-long v0, v3, v1

    .line 8
    .line 9
    long-to-int p0, v0

    .line 10
    const v0, 0xf4243

    .line 11
    .line 12
    .line 13
    xor-int/2addr p0, v0

    .line 14
    const v0, -0x2aff6277

    .line 15
    .line 16
    .line 17
    mul-int/2addr p0, v0

    .line 18
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "PrepareIntegrityTokenRequest{cloudProjectNumber="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-wide v1, p0, LMf/u;->a:J

    .line 9
    .line 10
    const-string p0, ", webViewRequestMode=0, sessionId=null}"

    .line 11
    .line 12
    invoke-static {v1, v2, p0, v0}, LF9/k;->b(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
