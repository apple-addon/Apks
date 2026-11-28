.class public final synthetic Lb0/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic L:I

.field public final synthetic M:I

.field public final synthetic a:Lk0/e;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Z

.field public final synthetic d:Lb0/b1;

.field public final synthetic e:Lz1/X;

.field public final synthetic f:Lb0/T0;

.field public final synthetic g:Lk0/d;

.field public final synthetic h:LQ/k;

.field public final synthetic j:LV0/i0;

.field public final synthetic k:Ll0/o;

.field public final synthetic l:Lw0/A5;

.field public final synthetic x:LK/p1;

.field public final synthetic y:Z


# direct methods
.method public synthetic constructor <init>(Lk0/e;LO0/i;ZLb0/b1;Lz1/X;Lb0/T0;Lk0/d;LQ/k;LV0/i0;Ll0/o;Lw0/A5;LK/p1;ZIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/x;->a:Lk0/e;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/x;->b:LO0/i;

    .line 7
    .line 8
    iput-boolean p3, p0, Lb0/x;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lb0/x;->d:Lb0/b1;

    .line 11
    .line 12
    iput-object p5, p0, Lb0/x;->e:Lz1/X;

    .line 13
    .line 14
    iput-object p6, p0, Lb0/x;->f:Lb0/T0;

    .line 15
    .line 16
    iput-object p7, p0, Lb0/x;->g:Lk0/d;

    .line 17
    .line 18
    iput-object p8, p0, Lb0/x;->h:LQ/k;

    .line 19
    .line 20
    iput-object p9, p0, Lb0/x;->j:LV0/i0;

    .line 21
    .line 22
    iput-object p10, p0, Lb0/x;->k:Ll0/o;

    .line 23
    .line 24
    iput-object p11, p0, Lb0/x;->l:Lw0/A5;

    .line 25
    .line 26
    iput-object p12, p0, Lb0/x;->x:LK/p1;

    .line 27
    .line 28
    iput-boolean p13, p0, Lb0/x;->y:Z

    .line 29
    .line 30
    iput p14, p0, Lb0/x;->H:I

    .line 31
    .line 32
    iput p15, p0, Lb0/x;->L:I

    .line 33
    .line 34
    move/from16 p1, p16

    .line 35
    .line 36
    iput p1, p0, Lb0/x;->M:I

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
    move-object/from16 v13, p1

    .line 4
    .line 5
    check-cast v13, Lz0/n;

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
    iget v1, v0, Lb0/x;->H:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v14

    .line 22
    iget v1, v0, Lb0/x;->L:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v15

    .line 28
    iget-boolean v12, v0, Lb0/x;->y:Z

    .line 29
    .line 30
    iget v1, v0, Lb0/x;->M:I

    .line 31
    .line 32
    iget-object v2, v0, Lb0/x;->a:Lk0/e;

    .line 33
    .line 34
    move/from16 v16, v1

    .line 35
    .line 36
    iget-object v1, v0, Lb0/x;->b:LO0/i;

    .line 37
    .line 38
    move-object v3, v2

    .line 39
    iget-boolean v2, v0, Lb0/x;->c:Z

    .line 40
    .line 41
    move-object v4, v3

    .line 42
    iget-object v3, v0, Lb0/x;->d:Lb0/b1;

    .line 43
    .line 44
    move-object v5, v4

    .line 45
    iget-object v4, v0, Lb0/x;->e:Lz1/X;

    .line 46
    .line 47
    move-object v6, v5

    .line 48
    iget-object v5, v0, Lb0/x;->f:Lb0/T0;

    .line 49
    .line 50
    move-object v7, v6

    .line 51
    iget-object v6, v0, Lb0/x;->g:Lk0/d;

    .line 52
    .line 53
    move-object v8, v7

    .line 54
    iget-object v7, v0, Lb0/x;->h:LQ/k;

    .line 55
    .line 56
    move-object v9, v8

    .line 57
    iget-object v8, v0, Lb0/x;->j:LV0/i0;

    .line 58
    .line 59
    move-object v10, v9

    .line 60
    iget-object v9, v0, Lb0/x;->k:Ll0/o;

    .line 61
    .line 62
    move-object v11, v10

    .line 63
    iget-object v10, v0, Lb0/x;->l:Lw0/A5;

    .line 64
    .line 65
    iget-object v0, v0, Lb0/x;->x:LK/p1;

    .line 66
    .line 67
    move-object/from16 v17, v11

    .line 68
    .line 69
    move-object v11, v0

    .line 70
    move-object/from16 v0, v17

    .line 71
    .line 72
    invoke-static/range {v0 .. v16}, Lb0/J;->c(Lk0/e;LO0/i;ZLb0/b1;Lz1/X;Lb0/T0;Lk0/d;LQ/k;LV0/i0;Ll0/o;Lw0/A5;LK/p1;ZLz0/n;III)V

    .line 73
    .line 74
    .line 75
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object v0
.end method
