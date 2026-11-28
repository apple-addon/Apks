.class public final Lׅ/o91;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/e62;


# instance fields
.field public final A:Lׅ/n91;

.field public B:Z

.field public А:Lׅ/g50;

.field public В:Z


# direct methods
.method public constructor <init>(Lׅ/n91;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lׅ/o91;->В:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lׅ/o91;->B:Z

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/o91;->A:Lׅ/n91;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/String;)Lׅ/e62;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/o91;->В:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lׅ/o91;->В:Z

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/o91;->А:Lׅ/g50;

    .line 9
    .line 10
    iget-boolean v1, p0, Lׅ/o91;->B:Z

    .line 11
    .line 12
    iget-object v2, p0, Lׅ/o91;->A:Lׅ/n91;

    .line 13
    .line 14
    invoke-virtual {v2, v0, p1, v1}, Lׅ/n91;->А(Lׅ/g50;Ljava/lang/Object;Z)V

    .line 15
    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p1, Lׅ/w00;

    .line 19
    .line 20
    const-string v0, "Cannot encode a second value in the ValueEncoderContext"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public final А(Z)Lׅ/e62;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/o91;->В:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lׅ/o91;->В:Z

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/o91;->А:Lׅ/g50;

    .line 9
    .line 10
    iget-boolean v1, p0, Lׅ/o91;->B:Z

    .line 11
    .line 12
    iget-object v2, p0, Lׅ/o91;->A:Lׅ/n91;

    .line 13
    .line 14
    invoke-virtual {v2, v0, p1, v1}, Lׅ/n91;->B(Lׅ/g50;IZ)V

    .line 15
    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p1, Lׅ/w00;

    .line 19
    .line 20
    const-string v0, "Cannot encode a second value in the ValueEncoderContext"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method
