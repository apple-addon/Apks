.class public abstract Lu8/a$g;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lu8/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Lx8/i;",
        "N:",
        "Lv8/g;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:J

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TN;>;"
        }
    .end annotation
.end field

.field public final synthetic c:Lu8/a;


# direct methods
.method public constructor <init>(Lu8/a;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu8/a$g;->c:Lu8/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-wide p2, p0, Lu8/a$g;->a:J

    .line 7
    .line 8
    new-instance p1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lu8/a$g;->b:Ljava/util/List;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public a()Lu8/a$g;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lu8/a$g<",
            "TS;TN;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    new-instance v2, Lorg/apache/commons/lang3/mutable/MutableLong;

    .line 4
    .line 5
    invoke-direct {v2}, Lorg/apache/commons/lang3/mutable/MutableLong;-><init>()V

    .line 6
    .line 7
    .line 8
    :goto_0
    iget-wide v3, p0, Lu8/a$g;->a:J

    .line 9
    .line 10
    invoke-virtual {v2}, Lorg/apache/commons/lang3/mutable/MutableLong;->getValue()Ljava/lang/Long;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    invoke-virtual {p0, v3, v4, v5}, Lu8/a$g;->c(JLjava/lang/Long;)Lw8/d;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    iget-object v4, p0, Lu8/a$g;->c:Lu8/a;

    .line 19
    .line 20
    invoke-virtual {p0}, Lu8/a$g;->d()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    const/4 v6, 0x2

    .line 25
    new-array v6, v6, [Lh8/a;

    .line 26
    .line 27
    sget-object v7, Lh8/a;->Xc:Lh8/a;

    .line 28
    .line 29
    aput-object v7, v6, v1

    .line 30
    .line 31
    sget-object v7, Lh8/a;->b:Lh8/a;

    .line 32
    .line 33
    aput-object v7, v6, v0

    .line 34
    .line 35
    invoke-static {v4, v3, v5, v6}, Lu8/a;->z(Lu8/a;Lg8/f;Ljava/lang/String;[Lh8/a;)Lg8/g;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Lw8/e;

    .line 40
    .line 41
    invoke-virtual {v3}, Lw8/e;->l()Lx8/b;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    if-eqz v4, :cond_0

    .line 46
    .line 47
    invoke-virtual {v4}, Lx8/b;->i()Lx8/j;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    if-eqz v4, :cond_0

    .line 52
    .line 53
    invoke-virtual {v4}, Lx8/j;->i()[Lx8/i;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    if-eqz v4, :cond_0

    .line 58
    .line 59
    array-length v5, v4

    .line 60
    const/4 v6, 0x0

    .line 61
    :goto_1
    if-ge v6, v5, :cond_0

    .line 62
    .line 63
    aget-object v7, v4, v6

    .line 64
    .line 65
    iget-object v8, p0, Lu8/a$g;->b:Ljava/util/List;

    .line 66
    .line 67
    invoke-virtual {p0, v7}, Lu8/a$g;->b(Lx8/i;)Lv8/g;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    invoke-interface {v8, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    add-int/2addr v6, v0

    .line 75
    goto :goto_1

    .line 76
    :cond_0
    sget-object v4, Lh8/a;->b:Lh8/a;

    .line 77
    .line 78
    invoke-virtual {v3}, Lg8/g;->f()I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    invoke-virtual {v4, v5}, Lh8/a;->c(I)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_1

    .line 87
    .line 88
    return-object p0

    .line 89
    :cond_1
    invoke-virtual {v3}, Lw8/e;->j()Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    if-eqz v3, :cond_3

    .line 94
    .line 95
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 96
    .line 97
    .line 98
    move-result-wide v4

    .line 99
    invoke-virtual {v2}, Lorg/apache/commons/lang3/mutable/MutableLong;->getValue()Ljava/lang/Long;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 104
    .line 105
    .line 106
    move-result-wide v6

    .line 107
    cmp-long v8, v4, v6

    .line 108
    .line 109
    if-eqz v8, :cond_2

    .line 110
    .line 111
    invoke-virtual {v2, v3}, Lorg/apache/commons/lang3/mutable/MutableLong;->add(Ljava/lang/Number;)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_2
    new-instance v0, Lcom/hierynomus/protocol/transport/TransportException;

    .line 116
    .line 117
    const-string v1, "NetrShareEnum resume handle not updated."

    .line 118
    .line 119
    invoke-direct {v0, v1}, Lcom/hierynomus/protocol/transport/TransportException;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw v0

    .line 123
    :cond_3
    new-instance v0, Lcom/hierynomus/protocol/transport/TransportException;

    .line 124
    .line 125
    const-string v1, "NetrShareEnum resume handle null."

    .line 126
    .line 127
    invoke-direct {v0, v1}, Lcom/hierynomus/protocol/transport/TransportException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw v0
.end method

.method public abstract b(Lx8/i;)Lv8/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)TN;"
        }
    .end annotation
.end method

.method public abstract c(JLjava/lang/Long;)Lw8/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/lang/Long;",
            ")",
            "Lw8/d<",
            "+",
            "Lx8/b<",
            "+",
            "Lx8/j<",
            "TS;>;>;>;"
        }
    .end annotation
.end method

.method public abstract d()Ljava/lang/String;
.end method

.method public e()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TN;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lu8/a$g;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method
