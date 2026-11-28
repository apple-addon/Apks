.class public final synthetic Lw0/a3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic L:I

.field public final synthetic M:I

.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Loi/l;

.field public final synthetic c:LO0/i;

.field public final synthetic d:Z

.field public final synthetic e:Lz1/X;

.field public final synthetic f:LH0/h;

.field public final synthetic g:LA/c;

.field public final synthetic h:Lb0/T0;

.field public final synthetic j:Lb0/S0;

.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic x:LV0/f0;

.field public final synthetic y:Lw0/u5;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Loi/l;LO0/i;ZLz1/X;LH0/h;LA/c;Lb0/T0;Lb0/S0;IILV0/f0;Lw0/u5;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/a3;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/a3;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/a3;->c:LO0/i;

    .line 9
    .line 10
    iput-boolean p4, p0, Lw0/a3;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lw0/a3;->e:Lz1/X;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/a3;->f:LH0/h;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/a3;->g:LA/c;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/a3;->h:Lb0/T0;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/a3;->j:Lb0/S0;

    .line 21
    .line 22
    iput p10, p0, Lw0/a3;->k:I

    .line 23
    .line 24
    iput p11, p0, Lw0/a3;->l:I

    .line 25
    .line 26
    iput-object p12, p0, Lw0/a3;->x:LV0/f0;

    .line 27
    .line 28
    iput-object p13, p0, Lw0/a3;->y:Lw0/u5;

    .line 29
    .line 30
    iput p14, p0, Lw0/a3;->H:I

    .line 31
    .line 32
    iput p15, p0, Lw0/a3;->L:I

    .line 33
    .line 34
    move/from16 p1, p16

    .line 35
    .line 36
    iput p1, p0, Lw0/a3;->M:I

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
    iget v1, v0, Lw0/a3;->H:I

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
    iget v1, v0, Lw0/a3;->L:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v15

    .line 28
    iget-object v4, v0, Lw0/a3;->e:Lz1/X;

    .line 29
    .line 30
    iget-object v12, v0, Lw0/a3;->y:Lw0/u5;

    .line 31
    .line 32
    iget v1, v0, Lw0/a3;->M:I

    .line 33
    .line 34
    iget-object v2, v0, Lw0/a3;->a:Ljava/lang/String;

    .line 35
    .line 36
    move/from16 v16, v1

    .line 37
    .line 38
    iget-object v1, v0, Lw0/a3;->b:Loi/l;

    .line 39
    .line 40
    move-object v3, v2

    .line 41
    iget-object v2, v0, Lw0/a3;->c:LO0/i;

    .line 42
    .line 43
    move-object v5, v3

    .line 44
    iget-boolean v3, v0, Lw0/a3;->d:Z

    .line 45
    .line 46
    move-object v6, v5

    .line 47
    iget-object v5, v0, Lw0/a3;->f:LH0/h;

    .line 48
    .line 49
    move-object v7, v6

    .line 50
    iget-object v6, v0, Lw0/a3;->g:LA/c;

    .line 51
    .line 52
    move-object v8, v7

    .line 53
    iget-object v7, v0, Lw0/a3;->h:Lb0/T0;

    .line 54
    .line 55
    move-object v9, v8

    .line 56
    iget-object v8, v0, Lw0/a3;->j:Lb0/S0;

    .line 57
    .line 58
    move-object v10, v9

    .line 59
    iget v9, v0, Lw0/a3;->k:I

    .line 60
    .line 61
    move-object v11, v10

    .line 62
    iget v10, v0, Lw0/a3;->l:I

    .line 63
    .line 64
    iget-object v0, v0, Lw0/a3;->x:LV0/f0;

    .line 65
    .line 66
    move-object/from16 v17, v11

    .line 67
    .line 68
    move-object v11, v0

    .line 69
    move-object/from16 v0, v17

    .line 70
    .line 71
    invoke-static/range {v0 .. v16}, Lw0/j3;->b(Ljava/lang/String;Loi/l;LO0/i;ZLz1/X;LH0/h;LA/c;Lb0/T0;Lb0/S0;IILV0/f0;Lw0/u5;Lz0/n;III)V

    .line 72
    .line 73
    .line 74
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object v0
.end method
