.class public final LUb/p$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUb/p;->d(Ljava/util/List;IIILjava/util/Map;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/c0;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz1/c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lb0/L0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;IILjava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz1/c;",
            ">;II",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lb0/L0;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUb/p$a;->a:Ljava/util/List;

    .line 5
    .line 6
    iput p2, p0, LUb/p$a;->b:I

    .line 7
    .line 8
    iput p3, p0, LUb/p$a;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LUb/p$a;->d:Ljava/util/Map;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LS/c0;

    .line 2
    .line 3
    move-object v5, p2

    .line 4
    check-cast v5, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$FlowRow"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_4

    .line 34
    :cond_1
    :goto_0
    iget-object p1, p0, LUb/p$a;->a:Ljava/util/List;

    .line 35
    .line 36
    check-cast p1, Ljava/lang/Iterable;

    .line 37
    .line 38
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const/4 p2, 0x0

    .line 43
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    if-eqz p3, :cond_4

    .line 48
    .line 49
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    add-int/lit8 v7, p2, 0x1

    .line 54
    .line 55
    if-ltz p2, :cond_3

    .line 56
    .line 57
    check-cast p3, Lz1/c;

    .line 58
    .line 59
    iget v0, p0, LUb/p$a;->b:I

    .line 60
    .line 61
    if-ge p2, v0, :cond_2

    .line 62
    .line 63
    :goto_2
    move-object v1, p3

    .line 64
    goto :goto_3

    .line 65
    :cond_2
    new-instance p3, Lz1/c;

    .line 66
    .line 67
    const-string p2, ""

    .line 68
    .line 69
    invoke-direct {p3, p2}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :goto_3
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 74
    .line 75
    sget p3, Ls7/I;->a:F

    .line 76
    .line 77
    invoke-static {p2, p3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-object v3, p0, LUb/p$a;->d:Ljava/util/Map;

    .line 82
    .line 83
    const/4 v6, 0x6

    .line 84
    iget v2, p0, LUb/p$a;->c:I

    .line 85
    .line 86
    const/4 v4, 0x0

    .line 87
    invoke-static/range {v0 .. v6}, LUb/p;->a(LO0/i;Lz1/c;ILjava/util/Map;LH/b0;Lz0/n;I)V

    .line 88
    .line 89
    .line 90
    move p2, v7

    .line 91
    goto :goto_1

    .line 92
    :cond_3
    invoke-static {}, Lbi/o;->z()V

    .line 93
    .line 94
    .line 95
    const/4 p0, 0x0

    .line 96
    throw p0

    .line 97
    :cond_4
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0
.end method
