.class public final Lׅ/s71;
.super Lׅ/uy1;
.source "_"


# instance fields
.field public final B:Lׅ/rv0;

.field public final А:Ljava/lang/Object;

.field public final В:I


# direct methods
.method public constructor <init>(ILׅ/rv0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lׅ/s71;->В:I

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/s71;->B:Lׅ/rv0;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/s71;->А:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final H(Landroid/content/Context;J)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/s71;->В:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/s71;->B:Lׅ/rv0;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iput-wide p2, v1, Lׅ/rv0;->В:J

    .line 10
    .line 11
    const p2, 0x7f0d0036

    .line 12
    .line 13
    .line 14
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 p2, 0x0

    .line 19
    invoke-interface {p1, v0, p2, p2, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final X(Landroid/content/Context;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;I)V
    .locals 5

    .line 1
    iget-object p2, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 2
    .line 3
    array-length v0, p2

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    if-gt p3, v2, :cond_1

    .line 9
    .line 10
    :cond_0
    array-length v0, p2

    .line 11
    if-le p3, v0, :cond_2

    .line 12
    .line 13
    :cond_1
    iget-object v0, p0, Lׅ/s71;->А:Ljava/lang/Object;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    const v3, 0x7f0d015b

    .line 18
    .line 19
    .line 20
    invoke-static {p1, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const v4, 0x7f0d0049

    .line 25
    .line 26
    .line 27
    invoke-interface {v3, v4, v1, v1, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_2
    array-length v0, p2

    .line 31
    if-ne v0, v2, :cond_3

    .line 32
    .line 33
    if-ne p3, v2, :cond_3

    .line 34
    .line 35
    aget-wide v0, p2, v1

    .line 36
    .line 37
    invoke-virtual {p0, p1, v0, v1}, Lׅ/s71;->H(Landroid/content/Context;J)V

    .line 38
    .line 39
    .line 40
    :cond_3
    return-void
.end method

.method public final x(Landroid/content/Context;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;I)V
    .locals 5

    .line 1
    iget-object v0, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    if-gt p3, v3, :cond_1

    .line 9
    .line 10
    :cond_0
    array-length v0, v0

    .line 11
    if-le p3, v0, :cond_2

    .line 12
    .line 13
    :cond_1
    iget-object v0, p0, Lׅ/s71;->А:Ljava/lang/Object;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    const v1, 0x7f0d015b

    .line 18
    .line 19
    .line 20
    invoke-static {p1, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const v4, 0x7f0d0049

    .line 25
    .line 26
    .line 27
    invoke-interface {v1, v4, v2, v2, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_2
    iget-object p2, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 31
    .line 32
    array-length v0, p2

    .line 33
    if-ne v0, v3, :cond_3

    .line 34
    .line 35
    if-ne p3, v3, :cond_3

    .line 36
    .line 37
    aget-wide v0, p2, v2

    .line 38
    .line 39
    invoke-virtual {p0, p1, v0, v1}, Lׅ/s71;->H(Landroid/content/Context;J)V

    .line 40
    .line 41
    .line 42
    :cond_3
    return-void
.end method

.method public final Х(Landroid/content/Context;Lׅ/ae1;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;Landroid/net/Uri;)V
    .locals 3

    .line 1
    invoke-static {p4}, Lׅ/yy1;->Х(Landroid/net/Uri;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p2

    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    cmp-long p4, p2, v0

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    iget-object p4, p0, Lׅ/s71;->А:Ljava/lang/Object;

    .line 12
    .line 13
    if-eqz p4, :cond_0

    .line 14
    .line 15
    const v0, 0x7f0d015b

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const v1, 0x7f0d0049

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-interface {v0, v1, v2, v2, p4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lׅ/s71;->H(Landroid/content/Context;J)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method
