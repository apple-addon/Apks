.class public LCb/b;
.super Lvb/d;
.source "SourceFile"

# interfaces
.implements Llb/e;


# instance fields
.field public p2:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ldb/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lvb/d;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LCb/b;->p2:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public J0()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lvb/b;->G0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x10c

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    invoke-super {p0}, Lvb/b;->J0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return v0
.end method

.method public M()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ldb/q;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LCb/b;->p2:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public M0([BI)I
    .locals 6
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
    if-ne v0, v1, :cond_1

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
    new-instance v3, Ltb/a;

    .line 29
    .line 30
    invoke-direct {v3}, Ltb/a;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, p1, v0, v1}, Ltb/a;->g([BII)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    add-int/2addr v2, v4

    .line 38
    iget-object v4, p0, LCb/b;->p2:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move v4, v0

    .line 44
    :goto_0
    invoke-virtual {v3}, Ltb/a;->d()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-lez v5, :cond_0

    .line 49
    .line 50
    add-int v5, v0, v1

    .line 51
    .line 52
    if-ge v2, v5, :cond_0

    .line 53
    .line 54
    invoke-virtual {v3}, Ltb/a;->d()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    add-int/2addr v4, v2

    .line 59
    new-instance v3, Ltb/a;

    .line 60
    .line 61
    invoke-direct {v3}, Ltb/a;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, p1, v4, v1}, Ltb/a;->g([BII)I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    add-int/2addr v2, v4

    .line 69
    iget-object v5, p0, LCb/b;->p2:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v5, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    sub-int/2addr v2, p2

    .line 76
    return v2

    .line 77
    :cond_1
    new-instance p1, Llb/h;

    .line 78
    .line 79
    const-string p2, "Expected structureSize = 9"

    .line 80
    .line 81
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1
.end method

.method public W0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
