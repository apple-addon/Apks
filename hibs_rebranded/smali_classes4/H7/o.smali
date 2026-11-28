.class public LH7/o;
.super LH7/q;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH7/o$a;
    }
.end annotation


# instance fields
.field public Z:LH7/o$a;

.field public k0:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LH7/q;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, LH7/o;->k0:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public F(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public G(J)Z
    .locals 11

    .line 1
    iget v0, p0, LH7/q;->i:I

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput v0, p0, LH7/q;->i:I

    .line 9
    .line 10
    iget-wide v3, p0, LH7/q;->c:J

    .line 11
    .line 12
    cmp-long v0, v3, v1

    .line 13
    .line 14
    if-gez v0, :cond_0

    .line 15
    .line 16
    iput-wide p1, p0, LH7/q;->b:J

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sub-long v3, p1, v3

    .line 20
    .line 21
    iput-wide v3, p0, LH7/q;->b:J

    .line 22
    .line 23
    const-wide/16 v3, -0x1

    .line 24
    .line 25
    iput-wide v3, p0, LH7/q;->c:J

    .line 26
    .line 27
    :cond_1
    :goto_0
    iget-object v5, p0, LH7/o;->Z:LH7/o$a;

    .line 28
    .line 29
    if-eqz v5, :cond_3

    .line 30
    .line 31
    iget-wide v3, p0, LH7/q;->b:J

    .line 32
    .line 33
    sub-long v7, p1, v3

    .line 34
    .line 35
    iget-wide v3, p0, LH7/o;->k0:J

    .line 36
    .line 37
    cmp-long v0, v3, v1

    .line 38
    .line 39
    if-gez v0, :cond_2

    .line 40
    .line 41
    :goto_1
    move-wide v9, v1

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    sub-long v1, p1, v3

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :goto_2
    iput-wide p1, p0, LH7/o;->k0:J

    .line 47
    .line 48
    move-object v6, p0

    .line 49
    invoke-interface/range {v5 .. v10}, LH7/o$a;->a(LH7/o;JJ)V

    .line 50
    .line 51
    .line 52
    :cond_3
    const/4 p1, 0x0

    .line 53
    return p1
.end method

.method public V()V
    .locals 0

    .line 1
    return-void
.end method

.method public q0(LH7/o$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH7/o;->Z:LH7/o$a;

    .line 2
    .line 3
    return-void
.end method
