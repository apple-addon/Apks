.class public Lwb/d;
.super Lvb/d;
.source "SourceFile"

# interfaces
.implements Llb/j;


# static fields
.field public static final b4:Lorg/slf4j/Logger;

.field public static final h4:I = 0x1


# instance fields
.field public C2:J

.field public I2:J

.field public V2:J

.field public V3:I

.field public h3:J

.field public final p2:[B

.field public final q2:Ljava/lang/String;

.field public q3:J

.field public x2:I

.field public y2:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lwb/d;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lwb/d;->b4:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/i;[BLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lvb/d;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lwb/d;->p2:[B

    .line 5
    .line 6
    iput-object p3, p0, Lwb/d;->q2:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public M0([BI)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const/16 v2, 0x3c

    .line 7
    .line 8
    if-ne v1, v2, :cond_1

    .line 9
    .line 10
    add-int/lit8 v1, p2, 0x2

    .line 11
    .line 12
    invoke-static {p1, v1}, LFb/a;->a([BI)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iput v1, p0, Lwb/d;->x2:I

    .line 17
    .line 18
    add-int/lit8 v1, p2, 0x8

    .line 19
    .line 20
    invoke-static {p1, v1}, LFb/a;->d([BI)J

    .line 21
    .line 22
    .line 23
    move-result-wide v3

    .line 24
    iput-wide v3, p0, Lwb/d;->y2:J

    .line 25
    .line 26
    add-int/lit8 v1, p2, 0x10

    .line 27
    .line 28
    invoke-static {p1, v1}, LFb/a;->d([BI)J

    .line 29
    .line 30
    .line 31
    move-result-wide v3

    .line 32
    iput-wide v3, p0, Lwb/d;->C2:J

    .line 33
    .line 34
    add-int/lit8 v1, p2, 0x18

    .line 35
    .line 36
    invoke-static {p1, v1}, LFb/a;->d([BI)J

    .line 37
    .line 38
    .line 39
    move-result-wide v3

    .line 40
    iput-wide v3, p0, Lwb/d;->I2:J

    .line 41
    .line 42
    add-int/lit8 v1, p2, 0x20

    .line 43
    .line 44
    invoke-static {p1, v1}, LFb/a;->d([BI)J

    .line 45
    .line 46
    .line 47
    move-result-wide v3

    .line 48
    iput-wide v3, p0, Lwb/d;->V2:J

    .line 49
    .line 50
    add-int/lit8 v1, p2, 0x28

    .line 51
    .line 52
    invoke-static {p1, v1}, LFb/a;->c([BI)J

    .line 53
    .line 54
    .line 55
    move-result-wide v3

    .line 56
    iput-wide v3, p0, Lwb/d;->h3:J

    .line 57
    .line 58
    add-int/lit8 v1, p2, 0x30

    .line 59
    .line 60
    invoke-static {p1, v1}, LFb/a;->c([BI)J

    .line 61
    .line 62
    .line 63
    move-result-wide v3

    .line 64
    iput-wide v3, p0, Lwb/d;->q3:J

    .line 65
    .line 66
    add-int/lit8 v1, p2, 0x38

    .line 67
    .line 68
    invoke-static {p1, v1}, LFb/a;->b([BI)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    iput p1, p0, Lwb/d;->V3:I

    .line 73
    .line 74
    add-int/2addr v2, p2

    .line 75
    sget-object p1, Lwb/d;->b4:Lorg/slf4j/Logger;

    .line 76
    .line 77
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_0

    .line 82
    .line 83
    iget-object v1, p0, Lwb/d;->p2:[B

    .line 84
    .line 85
    invoke-static {v1}, LNb/e;->e([B)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iget-object v3, p0, Lwb/d;->q2:Ljava/lang/String;

    .line 90
    .line 91
    new-array v0, v0, [Ljava/lang/Object;

    .line 92
    .line 93
    const/4 v4, 0x0

    .line 94
    aput-object v1, v0, v4

    .line 95
    .line 96
    const/4 v1, 0x1

    .line 97
    aput-object v3, v0, v1

    .line 98
    .line 99
    const-string v1, "Closed %s (%s)"

    .line 100
    .line 101
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-interface {p1, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    :cond_0
    sub-int/2addr v2, p2

    .line 109
    return v2

    .line 110
    :cond_1
    new-instance p1, Llb/h;

    .line 111
    .line 112
    const-string p2, "Expected structureSize = 60"

    .line 113
    .line 114
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p1
.end method

.method public W0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final b1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lwb/d;->h3:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final c1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lwb/d;->V2:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final d1()I
    .locals 1

    .line 1
    iget v0, p0, Lwb/d;->x2:I

    .line 2
    .line 3
    return v0
.end method

.method public final e1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lwb/d;->y2:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final f()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lwb/d;->e1()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final f1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lwb/d;->q3:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public g1()I
    .locals 1

    .line 1
    iget v0, p0, Lwb/d;->V3:I

    .line 2
    .line 3
    return v0
.end method

.method public getAttributes()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lwb/d;->g1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getSize()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lwb/d;->f1()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public h1()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lwb/d;->p2:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lwb/d;->I2:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public i1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lwb/d;->q2:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final v()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lwb/d;->C2:J

    .line 2
    .line 3
    return-wide v0
.end method
