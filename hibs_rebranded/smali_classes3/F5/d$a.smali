.class public LF5/d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF5/d;->b()Lja/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "LK5/g<",
        "Ljava/util/List<",
        "Ljava/lang/String;",
        ">;>;",
        "Lja/G<",
        "Ljava/util/List<",
        "Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;",
        ">;>;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LF5/d;


# direct methods
.method public constructor <init>(LF5/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF5/d$a;->a:LF5/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LK5/g;)Lja/G;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK5/g<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)",
            "Lja/G<",
            "Ljava/util/List<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;",
            ">;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, LK5/g;->a()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Ljava/util/List;

    .line 11
    .line 12
    if-eqz v1, :cond_4

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x5

    .line 19
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x0

    .line 24
    :goto_0
    if-ge v3, v2, :cond_4

    .line 25
    .line 26
    new-instance v4, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;

    .line 27
    .line 28
    invoke-direct {v4}, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    check-cast v5, Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v4, v5}, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;->setUri(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    new-instance v5, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v6, "apply: job\uff1a "

    .line 46
    .line 47
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    const-string v6, "WeightMusicCoverFetchH"

    .line 58
    .line 59
    invoke-static {v6, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    instance-of v5, p1, LK5/f;

    .line 63
    .line 64
    if-eqz v5, :cond_0

    .line 65
    .line 66
    const-string v5, "\u767e\u5ea6"

    .line 67
    .line 68
    invoke-virtual {v4, v5}, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;->setBelong(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_0
    instance-of v5, p1, LK5/p;

    .line 73
    .line 74
    if-eqz v5, :cond_1

    .line 75
    .line 76
    const-string v5, "\u7f51\u6613\u4e91"

    .line 77
    .line 78
    invoke-virtual {v4, v5}, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;->setBelong(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_1
    instance-of v5, p1, LK5/l;

    .line 83
    .line 84
    if-eqz v5, :cond_2

    .line 85
    .line 86
    const-string v5, "\u9177\u72d7"

    .line 87
    .line 88
    invoke-virtual {v4, v5}, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;->setBelong(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    instance-of v5, p1, LK5/j;

    .line 93
    .line 94
    if-eqz v5, :cond_3

    .line 95
    .line 96
    const-string v5, "\u6b4c\u8bcd\u8ff7"

    .line 97
    .line 98
    invoke-virtual {v4, v5}, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;->setBelong(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    const-string v5, "\u672a\u77e5"

    .line 103
    .line 104
    invoke-virtual {v4, v5}, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;->setBelong(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    :goto_1
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    add-int/lit8 v3, v3, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_4
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    return-object p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, LK5/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LF5/d$a;->a(LK5/g;)Lja/G;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
