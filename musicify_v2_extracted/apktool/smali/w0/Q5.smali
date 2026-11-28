.class public final synthetic Lw0/Q5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic L:I

.field public final synthetic M:Loi/l;

.field public final synthetic Q:Lz1/X;

.field public final synthetic T:I

.field public final synthetic U:I

.field public final synthetic V:I

.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LO0/i;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:LD1/n;

.field public final synthetic f:LD1/p;

.field public final synthetic g:LD1/f;

.field public final synthetic h:J

.field public final synthetic j:LK1/i;

.field public final synthetic k:LK1/h;

.field public final synthetic l:J

.field public final synthetic x:I

.field public final synthetic y:Z


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/Q5;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/Q5;->b:LO0/i;

    .line 7
    .line 8
    iput-wide p3, p0, Lw0/Q5;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, Lw0/Q5;->d:J

    .line 11
    .line 12
    iput-object p7, p0, Lw0/Q5;->e:LD1/n;

    .line 13
    .line 14
    iput-object p8, p0, Lw0/Q5;->f:LD1/p;

    .line 15
    .line 16
    iput-object p9, p0, Lw0/Q5;->g:LD1/f;

    .line 17
    .line 18
    iput-wide p10, p0, Lw0/Q5;->h:J

    .line 19
    .line 20
    iput-object p12, p0, Lw0/Q5;->j:LK1/i;

    .line 21
    .line 22
    iput-object p13, p0, Lw0/Q5;->k:LK1/h;

    .line 23
    .line 24
    iput-wide p14, p0, Lw0/Q5;->l:J

    .line 25
    .line 26
    move/from16 p1, p16

    .line 27
    .line 28
    iput p1, p0, Lw0/Q5;->x:I

    .line 29
    .line 30
    move/from16 p1, p17

    .line 31
    .line 32
    iput-boolean p1, p0, Lw0/Q5;->y:Z

    .line 33
    .line 34
    move/from16 p1, p18

    .line 35
    .line 36
    iput p1, p0, Lw0/Q5;->H:I

    .line 37
    .line 38
    move/from16 p1, p19

    .line 39
    .line 40
    iput p1, p0, Lw0/Q5;->L:I

    .line 41
    .line 42
    move-object/from16 p1, p20

    .line 43
    .line 44
    iput-object p1, p0, Lw0/Q5;->M:Loi/l;

    .line 45
    .line 46
    move-object/from16 p1, p21

    .line 47
    .line 48
    iput-object p1, p0, Lw0/Q5;->Q:Lz1/X;

    .line 49
    .line 50
    move/from16 p1, p22

    .line 51
    .line 52
    iput p1, p0, Lw0/Q5;->T:I

    .line 53
    .line 54
    move/from16 p1, p23

    .line 55
    .line 56
    iput p1, p0, Lw0/Q5;->U:I

    .line 57
    .line 58
    move/from16 p1, p24

    .line 59
    .line 60
    iput p1, p0, Lw0/Q5;->V:I

    .line 61
    .line 62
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
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget v1, v0, Lw0/Q5;->T:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v22

    .line 22
    iget v1, v0, Lw0/Q5;->U:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v23

    .line 28
    iget-object v1, v0, Lw0/Q5;->Q:Lz1/X;

    .line 29
    .line 30
    iget v2, v0, Lw0/Q5;->V:I

    .line 31
    .line 32
    iget-object v3, v0, Lw0/Q5;->a:Ljava/lang/String;

    .line 33
    .line 34
    move-object/from16 v20, v1

    .line 35
    .line 36
    iget-object v1, v0, Lw0/Q5;->b:LO0/i;

    .line 37
    .line 38
    move/from16 v24, v2

    .line 39
    .line 40
    move-object v4, v3

    .line 41
    iget-wide v2, v0, Lw0/Q5;->c:J

    .line 42
    .line 43
    move-object v6, v4

    .line 44
    iget-wide v4, v0, Lw0/Q5;->d:J

    .line 45
    .line 46
    move-object v7, v6

    .line 47
    iget-object v6, v0, Lw0/Q5;->e:LD1/n;

    .line 48
    .line 49
    move-object v8, v7

    .line 50
    iget-object v7, v0, Lw0/Q5;->f:LD1/p;

    .line 51
    .line 52
    move-object v9, v8

    .line 53
    iget-object v8, v0, Lw0/Q5;->g:LD1/f;

    .line 54
    .line 55
    move-object v11, v9

    .line 56
    iget-wide v9, v0, Lw0/Q5;->h:J

    .line 57
    .line 58
    move-object v12, v11

    .line 59
    iget-object v11, v0, Lw0/Q5;->j:LK1/i;

    .line 60
    .line 61
    move-object v13, v12

    .line 62
    iget-object v12, v0, Lw0/Q5;->k:LK1/h;

    .line 63
    .line 64
    move-object v15, v13

    .line 65
    iget-wide v13, v0, Lw0/Q5;->l:J

    .line 66
    .line 67
    move-object/from16 v16, v15

    .line 68
    .line 69
    iget v15, v0, Lw0/Q5;->x:I

    .line 70
    .line 71
    move-object/from16 v17, v1

    .line 72
    .line 73
    iget-boolean v1, v0, Lw0/Q5;->y:Z

    .line 74
    .line 75
    move/from16 v18, v1

    .line 76
    .line 77
    iget v1, v0, Lw0/Q5;->H:I

    .line 78
    .line 79
    move/from16 v19, v1

    .line 80
    .line 81
    iget v1, v0, Lw0/Q5;->L:I

    .line 82
    .line 83
    iget-object v0, v0, Lw0/Q5;->M:Loi/l;

    .line 84
    .line 85
    move/from16 v25, v19

    .line 86
    .line 87
    move-object/from16 v19, v0

    .line 88
    .line 89
    move-object/from16 v0, v16

    .line 90
    .line 91
    move/from16 v16, v18

    .line 92
    .line 93
    move/from16 v18, v1

    .line 94
    .line 95
    move-object/from16 v1, v17

    .line 96
    .line 97
    move/from16 v17, v25

    .line 98
    .line 99
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 100
    .line 101
    .line 102
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object v0
.end method
