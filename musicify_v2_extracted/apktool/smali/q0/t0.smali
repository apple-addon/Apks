.class public final synthetic Lq0/t0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:J

.field public final synthetic L:J

.field public final synthetic M:LH0/h;

.field public final synthetic a:LO0/i$a;

.field public final synthetic b:Lq0/B0;

.field public final synthetic c:LH0/h;

.field public final synthetic d:LH0/h;

.field public final synthetic e:LH0/h;

.field public final synthetic f:LH0/h;

.field public final synthetic g:I

.field public final synthetic h:Z

.field public final synthetic j:La0/a;

.field public final synthetic k:F

.field public final synthetic l:J

.field public final synthetic x:J

.field public final synthetic y:J


# direct methods
.method public synthetic constructor <init>(LO0/i$a;Lq0/B0;LH0/h;LH0/h;LH0/h;LH0/h;IZLa0/a;FJJJJJLH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/t0;->a:LO0/i$a;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/t0;->b:Lq0/B0;

    .line 7
    .line 8
    iput-object p3, p0, Lq0/t0;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Lq0/t0;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, Lq0/t0;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lq0/t0;->f:LH0/h;

    .line 15
    .line 16
    iput p7, p0, Lq0/t0;->g:I

    .line 17
    .line 18
    iput-boolean p8, p0, Lq0/t0;->h:Z

    .line 19
    .line 20
    iput-object p9, p0, Lq0/t0;->j:La0/a;

    .line 21
    .line 22
    iput p10, p0, Lq0/t0;->k:F

    .line 23
    .line 24
    iput-wide p11, p0, Lq0/t0;->l:J

    .line 25
    .line 26
    iput-wide p13, p0, Lq0/t0;->x:J

    .line 27
    .line 28
    move-wide p1, p15

    .line 29
    iput-wide p1, p0, Lq0/t0;->y:J

    .line 30
    .line 31
    move-wide/from16 p1, p17

    .line 32
    .line 33
    iput-wide p1, p0, Lq0/t0;->H:J

    .line 34
    .line 35
    move-wide/from16 p1, p19

    .line 36
    .line 37
    iput-wide p1, p0, Lq0/t0;->L:J

    .line 38
    .line 39
    move-object/from16 p1, p21

    .line 40
    .line 41
    iput-object p1, p0, Lq0/t0;->M:LH0/h;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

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
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    const v1, 0x30001

    .line 15
    .line 16
    .line 17
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 18
    .line 19
    .line 20
    move-result v22

    .line 21
    iget-object v5, v0, Lq0/t0;->f:LH0/h;

    .line 22
    .line 23
    iget-object v1, v0, Lq0/t0;->M:LH0/h;

    .line 24
    .line 25
    iget-object v2, v0, Lq0/t0;->a:LO0/i$a;

    .line 26
    .line 27
    move-object/from16 v20, v1

    .line 28
    .line 29
    iget-object v1, v0, Lq0/t0;->b:Lq0/B0;

    .line 30
    .line 31
    move-object v3, v2

    .line 32
    iget-object v2, v0, Lq0/t0;->c:LH0/h;

    .line 33
    .line 34
    move-object v4, v3

    .line 35
    iget-object v3, v0, Lq0/t0;->d:LH0/h;

    .line 36
    .line 37
    move-object v6, v4

    .line 38
    iget-object v4, v0, Lq0/t0;->e:LH0/h;

    .line 39
    .line 40
    move-object v7, v6

    .line 41
    iget v6, v0, Lq0/t0;->g:I

    .line 42
    .line 43
    move-object v8, v7

    .line 44
    iget-boolean v7, v0, Lq0/t0;->h:Z

    .line 45
    .line 46
    move-object v9, v8

    .line 47
    iget-object v8, v0, Lq0/t0;->j:La0/a;

    .line 48
    .line 49
    move-object v10, v9

    .line 50
    iget v9, v0, Lq0/t0;->k:F

    .line 51
    .line 52
    move-object v12, v10

    .line 53
    iget-wide v10, v0, Lq0/t0;->l:J

    .line 54
    .line 55
    move-object v14, v12

    .line 56
    iget-wide v12, v0, Lq0/t0;->x:J

    .line 57
    .line 58
    move-object/from16 v16, v14

    .line 59
    .line 60
    iget-wide v14, v0, Lq0/t0;->y:J

    .line 61
    .line 62
    move-object/from16 v17, v1

    .line 63
    .line 64
    move-object/from16 v18, v2

    .line 65
    .line 66
    iget-wide v1, v0, Lq0/t0;->H:J

    .line 67
    .line 68
    move-wide/from16 p1, v1

    .line 69
    .line 70
    iget-wide v0, v0, Lq0/t0;->L:J

    .line 71
    .line 72
    move-object/from16 v2, v18

    .line 73
    .line 74
    move-wide/from16 v18, v0

    .line 75
    .line 76
    move-object/from16 v0, v16

    .line 77
    .line 78
    move-object/from16 v1, v17

    .line 79
    .line 80
    move-wide/from16 v16, p1

    .line 81
    .line 82
    invoke-static/range {v0 .. v22}, Lq0/z0;->a(LO0/i$a;Lq0/B0;LH0/h;LH0/h;LH0/h;LH0/h;IZLa0/a;FJJJJJLH0/h;Lz0/n;I)V

    .line 83
    .line 84
    .line 85
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object v0
.end method
