.class public final synthetic LX/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:LP/o$a;

.field public final synthetic L:LH0/h;

.field public final synthetic M:I

.field public final synthetic Q:I

.field public final synthetic a:LO0/i;

.field public final synthetic b:LX/d;

.field public final synthetic c:LS/T0;

.field public final synthetic d:LO/D0;

.field public final synthetic e:LO/v1;

.field public final synthetic f:Z

.field public final synthetic g:LK/X0;

.field public final synthetic h:I

.field public final synthetic j:F

.field public final synthetic k:LX/n;

.field public final synthetic l:LX/a;

.field public final synthetic x:Loi/l;

.field public final synthetic y:LO0/e$b;


# direct methods
.method public synthetic constructor <init>(LO0/i;LX/d;LS/T0;LO/D0;LO/v1;ZLK/X0;IFLX/n;LX/a;Loi/l;LO0/e$b;LP/o$a;LH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/e;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LX/e;->b:LX/d;

    .line 7
    .line 8
    iput-object p3, p0, LX/e;->c:LS/T0;

    .line 9
    .line 10
    iput-object p4, p0, LX/e;->d:LO/D0;

    .line 11
    .line 12
    iput-object p5, p0, LX/e;->e:LO/v1;

    .line 13
    .line 14
    iput-boolean p6, p0, LX/e;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, LX/e;->g:LK/X0;

    .line 17
    .line 18
    iput p8, p0, LX/e;->h:I

    .line 19
    .line 20
    iput p9, p0, LX/e;->j:F

    .line 21
    .line 22
    iput-object p10, p0, LX/e;->k:LX/n;

    .line 23
    .line 24
    iput-object p11, p0, LX/e;->l:LX/a;

    .line 25
    .line 26
    iput-object p12, p0, LX/e;->x:Loi/l;

    .line 27
    .line 28
    iput-object p13, p0, LX/e;->y:LO0/e$b;

    .line 29
    .line 30
    iput-object p14, p0, LX/e;->H:LP/o$a;

    .line 31
    .line 32
    iput-object p15, p0, LX/e;->L:LH0/h;

    .line 33
    .line 34
    move/from16 p1, p16

    .line 35
    .line 36
    iput p1, p0, LX/e;->M:I

    .line 37
    .line 38
    move/from16 p1, p17

    .line 39
    .line 40
    iput p1, p0, LX/e;->Q:I

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    check-cast v15, Lz0/n;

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
    iget v1, v0, LX/e;->M:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v16

    .line 22
    iget v1, v0, LX/e;->Q:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v17

    .line 28
    iget-object v2, v0, LX/e;->c:LS/T0;

    .line 29
    .line 30
    iget-object v14, v0, LX/e;->L:LH0/h;

    .line 31
    .line 32
    iget-object v1, v0, LX/e;->a:LO0/i;

    .line 33
    .line 34
    move-object v3, v1

    .line 35
    iget-object v1, v0, LX/e;->b:LX/d;

    .line 36
    .line 37
    move-object v4, v3

    .line 38
    iget-object v3, v0, LX/e;->d:LO/D0;

    .line 39
    .line 40
    move-object v5, v4

    .line 41
    iget-object v4, v0, LX/e;->e:LO/v1;

    .line 42
    .line 43
    move-object v6, v5

    .line 44
    iget-boolean v5, v0, LX/e;->f:Z

    .line 45
    .line 46
    move-object v7, v6

    .line 47
    iget-object v6, v0, LX/e;->g:LK/X0;

    .line 48
    .line 49
    move-object v8, v7

    .line 50
    iget v7, v0, LX/e;->h:I

    .line 51
    .line 52
    move-object v9, v8

    .line 53
    iget v8, v0, LX/e;->j:F

    .line 54
    .line 55
    move-object v10, v9

    .line 56
    iget-object v9, v0, LX/e;->k:LX/n;

    .line 57
    .line 58
    move-object v11, v10

    .line 59
    iget-object v10, v0, LX/e;->l:LX/a;

    .line 60
    .line 61
    move-object v12, v11

    .line 62
    iget-object v11, v0, LX/e;->x:Loi/l;

    .line 63
    .line 64
    move-object v13, v12

    .line 65
    iget-object v12, v0, LX/e;->y:LO0/e$b;

    .line 66
    .line 67
    iget-object v0, v0, LX/e;->H:LP/o$a;

    .line 68
    .line 69
    move-object/from16 v18, v13

    .line 70
    .line 71
    move-object v13, v0

    .line 72
    move-object/from16 v0, v18

    .line 73
    .line 74
    invoke-static/range {v0 .. v17}, LX/j;->a(LO0/i;LX/d;LS/T0;LO/D0;LO/v1;ZLK/X0;IFLX/n;LX/a;Loi/l;LO0/e$b;LP/o$a;LH0/h;Lz0/n;II)V

    .line 75
    .line 76
    .line 77
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object v0
.end method
