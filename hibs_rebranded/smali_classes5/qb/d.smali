.class public Lqb/d;
.super Lpb/c;
.source "SourceFile"

# interfaces
.implements Llb/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lpb/c;",
        "Llb/f<",
        "Lqb/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final q3:Lorg/slf4j/Logger;


# instance fields
.field public V2:I

.field public h3:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lqb/d;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lqb/d;->q3:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/i;IJ)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, p1, v0}, Lpb/c;-><init>(Ldb/i;B)V

    .line 3
    .line 4
    .line 5
    iput p2, p0, Lqb/d;->V2:I

    .line 6
    .line 7
    iput-wide p3, p0, Lqb/d;->h3:J

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public D0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public F0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public bridge synthetic R(Ldb/d;)Llb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lqb/d;->Z0(Ldb/d;)Lqb/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public T0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public V0([BI)I
    .locals 3

    .line 1
    iget v0, p0, Lqb/d;->V2:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 5
    .line 6
    .line 7
    add-int/lit8 p2, p2, 0x2

    .line 8
    .line 9
    iget-object v0, p0, Lpb/c;->u:Lpb/b;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-wide v1, p0, Lqb/d;->h3:J

    .line 18
    .line 19
    invoke-static {v0, v1, v2, p1, p2}, Lpb/b;->e(Ldb/i;J[BI)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object p1, Lqb/d;->q3:Lorg/slf4j/Logger;

    .line 24
    .line 25
    const-string p2, "SmbComClose without a digest"

    .line 26
    .line 27
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    const/4 p1, 0x6

    .line 31
    return p1
.end method

.method public final Y0()Lqb/c;
    .locals 1

    .line 1
    invoke-super {p0}, Lpb/c;->w0()Lpb/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lqb/c;

    .line 6
    .line 7
    return-object v0
.end method

.method public Z0(Ldb/d;)Lqb/c;
    .locals 1

    .line 1
    new-instance v0, Lqb/c;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lqb/c;-><init>(Ldb/i;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lpb/c;->g0(Llb/d;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public bridge synthetic getResponse()LOb/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lqb/d;->Y0()Lqb/c;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getResponse()Llb/d;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lqb/d;->Y0()Lqb/c;

    move-result-object v0

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "SmbComClose["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lpb/c;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",fid="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, Lqb/d;->V2:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",lastWriteTime="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-wide v2, p0, Lqb/d;->h3:J

    .line 36
    .line 37
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, "]"

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-object v0
.end method

.method public bridge synthetic w0()Lpb/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lqb/d;->Y0()Lqb/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
