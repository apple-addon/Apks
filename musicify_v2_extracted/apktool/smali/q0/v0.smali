.class public final synthetic Lq0/v0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:J

.field public final synthetic L:J

.field public final synthetic M:J

.field public final synthetic Q:LH0/h;

.field public final synthetic T:I

.field public final synthetic U:I

.field public final synthetic a:LS/K;

.field public final synthetic b:LO0/i$a;

.field public final synthetic c:Lq0/B0;

.field public final synthetic d:LH0/h;

.field public final synthetic e:LH0/h;

.field public final synthetic f:LH0/h;

.field public final synthetic g:LH0/h;

.field public final synthetic h:I

.field public final synthetic j:Z

.field public final synthetic k:La0/a;

.field public final synthetic l:F

.field public final synthetic x:J

.field public final synthetic y:J


# direct methods
.method public synthetic constructor <init>(LS/K;LO0/i$a;Lq0/B0;LH0/h;LH0/h;LH0/h;LH0/h;IZLa0/a;FJJJJJLH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/v0;->a:LS/K;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/v0;->b:LO0/i$a;

    .line 7
    .line 8
    iput-object p3, p0, Lq0/v0;->c:Lq0/B0;

    .line 9
    .line 10
    iput-object p4, p0, Lq0/v0;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, Lq0/v0;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lq0/v0;->f:LH0/h;

    .line 15
    .line 16
    iput-object p7, p0, Lq0/v0;->g:LH0/h;

    .line 17
    .line 18
    iput p8, p0, Lq0/v0;->h:I

    .line 19
    .line 20
    iput-boolean p9, p0, Lq0/v0;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, Lq0/v0;->k:La0/a;

    .line 23
    .line 24
    iput p11, p0, Lq0/v0;->l:F

    .line 25
    .line 26
    iput-wide p12, p0, Lq0/v0;->x:J

    .line 27
    .line 28
    iput-wide p14, p0, Lq0/v0;->y:J

    .line 29
    .line 30
    move-wide/from16 p1, p16

    .line 31
    .line 32
    iput-wide p1, p0, Lq0/v0;->H:J

    .line 33
    .line 34
    move-wide/from16 p1, p18

    .line 35
    .line 36
    iput-wide p1, p0, Lq0/v0;->L:J

    .line 37
    .line 38
    move-wide/from16 p1, p20

    .line 39
    .line 40
    iput-wide p1, p0, Lq0/v0;->M:J

    .line 41
    .line 42
    move-object/from16 p1, p22

    .line 43
    .line 44
    iput-object p1, p0, Lq0/v0;->Q:LH0/h;

    .line 45
    .line 46
    move/from16 p1, p23

    .line 47
    .line 48
    iput p1, p0, Lq0/v0;->T:I

    .line 49
    .line 50
    move/from16 p1, p24

    .line 51
    .line 52
    iput p1, p0, Lq0/v0;->U:I

    .line 53
    .line 54
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v22, p1

    .line 4
    .line 5
    check-cast v22, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget v1, v0, Lq0/v0;->T:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v23

    .line 22
    iget v1, v0, Lq0/v0;->U:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v24

    .line 28
    iget-object v1, v0, Lq0/v0;->a:LS/K;

    .line 29
    .line 30
    iget-object v6, v0, Lq0/v0;->g:LH0/h;

    .line 31
    .line 32
    iget-object v2, v0, Lq0/v0;->Q:LH0/h;

    .line 33
    .line 34
    move-object v3, v1

    .line 35
    iget-object v1, v0, Lq0/v0;->b:LO0/i$a;

    .line 36
    .line 37
    move-object/from16 v21, v2

    .line 38
    .line 39
    iget-object v2, v0, Lq0/v0;->c:Lq0/B0;

    .line 40
    .line 41
    move-object v4, v3

    .line 42
    iget-object v3, v0, Lq0/v0;->d:LH0/h;

    .line 43
    .line 44
    move-object v5, v4

    .line 45
    iget-object v4, v0, Lq0/v0;->e:LH0/h;

    .line 46
    .line 47
    move-object v7, v5

    .line 48
    iget-object v5, v0, Lq0/v0;->f:LH0/h;

    .line 49
    .line 50
    move-object v8, v7

    .line 51
    iget v7, v0, Lq0/v0;->h:I

    .line 52
    .line 53
    move-object v9, v8

    .line 54
    iget-boolean v8, v0, Lq0/v0;->j:Z

    .line 55
    .line 56
    move-object v10, v9

    .line 57
    iget-object v9, v0, Lq0/v0;->k:La0/a;

    .line 58
    .line 59
    move-object v11, v10

    .line 60
    iget v10, v0, Lq0/v0;->l:F

    .line 61
    .line 62
    move-object v13, v11

    .line 63
    iget-wide v11, v0, Lq0/v0;->x:J

    .line 64
    .line 65
    move-object v15, v13

    .line 66
    iget-wide v13, v0, Lq0/v0;->y:J

    .line 67
    .line 68
    move-object/from16 v16, v1

    .line 69
    .line 70
    move-object/from16 v17, v2

    .line 71
    .line 72
    iget-wide v1, v0, Lq0/v0;->H:J

    .line 73
    .line 74
    move-wide/from16 v18, v1

    .line 75
    .line 76
    iget-wide v1, v0, Lq0/v0;->L:J

    .line 77
    .line 78
    move-wide/from16 p1, v1

    .line 79
    .line 80
    iget-wide v0, v0, Lq0/v0;->M:J

    .line 81
    .line 82
    move-object/from16 v2, v17

    .line 83
    .line 84
    move-wide/from16 v25, v0

    .line 85
    .line 86
    move-object v0, v15

    .line 87
    move-object/from16 v1, v16

    .line 88
    .line 89
    move-wide/from16 v15, v18

    .line 90
    .line 91
    move-wide/from16 v17, p1

    .line 92
    .line 93
    move-wide/from16 v19, v25

    .line 94
    .line 95
    invoke-static/range {v0 .. v24}, Lq0/z0;->b(LS/K;LO0/i$a;Lq0/B0;LH0/h;LH0/h;LH0/h;LH0/h;IZLa0/a;FJJJJJLH0/h;Lz0/n;II)V

    .line 96
    .line 97
    .line 98
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    .line 100
    return-object v0
.end method
