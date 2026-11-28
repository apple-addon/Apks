.class public final synthetic Lw0/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:LH0/h;

.field public final synthetic L:F

.field public final synthetic a:LO0/i;

.field public final synthetic b:Lx0/a0;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:LH0/h;

.field public final synthetic h:Lz1/X;

.field public final synthetic j:Lz1/X;

.field public final synthetic k:Loi/a;

.field public final synthetic l:LS/e$f;

.field public final synthetic x:LO0/e$a;

.field public final synthetic y:LH0/h;


# direct methods
.method public synthetic constructor <init>(LO0/i;Lx0/a0;JJJJLH0/h;Lz1/X;Lz1/X;Loi/a;LS/e$f;LO0/e$a;LH0/h;LH0/h;FI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/u;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/u;->b:Lx0/a0;

    .line 7
    .line 8
    iput-wide p3, p0, Lw0/u;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, Lw0/u;->d:J

    .line 11
    .line 12
    iput-wide p7, p0, Lw0/u;->e:J

    .line 13
    .line 14
    iput-wide p9, p0, Lw0/u;->f:J

    .line 15
    .line 16
    iput-object p11, p0, Lw0/u;->g:LH0/h;

    .line 17
    .line 18
    iput-object p12, p0, Lw0/u;->h:Lz1/X;

    .line 19
    .line 20
    iput-object p13, p0, Lw0/u;->j:Lz1/X;

    .line 21
    .line 22
    iput-object p14, p0, Lw0/u;->k:Loi/a;

    .line 23
    .line 24
    iput-object p15, p0, Lw0/u;->l:LS/e$f;

    .line 25
    .line 26
    move-object/from16 p1, p16

    .line 27
    .line 28
    iput-object p1, p0, Lw0/u;->x:LO0/e$a;

    .line 29
    .line 30
    move-object/from16 p1, p17

    .line 31
    .line 32
    iput-object p1, p0, Lw0/u;->y:LH0/h;

    .line 33
    .line 34
    move-object/from16 p1, p18

    .line 35
    .line 36
    iput-object p1, p0, Lw0/u;->H:LH0/h;

    .line 37
    .line 38
    move/from16 p1, p19

    .line 39
    .line 40
    iput p1, p0, Lw0/u;->L:F

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v19, p1

    .line 4
    .line 5
    check-cast v19, Lz0/n;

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
    const/4 v1, 0x1

    .line 15
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v20

    .line 19
    iget-object v1, v0, Lw0/u;->H:LH0/h;

    .line 20
    .line 21
    iget v2, v0, Lw0/u;->L:F

    .line 22
    .line 23
    iget-object v3, v0, Lw0/u;->a:LO0/i;

    .line 24
    .line 25
    move-object/from16 v17, v1

    .line 26
    .line 27
    iget-object v1, v0, Lw0/u;->b:Lx0/a0;

    .line 28
    .line 29
    move/from16 v18, v2

    .line 30
    .line 31
    move-object v4, v3

    .line 32
    iget-wide v2, v0, Lw0/u;->c:J

    .line 33
    .line 34
    move-object v6, v4

    .line 35
    iget-wide v4, v0, Lw0/u;->d:J

    .line 36
    .line 37
    move-object v8, v6

    .line 38
    iget-wide v6, v0, Lw0/u;->e:J

    .line 39
    .line 40
    move-object v10, v8

    .line 41
    iget-wide v8, v0, Lw0/u;->f:J

    .line 42
    .line 43
    move-object v11, v10

    .line 44
    iget-object v10, v0, Lw0/u;->g:LH0/h;

    .line 45
    .line 46
    move-object v12, v11

    .line 47
    iget-object v11, v0, Lw0/u;->h:Lz1/X;

    .line 48
    .line 49
    move-object v13, v12

    .line 50
    iget-object v12, v0, Lw0/u;->j:Lz1/X;

    .line 51
    .line 52
    move-object v14, v13

    .line 53
    iget-object v13, v0, Lw0/u;->k:Loi/a;

    .line 54
    .line 55
    move-object v15, v14

    .line 56
    iget-object v14, v0, Lw0/u;->l:LS/e$f;

    .line 57
    .line 58
    move-object/from16 v16, v15

    .line 59
    .line 60
    iget-object v15, v0, Lw0/u;->x:LO0/e$a;

    .line 61
    .line 62
    iget-object v0, v0, Lw0/u;->y:LH0/h;

    .line 63
    .line 64
    move-object/from16 v21, v16

    .line 65
    .line 66
    move-object/from16 v16, v0

    .line 67
    .line 68
    move-object/from16 v0, v21

    .line 69
    .line 70
    invoke-static/range {v0 .. v20}, Lw0/v;->c(LO0/i;Lx0/a0;JJJJLH0/h;Lz1/X;Lz1/X;Loi/a;LS/e$f;LO0/e$a;LH0/h;LH0/h;FLz0/n;I)V

    .line 71
    .line 72
    .line 73
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object v0
.end method
