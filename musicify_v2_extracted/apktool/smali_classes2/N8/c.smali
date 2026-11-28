.class public final LN8/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN8/c$a;,
        LN8/c$b;,
        LN8/c$c;,
        LN8/c$d;
    }
.end annotation


# static fields
.field public static final Companion:LN8/c$c;

.field public static final v:[Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public c:Ljava/lang/String;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SupportAnnotationUsage"
        }
    .end annotation
.end field

.field public d:Ljava/lang/String;

.field public e:I

.field public f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/lang/Integer;

.field public h:Ljava/lang/String;

.field public i:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;>;"
        }
    .end annotation
.end field

.field public l:LN8/c$d;

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;

.field public o:Ljava/lang/String;

.field public p:Ljava/lang/String;

.field public q:Ljava/lang/String;

.field public r:Z

.field public s:Z

.field public t:Ljava/lang/String;

.field public u:Z


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, LN8/c$c;

    .line 3
    .line 4
    invoke-direct {v1}, LN8/c$c;-><init>()V

    .line 5
    .line 6
    .line 7
    sput-object v1, LN8/c;->Companion:LN8/c$c;

    .line 8
    .line 9
    new-instance v1, Lfk/e;

    .line 10
    .line 11
    sget-object v2, Lfk/S;->a:Lfk/S;

    .line 12
    .line 13
    invoke-direct {v1, v2}, Lfk/e;-><init>(Lbk/c;)V

    .line 14
    .line 15
    .line 16
    new-instance v3, Lfk/L;

    .line 17
    .line 18
    sget-object v4, Lfk/o0;->a:Lfk/o0;

    .line 19
    .line 20
    invoke-direct {v3, v4, v4}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 21
    .line 22
    .line 23
    new-instance v5, Lfk/L;

    .line 24
    .line 25
    sget-object v6, Lfk/h;->a:Lfk/h;

    .line 26
    .line 27
    invoke-direct {v5, v4, v6}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 28
    .line 29
    .line 30
    new-instance v6, Lfk/e;

    .line 31
    .line 32
    new-instance v7, Lfk/L;

    .line 33
    .line 34
    invoke-direct {v7, v4, v2}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {v6, v7}, Lfk/e;-><init>(Lbk/c;)V

    .line 38
    .line 39
    .line 40
    const/16 v2, 0x14

    .line 41
    .line 42
    new-array v2, v2, [Lbk/c;

    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    aput-object v0, v2, v4

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    aput-object v0, v2, v4

    .line 49
    .line 50
    const/4 v4, 0x2

    .line 51
    aput-object v0, v2, v4

    .line 52
    .line 53
    const/4 v4, 0x3

    .line 54
    aput-object v0, v2, v4

    .line 55
    .line 56
    const/4 v4, 0x4

    .line 57
    aput-object v0, v2, v4

    .line 58
    .line 59
    const/4 v4, 0x5

    .line 60
    aput-object v1, v2, v4

    .line 61
    .line 62
    const/4 v1, 0x6

    .line 63
    aput-object v0, v2, v1

    .line 64
    .line 65
    const/4 v1, 0x7

    .line 66
    aput-object v0, v2, v1

    .line 67
    .line 68
    const/16 v1, 0x8

    .line 69
    .line 70
    aput-object v3, v2, v1

    .line 71
    .line 72
    const/16 v1, 0x9

    .line 73
    .line 74
    aput-object v5, v2, v1

    .line 75
    .line 76
    const/16 v1, 0xa

    .line 77
    .line 78
    aput-object v6, v2, v1

    .line 79
    .line 80
    const/16 v1, 0xb

    .line 81
    .line 82
    aput-object v0, v2, v1

    .line 83
    .line 84
    const/16 v1, 0xc

    .line 85
    .line 86
    aput-object v0, v2, v1

    .line 87
    .line 88
    const/16 v1, 0xd

    .line 89
    .line 90
    aput-object v0, v2, v1

    .line 91
    .line 92
    const/16 v1, 0xe

    .line 93
    .line 94
    aput-object v0, v2, v1

    .line 95
    .line 96
    const/16 v1, 0xf

    .line 97
    .line 98
    aput-object v0, v2, v1

    .line 99
    .line 100
    const/16 v1, 0x10

    .line 101
    .line 102
    aput-object v0, v2, v1

    .line 103
    .line 104
    const/16 v1, 0x11

    .line 105
    .line 106
    aput-object v0, v2, v1

    .line 107
    .line 108
    const/16 v1, 0x12

    .line 109
    .line 110
    aput-object v0, v2, v1

    .line 111
    .line 112
    const/16 v1, 0x13

    .line 113
    .line 114
    aput-object v0, v2, v1

    .line 115
    .line 116
    sput-object v2, LN8/c;->v:[Lbk/c;

    .line 117
    .line 118
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, LN8/c;->k:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LN8/c;->k:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    new-instance v0, Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "s"

    .line 26
    .line 27
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LN8/c;->k:Ljava/util/List;

    .line 31
    .line 32
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    return-void
.end method
