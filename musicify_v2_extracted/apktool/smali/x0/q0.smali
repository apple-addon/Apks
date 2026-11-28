.class public final synthetic Lx0/q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:LQ/k;

.field public final synthetic L:LS/T0;

.field public final synthetic M:Lw0/u5;

.field public final synthetic Q:LH0/h;

.field public final synthetic T:I

.field public final synthetic U:I

.field public final synthetic a:Lx0/H0;

.field public final synthetic b:Ljava/lang/CharSequence;

.field public final synthetic c:Loi/p;

.field public final synthetic d:Lw0/J5$b;

.field public final synthetic e:LH0/h;

.field public final synthetic f:Loi/p;

.field public final synthetic g:LH0/h;

.field public final synthetic h:Loi/p;

.field public final synthetic j:Loi/p;

.field public final synthetic k:LH0/h;

.field public final synthetic l:Z

.field public final synthetic x:Z

.field public final synthetic y:Z


# direct methods
.method public synthetic constructor <init>(Lx0/H0;Ljava/lang/CharSequence;Loi/p;Lw0/J5$b;LH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LH0/h;ZZZLQ/k;LS/T0;Lw0/u5;LH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/q0;->a:Lx0/H0;

    .line 5
    .line 6
    iput-object p2, p0, Lx0/q0;->b:Ljava/lang/CharSequence;

    .line 7
    .line 8
    iput-object p3, p0, Lx0/q0;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, Lx0/q0;->d:Lw0/J5$b;

    .line 11
    .line 12
    iput-object p5, p0, Lx0/q0;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lx0/q0;->f:Loi/p;

    .line 15
    .line 16
    iput-object p7, p0, Lx0/q0;->g:LH0/h;

    .line 17
    .line 18
    iput-object p8, p0, Lx0/q0;->h:Loi/p;

    .line 19
    .line 20
    iput-object p9, p0, Lx0/q0;->j:Loi/p;

    .line 21
    .line 22
    iput-object p10, p0, Lx0/q0;->k:LH0/h;

    .line 23
    .line 24
    iput-boolean p11, p0, Lx0/q0;->l:Z

    .line 25
    .line 26
    iput-boolean p12, p0, Lx0/q0;->x:Z

    .line 27
    .line 28
    iput-boolean p13, p0, Lx0/q0;->y:Z

    .line 29
    .line 30
    iput-object p14, p0, Lx0/q0;->H:LQ/k;

    .line 31
    .line 32
    iput-object p15, p0, Lx0/q0;->L:LS/T0;

    .line 33
    .line 34
    move-object/from16 p1, p16

    .line 35
    .line 36
    iput-object p1, p0, Lx0/q0;->M:Lw0/u5;

    .line 37
    .line 38
    move-object/from16 p1, p17

    .line 39
    .line 40
    iput-object p1, p0, Lx0/q0;->Q:LH0/h;

    .line 41
    .line 42
    move/from16 p1, p18

    .line 43
    .line 44
    iput p1, p0, Lx0/q0;->T:I

    .line 45
    .line 46
    move/from16 p1, p19

    .line 47
    .line 48
    iput p1, p0, Lx0/q0;->U:I

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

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
    iget v1, v0, Lx0/q0;->T:I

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
    iget v1, v0, Lx0/q0;->U:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v19

    .line 28
    iget-object v15, v0, Lx0/q0;->M:Lw0/u5;

    .line 29
    .line 30
    iget-object v1, v0, Lx0/q0;->Q:LH0/h;

    .line 31
    .line 32
    iget-object v2, v0, Lx0/q0;->a:Lx0/H0;

    .line 33
    .line 34
    move-object/from16 v16, v1

    .line 35
    .line 36
    iget-object v1, v0, Lx0/q0;->b:Ljava/lang/CharSequence;

    .line 37
    .line 38
    move-object v3, v2

    .line 39
    iget-object v2, v0, Lx0/q0;->c:Loi/p;

    .line 40
    .line 41
    move-object v4, v3

    .line 42
    iget-object v3, v0, Lx0/q0;->d:Lw0/J5$b;

    .line 43
    .line 44
    move-object v5, v4

    .line 45
    iget-object v4, v0, Lx0/q0;->e:LH0/h;

    .line 46
    .line 47
    move-object v6, v5

    .line 48
    iget-object v5, v0, Lx0/q0;->f:Loi/p;

    .line 49
    .line 50
    move-object v7, v6

    .line 51
    iget-object v6, v0, Lx0/q0;->g:LH0/h;

    .line 52
    .line 53
    move-object v8, v7

    .line 54
    iget-object v7, v0, Lx0/q0;->h:Loi/p;

    .line 55
    .line 56
    move-object v9, v8

    .line 57
    iget-object v8, v0, Lx0/q0;->j:Loi/p;

    .line 58
    .line 59
    move-object v10, v9

    .line 60
    iget-object v9, v0, Lx0/q0;->k:LH0/h;

    .line 61
    .line 62
    move-object v11, v10

    .line 63
    iget-boolean v10, v0, Lx0/q0;->l:Z

    .line 64
    .line 65
    move-object v12, v11

    .line 66
    iget-boolean v11, v0, Lx0/q0;->x:Z

    .line 67
    .line 68
    move-object v13, v12

    .line 69
    iget-boolean v12, v0, Lx0/q0;->y:Z

    .line 70
    .line 71
    move-object v14, v13

    .line 72
    iget-object v13, v0, Lx0/q0;->H:LQ/k;

    .line 73
    .line 74
    iget-object v0, v0, Lx0/q0;->L:LS/T0;

    .line 75
    .line 76
    move-object/from16 v20, v14

    .line 77
    .line 78
    move-object v14, v0

    .line 79
    move-object/from16 v0, v20

    .line 80
    .line 81
    invoke-static/range {v0 .. v19}, Lx0/G0;->a(Lx0/H0;Ljava/lang/CharSequence;Loi/p;Lw0/J5$b;LH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LH0/h;ZZZLQ/k;LS/T0;Lw0/u5;LH0/h;Lz0/n;II)V

    .line 82
    .line 83
    .line 84
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object v0
.end method
