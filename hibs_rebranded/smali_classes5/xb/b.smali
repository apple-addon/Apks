.class public Lxb/b;
.super Lvb/d;
.source "SourceFile"


# static fields
.field public static final x2:I = 0x48


# instance fields
.field public final p2:B

.field public q2:[LLb/k;


# direct methods
.method public constructor <init>(Ldb/i;B)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lvb/d;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    iput-byte p2, p0, Lxb/b;->p2:B

    .line 5
    .line 6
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
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x9

    .line 6
    .line 7
    if-ne v0, v1, :cond_3

    .line 8
    .line 9
    add-int/lit8 v0, p2, 0x2

    .line 10
    .line 11
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    add-int/2addr v0, v1

    .line 20
    add-int/lit8 v1, p2, 0x4

    .line 21
    .line 22
    invoke-static {p1, v1}, LFb/a;->b([BI)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    add-int/lit8 v2, p2, 0x8

    .line 27
    .line 28
    new-instance v3, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-virtual {p0}, Lxb/b;->b1()Lob/c;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    if-nez v4, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v4, p1, v2, v1}, Lob/c;->g([BII)I

    .line 41
    .line 42
    .line 43
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4}, Lob/c;->h()I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-lez v4, :cond_2

    .line 51
    .line 52
    add-int/2addr v2, v4

    .line 53
    add-int v4, v0, v1

    .line 54
    .line 55
    if-lt v2, v4, :cond_0

    .line 56
    .line 57
    :cond_2
    :goto_0
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    new-array p1, p1, [LLb/k;

    .line 62
    .line 63
    invoke-interface {v3, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, [LLb/k;

    .line 68
    .line 69
    iput-object p1, p0, Lxb/b;->q2:[LLb/k;

    .line 70
    .line 71
    sub-int/2addr v2, p2

    .line 72
    return v2

    .line 73
    :cond_3
    new-instance p1, Llb/h;

    .line 74
    .line 75
    const-string p2, "Expected structureSize = 9"

    .line 76
    .line 77
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw p1
.end method

.method public W0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final b1()Lob/c;
    .locals 3

    .line 1
    iget-byte v0, p0, Lxb/b;->p2:B

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    new-instance v0, Lob/c;

    .line 7
    .line 8
    invoke-virtual {p0}, Lvb/b;->t0()Ldb/i;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-direct {v0, v1, v2}, Lob/c;-><init>(Ldb/i;Z)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return-object v0
.end method

.method public c1()[LLb/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lxb/b;->q2:[LLb/k;

    .line 2
    .line 3
    return-object v0
.end method
