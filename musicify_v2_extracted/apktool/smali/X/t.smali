.class public final synthetic LX/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:LH0/h;

.field public final synthetic L:I

.field public final synthetic M:I

.field public final synthetic a:LX/d;

.field public final synthetic b:LO0/i;

.field public final synthetic c:LS/T0;

.field public final synthetic d:LX/n;

.field public final synthetic e:I

.field public final synthetic f:F

.field public final synthetic g:LO0/e$b;

.field public final synthetic h:LO/v1;

.field public final synthetic j:Z

.field public final synthetic k:Loi/l;

.field public final synthetic l:LX/a;

.field public final synthetic x:LP/o$a;

.field public final synthetic y:LK/X0;


# direct methods
.method public synthetic constructor <init>(LX/d;LO0/i;LS/T0;LX/n;IFLO0/e$b;LO/v1;ZLoi/l;LX/a;LP/o$a;LK/X0;LH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/t;->a:LX/d;

    .line 5
    .line 6
    iput-object p2, p0, LX/t;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, LX/t;->c:LS/T0;

    .line 9
    .line 10
    iput-object p4, p0, LX/t;->d:LX/n;

    .line 11
    .line 12
    iput p5, p0, LX/t;->e:I

    .line 13
    .line 14
    iput p6, p0, LX/t;->f:F

    .line 15
    .line 16
    iput-object p7, p0, LX/t;->g:LO0/e$b;

    .line 17
    .line 18
    iput-object p8, p0, LX/t;->h:LO/v1;

    .line 19
    .line 20
    iput-boolean p9, p0, LX/t;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, LX/t;->k:Loi/l;

    .line 23
    .line 24
    iput-object p11, p0, LX/t;->l:LX/a;

    .line 25
    .line 26
    iput-object p12, p0, LX/t;->x:LP/o$a;

    .line 27
    .line 28
    iput-object p13, p0, LX/t;->y:LK/X0;

    .line 29
    .line 30
    iput-object p14, p0, LX/t;->H:LH0/h;

    .line 31
    .line 32
    iput p15, p0, LX/t;->L:I

    .line 33
    .line 34
    move/from16 p1, p16

    .line 35
    .line 36
    iput p1, p0, LX/t;->M:I

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v14, p1

    .line 4
    .line 5
    check-cast v14, Lz0/n;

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
    iget v1, v0, LX/t;->L:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v15

    .line 22
    iget-object v2, v0, LX/t;->c:LS/T0;

    .line 23
    .line 24
    iget-object v13, v0, LX/t;->H:LH0/h;

    .line 25
    .line 26
    iget v1, v0, LX/t;->M:I

    .line 27
    .line 28
    iget-object v3, v0, LX/t;->a:LX/d;

    .line 29
    .line 30
    move/from16 v16, v1

    .line 31
    .line 32
    iget-object v1, v0, LX/t;->b:LO0/i;

    .line 33
    .line 34
    move-object v4, v3

    .line 35
    iget-object v3, v0, LX/t;->d:LX/n;

    .line 36
    .line 37
    move-object v5, v4

    .line 38
    iget v4, v0, LX/t;->e:I

    .line 39
    .line 40
    move-object v6, v5

    .line 41
    iget v5, v0, LX/t;->f:F

    .line 42
    .line 43
    move-object v7, v6

    .line 44
    iget-object v6, v0, LX/t;->g:LO0/e$b;

    .line 45
    .line 46
    move-object v8, v7

    .line 47
    iget-object v7, v0, LX/t;->h:LO/v1;

    .line 48
    .line 49
    move-object v9, v8

    .line 50
    iget-boolean v8, v0, LX/t;->j:Z

    .line 51
    .line 52
    move-object v10, v9

    .line 53
    iget-object v9, v0, LX/t;->k:Loi/l;

    .line 54
    .line 55
    move-object v11, v10

    .line 56
    iget-object v10, v0, LX/t;->l:LX/a;

    .line 57
    .line 58
    move-object v12, v11

    .line 59
    iget-object v11, v0, LX/t;->x:LP/o$a;

    .line 60
    .line 61
    iget-object v0, v0, LX/t;->y:LK/X0;

    .line 62
    .line 63
    move-object/from16 v17, v12

    .line 64
    .line 65
    move-object v12, v0

    .line 66
    move-object/from16 v0, v17

    .line 67
    .line 68
    invoke-static/range {v0 .. v16}, LX/A;->a(LX/d;LO0/i;LS/T0;LX/n;IFLO0/e$b;LO/v1;ZLoi/l;LX/a;LP/o$a;LK/X0;LH0/h;Lz0/n;II)V

    .line 69
    .line 70
    .line 71
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object v0
.end method
