.class public final Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->w1(LB7/e;LA7/a$a;Ljava/util/List;Lt7/e;LU/L;FLmh/w;Lz0/n;I)V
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LRb/d;

.field public final synthetic c:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

.field public final synthetic d:LN8/q;


# direct methods
.method public constructor <init>(Ljava/lang/String;LRb/d;Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LN8/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$d;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$d;->b:LRb/d;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$d;->c:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$d;->d:LN8/q;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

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
    invoke-interface {v4}, Lz0/n;->j()Z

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
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_1

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 28
    .line 29
    const/16 p2, 0xa

    .line 30
    .line 31
    int-to-float p2, p2

    .line 32
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 33
    .line 34
    invoke-interface {v4, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lbc/l;

    .line 39
    .line 40
    iget v0, v0, Lbc/l;->b:F

    .line 41
    .line 42
    invoke-static {p1, v0, p2}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const/high16 p2, 0x3f800000    # 1.0f

    .line 47
    .line 48
    invoke-static {p1, p2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const p1, 0x6d57cf76

    .line 53
    .line 54
    .line 55
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 56
    .line 57
    .line 58
    sget-wide p1, LV0/y;->e:J

    .line 59
    .line 60
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 61
    .line 62
    invoke-interface {v4, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Lbc/a;

    .line 67
    .line 68
    iget-wide v2, v2, Lbc/a;->J:J

    .line 69
    .line 70
    invoke-interface {v4, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Lbc/a;

    .line 75
    .line 76
    iget-wide v10, v1, Lbc/a;->Z:J

    .line 77
    .line 78
    invoke-interface {v4}, Lz0/n;->J()V

    .line 79
    .line 80
    .line 81
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$d;->b:LRb/d;

    .line 82
    .line 83
    iget-object v2, v1, LRb/b;->c:Lm7/d;

    .line 84
    .line 85
    iget v2, v2, Lm7/d;->a:I

    .line 86
    .line 87
    invoke-static {v2}, LF3/m;->c(I)J

    .line 88
    .line 89
    .line 90
    move-result-wide v8

    .line 91
    iget-boolean v1, v1, LRb/b;->a:Z

    .line 92
    .line 93
    if-eqz v1, :cond_2

    .line 94
    .line 95
    sget-wide p1, LV0/y;->b:J

    .line 96
    .line 97
    :cond_2
    move-wide v6, p1

    .line 98
    new-instance v2, LSb/g4;

    .line 99
    .line 100
    move-object v5, v2

    .line 101
    invoke-direct/range {v5 .. v11}, LSb/g4;-><init>(JJJ)V

    .line 102
    .line 103
    .line 104
    const p1, 0x7aed22ff

    .line 105
    .line 106
    .line 107
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 108
    .line 109
    .line 110
    iget-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$d;->c:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 111
    .line 112
    invoke-interface {v4, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$d;->d:LN8/q;

    .line 117
    .line 118
    invoke-interface {v4, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    or-int/2addr p2, v3

    .line 123
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    if-nez p2, :cond_3

    .line 128
    .line 129
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 130
    .line 131
    if-ne v3, p2, :cond_4

    .line 132
    .line 133
    :cond_3
    new-instance v3, Lcom/apple/android/music/collection2/fragment/w;

    .line 134
    .line 135
    invoke-direct {v3, p1, v1}, Lcom/apple/android/music/collection2/fragment/w;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LN8/q;)V

    .line 136
    .line 137
    .line 138
    invoke-interface {v4, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    :cond_4
    check-cast v3, Loi/a;

    .line 142
    .line 143
    invoke-interface {v4}, Lz0/n;->J()V

    .line 144
    .line 145
    .line 146
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$d;->a:Ljava/lang/String;

    .line 147
    .line 148
    const/4 v5, 0x0

    .line 149
    const/4 v6, 0x0

    .line 150
    invoke-static/range {v0 .. v6}, LSb/e4;->a(LO0/i;Ljava/lang/String;LSb/g4;Loi/a;Lz0/n;II)V

    .line 151
    .line 152
    .line 153
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object p0
.end method
