.class public final synthetic Lw0/w5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:LV0/f0;

.field public final synthetic L:Lw0/u5;

.field public final synthetic M:LS/T0;

.field public final synthetic Q:LH0/h;

.field public final synthetic T:I

.field public final synthetic U:I

.field public final synthetic V:I

.field public final synthetic a:Lw0/B5;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/p;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:LE1/Z;

.field public final synthetic g:LQ/k;

.field public final synthetic h:Z

.field public final synthetic j:LH0/h;

.field public final synthetic k:Loi/p;

.field public final synthetic l:LH0/h;

.field public final synthetic x:Loi/p;

.field public final synthetic y:Loi/p;


# direct methods
.method public synthetic constructor <init>(Lw0/B5;Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LV0/f0;Lw0/u5;LS/T0;LH0/h;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/w5;->a:Lw0/B5;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/w5;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/w5;->c:Loi/p;

    .line 9
    .line 10
    iput-boolean p4, p0, Lw0/w5;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lw0/w5;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lw0/w5;->f:LE1/Z;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/w5;->g:LQ/k;

    .line 17
    .line 18
    iput-boolean p8, p0, Lw0/w5;->h:Z

    .line 19
    .line 20
    iput-object p9, p0, Lw0/w5;->j:LH0/h;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/w5;->k:Loi/p;

    .line 23
    .line 24
    iput-object p11, p0, Lw0/w5;->l:LH0/h;

    .line 25
    .line 26
    iput-object p12, p0, Lw0/w5;->x:Loi/p;

    .line 27
    .line 28
    iput-object p13, p0, Lw0/w5;->y:Loi/p;

    .line 29
    .line 30
    iput-object p14, p0, Lw0/w5;->H:LV0/f0;

    .line 31
    .line 32
    iput-object p15, p0, Lw0/w5;->L:Lw0/u5;

    .line 33
    .line 34
    move-object/from16 p1, p16

    .line 35
    .line 36
    iput-object p1, p0, Lw0/w5;->M:LS/T0;

    .line 37
    .line 38
    move-object/from16 p1, p17

    .line 39
    .line 40
    iput-object p1, p0, Lw0/w5;->Q:LH0/h;

    .line 41
    .line 42
    move/from16 p1, p18

    .line 43
    .line 44
    iput p1, p0, Lw0/w5;->T:I

    .line 45
    .line 46
    move/from16 p1, p19

    .line 47
    .line 48
    iput p1, p0, Lw0/w5;->U:I

    .line 49
    .line 50
    move/from16 p1, p20

    .line 51
    .line 52
    iput p1, p0, Lw0/w5;->V:I

    .line 53
    .line 54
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
    iget v1, v0, Lw0/w5;->T:I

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
    iget v1, v0, Lw0/w5;->U:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v19

    .line 28
    iget-object v1, v0, Lw0/w5;->Q:LH0/h;

    .line 29
    .line 30
    iget v2, v0, Lw0/w5;->V:I

    .line 31
    .line 32
    iget-object v3, v0, Lw0/w5;->a:Lw0/B5;

    .line 33
    .line 34
    move-object/from16 v16, v1

    .line 35
    .line 36
    iget-object v1, v0, Lw0/w5;->b:Ljava/lang/String;

    .line 37
    .line 38
    move/from16 v20, v2

    .line 39
    .line 40
    iget-object v2, v0, Lw0/w5;->c:Loi/p;

    .line 41
    .line 42
    move-object v4, v3

    .line 43
    iget-boolean v3, v0, Lw0/w5;->d:Z

    .line 44
    .line 45
    move-object v5, v4

    .line 46
    iget-boolean v4, v0, Lw0/w5;->e:Z

    .line 47
    .line 48
    move-object v6, v5

    .line 49
    iget-object v5, v0, Lw0/w5;->f:LE1/Z;

    .line 50
    .line 51
    move-object v7, v6

    .line 52
    iget-object v6, v0, Lw0/w5;->g:LQ/k;

    .line 53
    .line 54
    move-object v8, v7

    .line 55
    iget-boolean v7, v0, Lw0/w5;->h:Z

    .line 56
    .line 57
    move-object v9, v8

    .line 58
    iget-object v8, v0, Lw0/w5;->j:LH0/h;

    .line 59
    .line 60
    move-object v10, v9

    .line 61
    iget-object v9, v0, Lw0/w5;->k:Loi/p;

    .line 62
    .line 63
    move-object v11, v10

    .line 64
    iget-object v10, v0, Lw0/w5;->l:LH0/h;

    .line 65
    .line 66
    move-object v12, v11

    .line 67
    iget-object v11, v0, Lw0/w5;->x:Loi/p;

    .line 68
    .line 69
    move-object v13, v12

    .line 70
    iget-object v12, v0, Lw0/w5;->y:Loi/p;

    .line 71
    .line 72
    move-object v14, v13

    .line 73
    iget-object v13, v0, Lw0/w5;->H:LV0/f0;

    .line 74
    .line 75
    move-object v15, v14

    .line 76
    iget-object v14, v0, Lw0/w5;->L:Lw0/u5;

    .line 77
    .line 78
    iget-object v0, v0, Lw0/w5;->M:LS/T0;

    .line 79
    .line 80
    move-object/from16 v21, v15

    .line 81
    .line 82
    move-object v15, v0

    .line 83
    move-object/from16 v0, v21

    .line 84
    .line 85
    invoke-virtual/range {v0 .. v20}, Lw0/B5;->b(Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LV0/f0;Lw0/u5;LS/T0;LH0/h;Lz0/n;III)V

    .line 86
    .line 87
    .line 88
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object v0
.end method
