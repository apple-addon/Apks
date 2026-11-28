.class public final Lcom/apple/android/music/connect/fragments/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic c:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;Ljava/util/List;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/connect/fragments/ReportConcernFragment;",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/connect/fragments/c;->a:Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/connect/fragments/c;->b:Ljava/util/List;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/connect/fragments/c;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget p1, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->c:I

    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/connect/fragments/c;->a:Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->t1()Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p2}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->getSelectedConcernFlow()LQj/x0;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-static {p2, v5}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    check-cast p2, Ljava/lang/String;

    .line 47
    .line 48
    iget-object v0, p0, Lcom/apple/android/music/connect/fragments/c;->b:Ljava/util/List;

    .line 49
    .line 50
    iget p0, p0, Lcom/apple/android/music/connect/fragments/c;->c:I

    .line 51
    .line 52
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Ljava/util/Map$Entry;

    .line 57
    .line 58
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    const v1, -0x5336264d

    .line 67
    .line 68
    .line 69
    invoke-interface {v5, v1}, Lz0/n;->P(I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v5, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    invoke-interface {v5, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    or-int/2addr v1, v2

    .line 81
    invoke-interface {v5, p0}, Lz0/n;->e(I)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    or-int/2addr v1, v2

    .line 86
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    if-nez v1, :cond_2

    .line 91
    .line 92
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 93
    .line 94
    if-ne v2, v1, :cond_3

    .line 95
    .line 96
    :cond_2
    new-instance v2, Lcom/apple/android/music/connect/fragments/b;

    .line 97
    .line 98
    invoke-direct {v2, p1, v0, p0}, Lcom/apple/android/music/connect/fragments/b;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;Ljava/util/List;I)V

    .line 99
    .line 100
    .line 101
    invoke-interface {v5, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :cond_3
    move-object v1, v2

    .line 105
    check-cast v1, Loi/l;

    .line 106
    .line 107
    invoke-interface {v5}, Lz0/n;->J()V

    .line 108
    .line 109
    .line 110
    const/4 v6, 0x0

    .line 111
    const/16 v7, 0x3c

    .line 112
    .line 113
    const/4 v2, 0x0

    .line 114
    const/4 v3, 0x0

    .line 115
    const/4 v4, 0x0

    .line 116
    move v0, p2

    .line 117
    invoke-static/range {v0 .. v7}, Lw0/c0;->a(ZLoi/l;LO0/i;ZLw0/V;Lz0/n;II)V

    .line 118
    .line 119
    .line 120
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0
.end method
