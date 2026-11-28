.class public final synthetic Lw0/w2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:LH0/h;

.field public final synthetic L:I

.field public final synthetic M:I

.field public final synthetic Q:I

.field public final synthetic a:Loi/a;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Lw0/n4;

.field public final synthetic d:F

.field public final synthetic e:Z

.field public final synthetic f:LV0/f0;

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic j:F

.field public final synthetic k:J

.field public final synthetic l:Loi/p;

.field public final synthetic x:Lw0/x2;

.field public final synthetic y:Lw0/O2;


# direct methods
.method public synthetic constructor <init>(Loi/a;LO0/i;Lw0/n4;FZLV0/f0;JJFJLoi/p;Lw0/x2;Lw0/O2;LH0/h;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/w2;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/w2;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/w2;->c:Lw0/n4;

    .line 9
    .line 10
    iput p4, p0, Lw0/w2;->d:F

    .line 11
    .line 12
    iput-boolean p5, p0, Lw0/w2;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lw0/w2;->f:LV0/f0;

    .line 15
    .line 16
    iput-wide p7, p0, Lw0/w2;->g:J

    .line 17
    .line 18
    iput-wide p9, p0, Lw0/w2;->h:J

    .line 19
    .line 20
    iput p11, p0, Lw0/w2;->j:F

    .line 21
    .line 22
    iput-wide p12, p0, Lw0/w2;->k:J

    .line 23
    .line 24
    iput-object p14, p0, Lw0/w2;->l:Loi/p;

    .line 25
    .line 26
    iput-object p15, p0, Lw0/w2;->x:Lw0/x2;

    .line 27
    .line 28
    move-object/from16 p1, p16

    .line 29
    .line 30
    iput-object p1, p0, Lw0/w2;->y:Lw0/O2;

    .line 31
    .line 32
    move-object/from16 p1, p17

    .line 33
    .line 34
    iput-object p1, p0, Lw0/w2;->H:LH0/h;

    .line 35
    .line 36
    move/from16 p1, p18

    .line 37
    .line 38
    iput p1, p0, Lw0/w2;->L:I

    .line 39
    .line 40
    move/from16 p1, p19

    .line 41
    .line 42
    iput p1, p0, Lw0/w2;->M:I

    .line 43
    .line 44
    move/from16 p1, p20

    .line 45
    .line 46
    iput p1, p0, Lw0/w2;->Q:I

    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v17, p1

    .line 4
    .line 5
    check-cast v17, Lz0/n;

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
    iget v1, v0, Lw0/w2;->L:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v18

    .line 22
    iget v1, v0, Lw0/w2;->M:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v19

    .line 28
    iget-object v1, v0, Lw0/w2;->H:LH0/h;

    .line 29
    .line 30
    iget v2, v0, Lw0/w2;->Q:I

    .line 31
    .line 32
    iget-object v3, v0, Lw0/w2;->a:Loi/a;

    .line 33
    .line 34
    move-object/from16 v16, v1

    .line 35
    .line 36
    iget-object v1, v0, Lw0/w2;->b:LO0/i;

    .line 37
    .line 38
    move/from16 v20, v2

    .line 39
    .line 40
    iget-object v2, v0, Lw0/w2;->c:Lw0/n4;

    .line 41
    .line 42
    move-object v4, v3

    .line 43
    iget v3, v0, Lw0/w2;->d:F

    .line 44
    .line 45
    move-object v5, v4

    .line 46
    iget-boolean v4, v0, Lw0/w2;->e:Z

    .line 47
    .line 48
    move-object v6, v5

    .line 49
    iget-object v5, v0, Lw0/w2;->f:LV0/f0;

    .line 50
    .line 51
    move-object v8, v6

    .line 52
    iget-wide v6, v0, Lw0/w2;->g:J

    .line 53
    .line 54
    move-object v10, v8

    .line 55
    iget-wide v8, v0, Lw0/w2;->h:J

    .line 56
    .line 57
    move-object v11, v10

    .line 58
    iget v10, v0, Lw0/w2;->j:F

    .line 59
    .line 60
    move-object v13, v11

    .line 61
    iget-wide v11, v0, Lw0/w2;->k:J

    .line 62
    .line 63
    move-object v14, v13

    .line 64
    iget-object v13, v0, Lw0/w2;->l:Loi/p;

    .line 65
    .line 66
    move-object v15, v14

    .line 67
    iget-object v14, v0, Lw0/w2;->x:Lw0/x2;

    .line 68
    .line 69
    iget-object v0, v0, Lw0/w2;->y:Lw0/O2;

    .line 70
    .line 71
    move-object/from16 v21, v15

    .line 72
    .line 73
    move-object v15, v0

    .line 74
    move-object/from16 v0, v21

    .line 75
    .line 76
    invoke-static/range {v0 .. v20}, Lw0/N2;->a(Loi/a;LO0/i;Lw0/n4;FZLV0/f0;JJFJLoi/p;Lw0/x2;Lw0/O2;LH0/h;Lz0/n;III)V

    .line 77
    .line 78
    .line 79
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object v0
.end method
