.class public final synthetic LK/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LU0/d;

.field public final synthetic b:Lkotlin/jvm/internal/F;

.field public final synthetic c:J

.field public final synthetic d:LV0/r;


# direct methods
.method public synthetic constructor <init>(LU0/d;Lkotlin/jvm/internal/F;JLV0/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK/J;->a:LU0/d;

    .line 5
    .line 6
    iput-object p2, p0, LK/J;->b:Lkotlin/jvm/internal/F;

    .line 7
    .line 8
    iput-wide p3, p0, LK/J;->c:J

    .line 9
    .line 10
    iput-object p5, p0, LK/J;->d:LV0/r;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LK/J;->b:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iget-wide v6, v0, LK/J;->c:J

    .line 6
    .line 7
    iget-object v14, v0, LK/J;->d:LV0/r;

    .line 8
    .line 9
    move-object/from16 v2, p1

    .line 10
    .line 11
    check-cast v2, LX0/c;

    .line 12
    .line 13
    invoke-interface {v2}, LX0/c;->Z1()V

    .line 14
    .line 15
    .line 16
    iget-object v0, v0, LK/J;->a:LU0/d;

    .line 17
    .line 18
    invoke-interface {v2}, LX0/e;->E1()LX0/a$b;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    iget-object v3, v3, LX0/a$b;->a:LX0/b;

    .line 23
    .line 24
    iget v4, v0, LU0/d;->a:F

    .line 25
    .line 26
    iget v5, v0, LU0/d;->b:F

    .line 27
    .line 28
    invoke-virtual {v3, v4, v5}, LX0/b;->a(FF)V

    .line 29
    .line 30
    .line 31
    :try_start_0
    iget-object v0, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 32
    .line 33
    move-object v3, v0

    .line 34
    check-cast v3, LV0/O;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 35
    .line 36
    const-wide/16 v8, 0x0

    .line 37
    .line 38
    const-wide/16 v10, 0x0

    .line 39
    .line 40
    const/4 v12, 0x0

    .line 41
    const/4 v13, 0x0

    .line 42
    const/4 v15, 0x0

    .line 43
    const/16 v16, 0x0

    .line 44
    .line 45
    const/16 v17, 0x37a

    .line 46
    .line 47
    move v1, v4

    .line 48
    move/from16 v18, v5

    .line 49
    .line 50
    const-wide/16 v4, 0x0

    .line 51
    .line 52
    move/from16 v19, v18

    .line 53
    .line 54
    :try_start_1
    invoke-static/range {v2 .. v17}, LX0/e;->b1(LX0/e;LV0/O;JJJJFLX0/f;LV0/z;III)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    .line 56
    .line 57
    invoke-interface {v2}, LX0/e;->E1()LX0/a$b;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget-object v0, v0, LX0/a$b;->a:LX0/b;

    .line 62
    .line 63
    neg-float v1, v1

    .line 64
    move/from16 v3, v19

    .line 65
    .line 66
    neg-float v2, v3

    .line 67
    invoke-virtual {v0, v1, v2}, LX0/b;->a(FF)V

    .line 68
    .line 69
    .line 70
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    .line 72
    return-object v0

    .line 73
    :catchall_0
    move-exception v0

    .line 74
    move/from16 v3, v19

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :catchall_1
    move-exception v0

    .line 78
    move v1, v4

    .line 79
    move v3, v5

    .line 80
    :goto_0
    invoke-interface {v2}, LX0/e;->E1()LX0/a$b;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    iget-object v2, v2, LX0/a$b;->a:LX0/b;

    .line 85
    .line 86
    neg-float v1, v1

    .line 87
    neg-float v3, v3

    .line 88
    invoke-virtual {v2, v1, v3}, LX0/b;->a(FF)V

    .line 89
    .line 90
    .line 91
    throw v0
.end method
