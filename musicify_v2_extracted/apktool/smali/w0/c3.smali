.class public final synthetic Lw0/c3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:LS/T0;

.field public final synthetic L:I

.field public final synthetic M:I

.field public final synthetic a:Loi/p;

.field public final synthetic b:LH0/h;

.field public final synthetic c:LH0/h;

.field public final synthetic d:LH0/h;

.field public final synthetic e:LH0/h;

.field public final synthetic f:LH0/h;

.field public final synthetic g:LH0/h;

.field public final synthetic h:Z

.field public final synthetic j:Lw0/J5$b;

.field public final synthetic k:Lx0/G0$b;

.field public final synthetic l:Loi/l;

.field public final synthetic x:LH0/h;

.field public final synthetic y:LH0/h;


# direct methods
.method public synthetic constructor <init>(Loi/p;LH0/h;LH0/h;LH0/h;LH0/h;LH0/h;LH0/h;ZLw0/J5$b;Lx0/G0$b;Loi/l;LH0/h;LH0/h;LS/T0;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/c3;->a:Loi/p;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/c3;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/c3;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/c3;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/c3;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/c3;->f:LH0/h;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/c3;->g:LH0/h;

    .line 17
    .line 18
    iput-boolean p8, p0, Lw0/c3;->h:Z

    .line 19
    .line 20
    iput-object p9, p0, Lw0/c3;->j:Lw0/J5$b;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/c3;->k:Lx0/G0$b;

    .line 23
    .line 24
    iput-object p11, p0, Lw0/c3;->l:Loi/l;

    .line 25
    .line 26
    iput-object p12, p0, Lw0/c3;->x:LH0/h;

    .line 27
    .line 28
    iput-object p13, p0, Lw0/c3;->y:LH0/h;

    .line 29
    .line 30
    iput-object p14, p0, Lw0/c3;->H:LS/T0;

    .line 31
    .line 32
    iput p15, p0, Lw0/c3;->L:I

    .line 33
    .line 34
    move/from16 p1, p16

    .line 35
    .line 36
    iput p1, p0, Lw0/c3;->M:I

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
    iget v1, v0, Lw0/c3;->L:I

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
    iget v1, v0, Lw0/c3;->M:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v16

    .line 28
    iget-object v9, v0, Lw0/c3;->k:Lx0/G0$b;

    .line 29
    .line 30
    iget-object v11, v0, Lw0/c3;->x:LH0/h;

    .line 31
    .line 32
    iget-object v12, v0, Lw0/c3;->y:LH0/h;

    .line 33
    .line 34
    iget-object v13, v0, Lw0/c3;->H:LS/T0;

    .line 35
    .line 36
    iget-object v1, v0, Lw0/c3;->a:Loi/p;

    .line 37
    .line 38
    move-object v2, v1

    .line 39
    iget-object v1, v0, Lw0/c3;->b:LH0/h;

    .line 40
    .line 41
    move-object v3, v2

    .line 42
    iget-object v2, v0, Lw0/c3;->c:LH0/h;

    .line 43
    .line 44
    move-object v4, v3

    .line 45
    iget-object v3, v0, Lw0/c3;->d:LH0/h;

    .line 46
    .line 47
    move-object v5, v4

    .line 48
    iget-object v4, v0, Lw0/c3;->e:LH0/h;

    .line 49
    .line 50
    move-object v6, v5

    .line 51
    iget-object v5, v0, Lw0/c3;->f:LH0/h;

    .line 52
    .line 53
    move-object v7, v6

    .line 54
    iget-object v6, v0, Lw0/c3;->g:LH0/h;

    .line 55
    .line 56
    move-object v8, v7

    .line 57
    iget-boolean v7, v0, Lw0/c3;->h:Z

    .line 58
    .line 59
    move-object v10, v8

    .line 60
    iget-object v8, v0, Lw0/c3;->j:Lw0/J5$b;

    .line 61
    .line 62
    iget-object v0, v0, Lw0/c3;->l:Loi/l;

    .line 63
    .line 64
    move-object/from16 v17, v10

    .line 65
    .line 66
    move-object v10, v0

    .line 67
    move-object/from16 v0, v17

    .line 68
    .line 69
    invoke-static/range {v0 .. v16}, Lw0/j3;->c(Loi/p;LH0/h;LH0/h;LH0/h;LH0/h;LH0/h;LH0/h;ZLw0/J5$b;Lx0/G0$b;Loi/l;LH0/h;LH0/h;LS/T0;Lz0/n;II)V

    .line 70
    .line 71
    .line 72
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object v0
.end method
