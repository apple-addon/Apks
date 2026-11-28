.class public final Lcom/apple/android/music/ui/modal/U$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/ui/modal/U;->a(Lcom/apple/android/music/ui/modal/V;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Lcom/apple/android/music/ui/modal/V;

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/ui/modal/V;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/ui/modal/V;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/U$d;->a:Lcom/apple/android/music/ui/modal/V;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/U$d;->b:Loi/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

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
    invoke-interface {v6}, Lz0/n;->j()Z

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
    invoke-interface {v6}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/U$d;->a:Lcom/apple/android/music/ui/modal/V;

    .line 28
    .line 29
    iget-object p1, p1, Lcom/apple/android/music/ui/modal/V;->d:Ljava/util/List;

    .line 30
    .line 31
    check-cast p1, Ljava/lang/Iterable;

    .line 32
    .line 33
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-eqz p2, :cond_5

    .line 42
    .line 43
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    check-cast p2, Lcom/apple/android/music/ui/modal/V$b;

    .line 48
    .line 49
    iget-object v0, p2, Lcom/apple/android/music/ui/modal/V$b;->a:Ljava/lang/String;

    .line 50
    .line 51
    iget-boolean v1, p2, Lcom/apple/android/music/ui/modal/V$b;->b:Z

    .line 52
    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    const v1, 0x2408dfc8

    .line 56
    .line 57
    .line 58
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 59
    .line 60
    .line 61
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 62
    .line 63
    invoke-interface {v6, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Lbc/a;

    .line 68
    .line 69
    iget-wide v1, v1, Lbc/a;->h:J

    .line 70
    .line 71
    invoke-interface {v6}, Lz0/n;->J()V

    .line 72
    .line 73
    .line 74
    :goto_2
    move-wide v3, v1

    .line 75
    goto :goto_3

    .line 76
    :cond_2
    const v1, 0x240a2149

    .line 77
    .line 78
    .line 79
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 80
    .line 81
    .line 82
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 83
    .line 84
    invoke-interface {v6, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Lbc/a;

    .line 89
    .line 90
    iget-wide v1, v1, Lbc/a;->J:J

    .line 91
    .line 92
    invoke-interface {v6}, Lz0/n;->J()V

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :goto_3
    const v1, -0x40e6d91d

    .line 97
    .line 98
    .line 99
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 100
    .line 101
    .line 102
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/U$d;->b:Loi/a;

    .line 103
    .line 104
    invoke-interface {v6, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    invoke-interface {v6, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    or-int/2addr v2, v5

    .line 113
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    if-nez v2, :cond_3

    .line 118
    .line 119
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 120
    .line 121
    if-ne v5, v2, :cond_4

    .line 122
    .line 123
    :cond_3
    new-instance v5, Lcom/apple/android/music/profiles/J;

    .line 124
    .line 125
    const/4 v2, 0x1

    .line 126
    invoke-direct {v5, v1, v2, p2}, Lcom/apple/android/music/profiles/J;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-interface {v6, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :cond_4
    move-object v1, v5

    .line 133
    check-cast v1, Loi/a;

    .line 134
    .line 135
    invoke-interface {v6}, Lz0/n;->J()V

    .line 136
    .line 137
    .line 138
    const/4 v7, 0x0

    .line 139
    const/16 v8, 0x14

    .line 140
    .line 141
    const/4 v2, 0x0

    .line 142
    const/4 v5, 0x0

    .line 143
    invoke-static/range {v0 .. v8}, Lac/b;->a(Ljava/lang/String;Loi/a;LO0/i;JLz1/X;Lz0/n;II)V

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_5
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    .line 149
    return-object p0
.end method
