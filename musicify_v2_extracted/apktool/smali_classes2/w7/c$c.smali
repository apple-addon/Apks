.class public final Lw7/c$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw7/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Ljava/lang/String;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lw7/c$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw7/c$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw7/c$c;->a:Lw7/c$c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    check-cast v1, Ljava/lang/String;

    .line 4
    .line 5
    move-object/from16 v14, p2

    .line 6
    .line 7
    check-cast v14, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v0, p3

    .line 10
    .line 11
    check-cast v0, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const-string v2, "subtitle"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 v2, v0, 0x6

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    invoke-interface {v14, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    const/4 v2, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v2, 0x2

    .line 35
    :goto_0
    or-int/2addr v0, v2

    .line 36
    :cond_1
    and-int/lit8 v2, v0, 0x13

    .line 37
    .line 38
    const/16 v3, 0x12

    .line 39
    .line 40
    if-ne v2, v3, :cond_3

    .line 41
    .line 42
    invoke-interface {v14}, Lz0/n;->j()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-interface {v14}, Lz0/n;->I()V

    .line 50
    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_3
    :goto_1
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 54
    .line 55
    invoke-interface {v14, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Lbc/a;

    .line 60
    .line 61
    iget-wide v5, v2, Lbc/a;->B:J

    .line 62
    .line 63
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 64
    .line 65
    invoke-interface {v14, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Lbc/g;

    .line 70
    .line 71
    iget-object v7, v2, Lbc/g;->w:Lg8/a;

    .line 72
    .line 73
    const-wide/16 v8, 0x0

    .line 74
    .line 75
    const-wide/16 v10, 0x0

    .line 76
    .line 77
    const/16 v12, 0x1f

    .line 78
    .line 79
    invoke-static/range {v7 .. v12}, Lg8/a;->a(Lg8/a;JJI)Lg8/a;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    iget-wide v3, v2, Lg8/a;->d:J

    .line 84
    .line 85
    invoke-static {v3, v4}, LO1/p;->c(J)F

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    const/4 v4, -0x2

    .line 90
    int-to-float v4, v4

    .line 91
    add-float/2addr v3, v4

    .line 92
    const-wide v7, 0x100000000L

    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    invoke-static {v7, v8, v3}, LO1/q;->p(JF)J

    .line 98
    .line 99
    .line 100
    move-result-wide v3

    .line 101
    iput-wide v3, v2, Lg8/a;->d:J

    .line 102
    .line 103
    invoke-virtual {v2, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    shl-int/lit8 v0, v0, 0x3

    .line 108
    .line 109
    and-int/lit8 v0, v0, 0x70

    .line 110
    .line 111
    or-int/lit16 v15, v0, 0xc00

    .line 112
    .line 113
    const/4 v11, 0x0

    .line 114
    const/16 v16, 0x7d1

    .line 115
    .line 116
    const/4 v0, 0x0

    .line 117
    const/4 v3, 0x1

    .line 118
    const/4 v4, 0x0

    .line 119
    const-wide/16 v7, 0x0

    .line 120
    .line 121
    const-wide/16 v9, 0x0

    .line 122
    .line 123
    const/4 v12, 0x0

    .line 124
    const/4 v13, 0x0

    .line 125
    invoke-static/range {v0 .. v16}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    .line 126
    .line 127
    .line 128
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object v0
.end method
