.class public abstract Lb9/d0;
.super Lb9/Z;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lb9/d0;",
        "Lb9/Z;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic d:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb9/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static x1(Lb9/d0;Ljava/lang/String;ZLjava/lang/String;LI/s0;Loi/l;LI/x0;I)V
    .locals 15

    .line 1
    move/from16 v0, p7

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x20

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    new-instance v1, LQ9/d;

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    invoke-direct {v1, v2}, LQ9/d;-><init>(I)V

    .line 11
    .line 12
    .line 13
    move-object v4, v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object/from16 v4, p4

    .line 16
    .line 17
    :goto_0
    and-int/lit16 v0, v0, 0x80

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    new-instance v0, LRb/e;

    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    invoke-direct {v0, v1}, LRb/e;-><init>(I)V

    .line 25
    .line 26
    .line 27
    move-object v10, v0

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object/from16 v10, p6

    .line 30
    .line 31
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    const-string v0, "email"

    .line 35
    .line 36
    move-object/from16 v6, p1

    .line 37
    .line 38
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/ui/modal/V;

    .line 42
    .line 43
    const v1, 0x7f14053e

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const v2, 0x7f14053d

    .line 51
    .line 52
    .line 53
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {p0, v2, v3}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    new-instance v11, Lcom/apple/android/music/ui/modal/V$b;

    .line 62
    .line 63
    const v3, 0x7f140295

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    const-string v5, "getString(...)"

    .line 71
    .line 72
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    new-instance v7, Lb9/a0;

    .line 76
    .line 77
    const/4 v8, 0x0

    .line 78
    invoke-direct {v7, v8, v10}, Lb9/a0;-><init>(ILoi/a;)V

    .line 79
    .line 80
    .line 81
    const/4 v12, 0x2

    .line 82
    invoke-direct {v11, v3, v7, v12}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 83
    .line 84
    .line 85
    new-instance v13, Lcom/apple/android/music/ui/modal/V$b;

    .line 86
    .line 87
    const v3, 0x7f14053c

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v14

    .line 94
    invoke-static {v14, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance v3, Lb9/b0;

    .line 98
    .line 99
    move-object v5, p0

    .line 100
    move/from16 v7, p2

    .line 101
    .line 102
    move-object/from16 v8, p3

    .line 103
    .line 104
    move-object/from16 v9, p5

    .line 105
    .line 106
    invoke-direct/range {v3 .. v10}, Lb9/b0;-><init>(Loi/a;Lb9/d0;Ljava/lang/String;ZLjava/lang/String;Loi/l;Loi/a;)V

    .line 107
    .line 108
    .line 109
    invoke-direct {v13, v14, v3, v12}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 110
    .line 111
    .line 112
    filled-new-array {v11, v13}, [Lcom/apple/android/music/ui/modal/V$b;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    const/4 v4, 0x0

    .line 121
    const/16 v6, 0x38

    .line 122
    .line 123
    move-object/from16 p1, v0

    .line 124
    .line 125
    move-object/from16 p2, v1

    .line 126
    .line 127
    move-object/from16 p3, v2

    .line 128
    .line 129
    move-object/from16 p4, v3

    .line 130
    .line 131
    move-object/from16 p5, v4

    .line 132
    .line 133
    move/from16 p6, v6

    .line 134
    .line 135
    invoke-direct/range {p1 .. p6}, Lcom/apple/android/music/ui/modal/V;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/android/music/ui/modal/V$a;I)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0, v0}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 139
    .line 140
    .line 141
    return-void
.end method
