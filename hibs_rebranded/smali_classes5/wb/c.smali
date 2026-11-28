.class public Lwb/c;
.super Lvb/c;
.source "SourceFile"

# interfaces
.implements Lvb/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "Lwb/d;",
        ">;",
        "Lvb/a;"
    }
.end annotation


# static fields
.field public static final h2:Lorg/slf4j/Logger;


# instance fields
.field public V1:[B

.field public final b2:Ljava/lang/String;

.field public g2:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lwb/c;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lwb/c;->h2:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/i;Ljava/lang/String;)V
    .locals 1

    .line 6
    sget-object v0, Lvb/f;->u:[B

    invoke-direct {p0, p1, v0, p2}, Lwb/c;-><init>(Ldb/i;[BLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ldb/i;[B)V
    .locals 1

    .line 5
    const-string v0, ""

    invoke-direct {p0, p1, p2, v0}, Lwb/c;-><init>(Ldb/i;[BLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ldb/i;[BLjava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 3
    iput-object p2, p0, Lwb/c;->V1:[B

    .line 4
    iput-object p3, p0, Lwb/c;->b2:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public M0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public W0([BI)I
    .locals 5

    .line 1
    const-wide/16 v0, 0x18

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lwb/c;->g2:I

    .line 7
    .line 8
    int-to-long v0, v0

    .line 9
    const/4 v2, 0x2

    .line 10
    add-int/lit8 v3, p2, 0x2

    .line 11
    .line 12
    invoke-static {v0, v1, p1, v3}, LFb/a;->f(J[BI)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x8

    .line 16
    .line 17
    iget-object v1, p0, Lwb/c;->V1:[B

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/16 v4, 0x10

    .line 21
    .line 22
    invoke-static {v1, v3, p1, v0, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 23
    .line 24
    .line 25
    add-int/lit8 p1, p2, 0x18

    .line 26
    .line 27
    sget-object v0, Lwb/c;->h2:Lorg/slf4j/Logger;

    .line 28
    .line 29
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    iget-object v1, p0, Lwb/c;->V1:[B

    .line 36
    .line 37
    invoke-static {v1}, LNb/e;->e([B)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v4, p0, Lwb/c;->b2:Ljava/lang/String;

    .line 42
    .line 43
    new-array v2, v2, [Ljava/lang/Object;

    .line 44
    .line 45
    aput-object v1, v2, v3

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    aput-object v4, v2, v1

    .line 49
    .line 50
    const-string v1, "Closing %s (%s)"

    .line 51
    .line 52
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    sub-int/2addr p1, p2

    .line 60
    return p1
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lwb/c;->e1(Ldb/d;Lvb/c;)Lwb/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)Lwb/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "Lwb/d;",
            ">;)",
            "Lwb/d;"
        }
    .end annotation

    .line 1
    new-instance p2, Lwb/d;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lwb/c;->V1:[B

    .line 8
    .line 9
    iget-object v1, p0, Lwb/c;->b2:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {p2, p1, v0, v1}, Lwb/d;-><init>(Ldb/i;[BLjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p2
.end method

.method public f1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lwb/c;->g2:I

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    const/16 v0, 0x58

    .line 2
    .line 3
    invoke-static {v0}, Lvb/b;->U0(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public t([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lwb/c;->V1:[B

    .line 2
    .line 3
    return-void
.end method
