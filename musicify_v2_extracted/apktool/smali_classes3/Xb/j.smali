.class public final LXb/j;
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lz1/X;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lz1/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LXb/j;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LXb/j;->b:Lz1/X;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v21, p1

    .line 4
    .line 5
    check-cast v21, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface/range {v21 .. v21}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface/range {v21 .. v21}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    const/16 v23, 0x0

    .line 32
    .line 33
    const v24, 0x1fffe

    .line 34
    .line 35
    .line 36
    iget-object v1, v0, LXb/j;->a:Ljava/lang/String;

    .line 37
    .line 38
    move-object v2, v1

    .line 39
    const/4 v1, 0x0

    .line 40
    move-object v4, v2

    .line 41
    const-wide/16 v2, 0x0

    .line 42
    .line 43
    move-object v6, v4

    .line 44
    const-wide/16 v4, 0x0

    .line 45
    .line 46
    move-object v7, v6

    .line 47
    const/4 v6, 0x0

    .line 48
    move-object v8, v7

    .line 49
    const/4 v7, 0x0

    .line 50
    move-object v9, v8

    .line 51
    const/4 v8, 0x0

    .line 52
    move-object v11, v9

    .line 53
    const-wide/16 v9, 0x0

    .line 54
    .line 55
    move-object v12, v11

    .line 56
    const/4 v11, 0x0

    .line 57
    move-object v13, v12

    .line 58
    const/4 v12, 0x0

    .line 59
    move-object v15, v13

    .line 60
    const-wide/16 v13, 0x0

    .line 61
    .line 62
    move-object/from16 v16, v15

    .line 63
    .line 64
    const/4 v15, 0x0

    .line 65
    move-object/from16 v17, v16

    .line 66
    .line 67
    const/16 v16, 0x0

    .line 68
    .line 69
    move-object/from16 v18, v17

    .line 70
    .line 71
    const/16 v17, 0x0

    .line 72
    .line 73
    move-object/from16 v19, v18

    .line 74
    .line 75
    const/16 v18, 0x0

    .line 76
    .line 77
    move-object/from16 v20, v19

    .line 78
    .line 79
    const/16 v19, 0x0

    .line 80
    .line 81
    iget-object v0, v0, LXb/j;->b:Lz1/X;

    .line 82
    .line 83
    const/16 v22, 0x0

    .line 84
    .line 85
    move-object/from16 v25, v20

    .line 86
    .line 87
    move-object/from16 v20, v0

    .line 88
    .line 89
    move-object/from16 v0, v25

    .line 90
    .line 91
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 92
    .line 93
    .line 94
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 95
    .line 96
    return-object v0
.end method
