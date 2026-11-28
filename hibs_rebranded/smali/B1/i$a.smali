.class public final LB1/i$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LB1/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lzc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LB1/i$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(J)Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Ljava/util/List<",
            "LB1/i$d;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-wide/32 v0, 0x200000

    .line 2
    .line 3
    .line 4
    cmp-long v2, p1, v0

    .line 5
    .line 6
    if-gtz v2, :cond_0

    .line 7
    .line 8
    new-instance v0, LB1/i$d;

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const-wide/16 v5, 0x0

    .line 12
    .line 13
    move-object v3, v0

    .line 14
    move-wide v7, p1

    .line 15
    invoke-direct/range {v3 .. v8}, LB1/i$d;-><init>(IJJ)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, Lcc/u;->k(Ljava/lang/Object;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    div-long v3, p1, v0

    .line 29
    .line 30
    long-to-int v6, v3

    .line 31
    const/4 v3, 0x0

    .line 32
    :goto_0
    if-ge v3, v6, :cond_1

    .line 33
    .line 34
    new-instance v4, LB1/i$d;

    .line 35
    .line 36
    int-to-long v7, v3

    .line 37
    mul-long v9, v7, v0

    .line 38
    .line 39
    const-wide/32 v11, 0x200000

    .line 40
    .line 41
    .line 42
    move-object v7, v4

    .line 43
    move v8, v3

    .line 44
    invoke-direct/range {v7 .. v12}, LB1/i$d;-><init>(IJJ)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    add-int/lit8 v3, v3, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    rem-long v9, p1, v0

    .line 54
    .line 55
    const-wide/16 p1, 0x0

    .line 56
    .line 57
    cmp-long v3, v9, p1

    .line 58
    .line 59
    if-lez v3, :cond_2

    .line 60
    .line 61
    new-instance p1, LB1/i$d;

    .line 62
    .line 63
    int-to-long v3, v6

    .line 64
    mul-long v7, v3, v0

    .line 65
    .line 66
    move-object v5, p1

    .line 67
    invoke-direct/range {v5 .. v10}, LB1/i$d;-><init>(IJJ)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    :cond_2
    return-object v2
.end method
