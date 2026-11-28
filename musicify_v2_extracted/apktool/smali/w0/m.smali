.class public final synthetic Lw0/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic L:I

.field public final synthetic M:I

.field public final synthetic a:Loi/a;

.field public final synthetic b:LH0/h;

.field public final synthetic c:LO0/i;

.field public final synthetic d:Loi/p;

.field public final synthetic e:Loi/p;

.field public final synthetic f:LH0/h;

.field public final synthetic g:LV0/f0;

.field public final synthetic h:J

.field public final synthetic j:J

.field public final synthetic k:J

.field public final synthetic l:J

.field public final synthetic x:F

.field public final synthetic y:LS1/H;


# direct methods
.method public synthetic constructor <init>(Loi/a;LH0/h;LO0/i;Loi/p;Loi/p;LH0/h;LV0/f0;JJJJFLS1/H;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/m;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/m;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/m;->c:LO0/i;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/m;->d:Loi/p;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/m;->e:Loi/p;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/m;->f:LH0/h;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/m;->g:LV0/f0;

    .line 17
    .line 18
    iput-wide p8, p0, Lw0/m;->h:J

    .line 19
    .line 20
    iput-wide p10, p0, Lw0/m;->j:J

    .line 21
    .line 22
    iput-wide p12, p0, Lw0/m;->k:J

    .line 23
    .line 24
    iput-wide p14, p0, Lw0/m;->l:J

    .line 25
    .line 26
    move/from16 p1, p16

    .line 27
    .line 28
    iput p1, p0, Lw0/m;->x:F

    .line 29
    .line 30
    move-object/from16 p1, p17

    .line 31
    .line 32
    iput-object p1, p0, Lw0/m;->y:LS1/H;

    .line 33
    .line 34
    move/from16 p1, p18

    .line 35
    .line 36
    iput p1, p0, Lw0/m;->H:I

    .line 37
    .line 38
    move/from16 p1, p19

    .line 39
    .line 40
    iput p1, p0, Lw0/m;->L:I

    .line 41
    .line 42
    move/from16 p1, p20

    .line 43
    .line 44
    iput p1, p0, Lw0/m;->M:I

    .line 45
    .line 46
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
    iget v1, v0, Lw0/m;->H:I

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
    iget v1, v0, Lw0/m;->L:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v19

    .line 28
    iget-object v1, v0, Lw0/m;->b:LH0/h;

    .line 29
    .line 30
    iget-object v2, v0, Lw0/m;->y:LS1/H;

    .line 31
    .line 32
    iget v3, v0, Lw0/m;->M:I

    .line 33
    .line 34
    iget-object v4, v0, Lw0/m;->a:Loi/a;

    .line 35
    .line 36
    move-object/from16 v16, v2

    .line 37
    .line 38
    iget-object v2, v0, Lw0/m;->c:LO0/i;

    .line 39
    .line 40
    move/from16 v20, v3

    .line 41
    .line 42
    iget-object v3, v0, Lw0/m;->d:Loi/p;

    .line 43
    .line 44
    move-object v5, v4

    .line 45
    iget-object v4, v0, Lw0/m;->e:Loi/p;

    .line 46
    .line 47
    move-object v6, v5

    .line 48
    iget-object v5, v0, Lw0/m;->f:LH0/h;

    .line 49
    .line 50
    move-object v7, v6

    .line 51
    iget-object v6, v0, Lw0/m;->g:LV0/f0;

    .line 52
    .line 53
    move-object v9, v7

    .line 54
    iget-wide v7, v0, Lw0/m;->h:J

    .line 55
    .line 56
    move-object v11, v9

    .line 57
    iget-wide v9, v0, Lw0/m;->j:J

    .line 58
    .line 59
    move-object v13, v11

    .line 60
    iget-wide v11, v0, Lw0/m;->k:J

    .line 61
    .line 62
    move-object v15, v13

    .line 63
    iget-wide v13, v0, Lw0/m;->l:J

    .line 64
    .line 65
    iget v0, v0, Lw0/m;->x:F

    .line 66
    .line 67
    move-object/from16 v21, v15

    .line 68
    .line 69
    move v15, v0

    .line 70
    move-object/from16 v0, v21

    .line 71
    .line 72
    invoke-static/range {v0 .. v20}, Lw0/n;->a(Loi/a;LH0/h;LO0/i;Loi/p;Loi/p;LH0/h;LV0/f0;JJJJFLS1/H;Lz0/n;III)V

    .line 73
    .line 74
    .line 75
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object v0
.end method
