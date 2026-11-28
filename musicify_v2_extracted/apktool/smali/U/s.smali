.class public final synthetic LU/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic L:I

.field public final synthetic a:LO0/i;

.field public final synthetic b:LU/L;

.field public final synthetic c:LS/T0;

.field public final synthetic d:Z

.field public final synthetic e:LO/C;

.field public final synthetic f:Z

.field public final synthetic g:LK/X0;

.field public final synthetic h:LO0/e$a;

.field public final synthetic j:LS/e$m;

.field public final synthetic k:LO0/e$b;

.field public final synthetic l:LS/e$e;

.field public final synthetic x:Loi/l;

.field public final synthetic y:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LU/L;LS/T0;ZLO/C;ZLK/X0;LO0/e$a;LS/e$m;LO0/e$b;LS/e$e;Loi/l;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU/s;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LU/s;->b:LU/L;

    .line 7
    .line 8
    iput-object p3, p0, LU/s;->c:LS/T0;

    .line 9
    .line 10
    iput-boolean p4, p0, LU/s;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, LU/s;->e:LO/C;

    .line 13
    .line 14
    iput-boolean p6, p0, LU/s;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, LU/s;->g:LK/X0;

    .line 17
    .line 18
    iput-object p8, p0, LU/s;->h:LO0/e$a;

    .line 19
    .line 20
    iput-object p9, p0, LU/s;->j:LS/e$m;

    .line 21
    .line 22
    iput-object p10, p0, LU/s;->k:LO0/e$b;

    .line 23
    .line 24
    iput-object p11, p0, LU/s;->l:LS/e$e;

    .line 25
    .line 26
    iput-object p12, p0, LU/s;->x:Loi/l;

    .line 27
    .line 28
    iput p13, p0, LU/s;->y:I

    .line 29
    .line 30
    iput p14, p0, LU/s;->H:I

    .line 31
    .line 32
    iput p15, p0, LU/s;->L:I

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v12, p1

    .line 4
    .line 5
    check-cast v12, Lz0/n;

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
    iget v1, v0, LU/s;->y:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v13

    .line 22
    iget v1, v0, LU/s;->H:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v14

    .line 28
    iget-object v11, v0, LU/s;->x:Loi/l;

    .line 29
    .line 30
    iget v15, v0, LU/s;->L:I

    .line 31
    .line 32
    iget-object v1, v0, LU/s;->a:LO0/i;

    .line 33
    .line 34
    move-object v2, v1

    .line 35
    iget-object v1, v0, LU/s;->b:LU/L;

    .line 36
    .line 37
    move-object v3, v2

    .line 38
    iget-object v2, v0, LU/s;->c:LS/T0;

    .line 39
    .line 40
    move-object v4, v3

    .line 41
    iget-boolean v3, v0, LU/s;->d:Z

    .line 42
    .line 43
    move-object v5, v4

    .line 44
    iget-object v4, v0, LU/s;->e:LO/C;

    .line 45
    .line 46
    move-object v6, v5

    .line 47
    iget-boolean v5, v0, LU/s;->f:Z

    .line 48
    .line 49
    move-object v7, v6

    .line 50
    iget-object v6, v0, LU/s;->g:LK/X0;

    .line 51
    .line 52
    move-object v8, v7

    .line 53
    iget-object v7, v0, LU/s;->h:LO0/e$a;

    .line 54
    .line 55
    move-object v9, v8

    .line 56
    iget-object v8, v0, LU/s;->j:LS/e$m;

    .line 57
    .line 58
    move-object v10, v9

    .line 59
    iget-object v9, v0, LU/s;->k:LO0/e$b;

    .line 60
    .line 61
    iget-object v0, v0, LU/s;->l:LS/e$e;

    .line 62
    .line 63
    move-object/from16 v16, v10

    .line 64
    .line 65
    move-object v10, v0

    .line 66
    move-object/from16 v0, v16

    .line 67
    .line 68
    invoke-static/range {v0 .. v15}, LU/v;->a(LO0/i;LU/L;LS/T0;ZLO/C;ZLK/X0;LO0/e$a;LS/e$m;LO0/e$b;LS/e$e;Loi/l;Lz0/n;III)V

    .line 69
    .line 70
    .line 71
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object v0
.end method
