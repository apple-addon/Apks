.class public final synthetic Lw0/P5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:Lz1/X;

.field public final synthetic L:I

.field public final synthetic M:I

.field public final synthetic Q:I

.field public final synthetic a:Lz1/c;

.field public final synthetic b:LO0/i;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:LK1/h;

.field public final synthetic g:J

.field public final synthetic h:I

.field public final synthetic j:Z

.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic x:Ljava/util/Map;

.field public final synthetic y:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/P5;->a:Lz1/c;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/P5;->b:LO0/i;

    .line 7
    .line 8
    iput-wide p3, p0, Lw0/P5;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, Lw0/P5;->d:J

    .line 11
    .line 12
    iput-wide p7, p0, Lw0/P5;->e:J

    .line 13
    .line 14
    iput-object p9, p0, Lw0/P5;->f:LK1/h;

    .line 15
    .line 16
    iput-wide p10, p0, Lw0/P5;->g:J

    .line 17
    .line 18
    iput p12, p0, Lw0/P5;->h:I

    .line 19
    .line 20
    iput-boolean p13, p0, Lw0/P5;->j:Z

    .line 21
    .line 22
    iput p14, p0, Lw0/P5;->k:I

    .line 23
    .line 24
    iput p15, p0, Lw0/P5;->l:I

    .line 25
    .line 26
    move-object/from16 p1, p16

    .line 27
    .line 28
    iput-object p1, p0, Lw0/P5;->x:Ljava/util/Map;

    .line 29
    .line 30
    move-object/from16 p1, p17

    .line 31
    .line 32
    iput-object p1, p0, Lw0/P5;->y:Loi/l;

    .line 33
    .line 34
    move-object/from16 p1, p18

    .line 35
    .line 36
    iput-object p1, p0, Lw0/P5;->H:Lz1/X;

    .line 37
    .line 38
    move/from16 p1, p19

    .line 39
    .line 40
    iput p1, p0, Lw0/P5;->L:I

    .line 41
    .line 42
    move/from16 p1, p20

    .line 43
    .line 44
    iput p1, p0, Lw0/P5;->M:I

    .line 45
    .line 46
    move/from16 p1, p21

    .line 47
    .line 48
    iput p1, p0, Lw0/P5;->Q:I

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v18, p1

    .line 4
    .line 5
    check-cast v18, Lz0/n;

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
    iget v1, v0, Lw0/P5;->L:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v19

    .line 22
    iget v1, v0, Lw0/P5;->M:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v20

    .line 28
    iget-object v1, v0, Lw0/P5;->H:Lz1/X;

    .line 29
    .line 30
    iget v2, v0, Lw0/P5;->Q:I

    .line 31
    .line 32
    iget-object v3, v0, Lw0/P5;->a:Lz1/c;

    .line 33
    .line 34
    move-object/from16 v17, v1

    .line 35
    .line 36
    iget-object v1, v0, Lw0/P5;->b:LO0/i;

    .line 37
    .line 38
    move/from16 v21, v2

    .line 39
    .line 40
    move-object v4, v3

    .line 41
    iget-wide v2, v0, Lw0/P5;->c:J

    .line 42
    .line 43
    move-object v6, v4

    .line 44
    iget-wide v4, v0, Lw0/P5;->d:J

    .line 45
    .line 46
    move-object v8, v6

    .line 47
    iget-wide v6, v0, Lw0/P5;->e:J

    .line 48
    .line 49
    move-object v9, v8

    .line 50
    iget-object v8, v0, Lw0/P5;->f:LK1/h;

    .line 51
    .line 52
    move-object v11, v9

    .line 53
    iget-wide v9, v0, Lw0/P5;->g:J

    .line 54
    .line 55
    move-object v12, v11

    .line 56
    iget v11, v0, Lw0/P5;->h:I

    .line 57
    .line 58
    move-object v13, v12

    .line 59
    iget-boolean v12, v0, Lw0/P5;->j:Z

    .line 60
    .line 61
    move-object v14, v13

    .line 62
    iget v13, v0, Lw0/P5;->k:I

    .line 63
    .line 64
    move-object v15, v14

    .line 65
    iget v14, v0, Lw0/P5;->l:I

    .line 66
    .line 67
    move-object/from16 v16, v15

    .line 68
    .line 69
    iget-object v15, v0, Lw0/P5;->x:Ljava/util/Map;

    .line 70
    .line 71
    iget-object v0, v0, Lw0/P5;->y:Loi/l;

    .line 72
    .line 73
    move-object/from16 v22, v16

    .line 74
    .line 75
    move-object/from16 v16, v0

    .line 76
    .line 77
    move-object/from16 v0, v22

    .line 78
    .line 79
    invoke-static/range {v0 .. v21}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 80
    .line 81
    .line 82
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object v0
.end method
