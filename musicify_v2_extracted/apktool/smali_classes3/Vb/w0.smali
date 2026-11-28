.class public final synthetic LVb/w0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic L:LH0/h;

.field public final synthetic M:LVb/I;

.field public final synthetic Q:I

.field public final synthetic T:Lz1/X;

.field public final synthetic U:I

.field public final synthetic V:I

.field public final synthetic W:I

.field public final synthetic X:I

.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/Integer;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Landroid/graphics/Bitmap;

.field public final synthetic j:LV0/y;

.field public final synthetic k:F

.field public final synthetic l:Lj7/a;

.field public final synthetic x:Z

.field public final synthetic y:Z


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;IIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVb/w0;->a:LO0/i;

    iput-object p2, p0, LVb/w0;->b:Ljava/lang/String;

    iput-object p3, p0, LVb/w0;->c:Ljava/lang/Integer;

    iput-object p4, p0, LVb/w0;->d:Ljava/lang/String;

    iput-object p5, p0, LVb/w0;->e:Ljava/lang/String;

    iput-object p6, p0, LVb/w0;->f:Ljava/lang/String;

    iput-object p7, p0, LVb/w0;->g:Ljava/lang/String;

    iput-object p8, p0, LVb/w0;->h:Landroid/graphics/Bitmap;

    iput-object p9, p0, LVb/w0;->j:LV0/y;

    iput p10, p0, LVb/w0;->k:F

    iput-object p11, p0, LVb/w0;->l:Lj7/a;

    iput-boolean p12, p0, LVb/w0;->x:Z

    iput-boolean p13, p0, LVb/w0;->y:Z

    iput p14, p0, LVb/w0;->H:I

    iput-object p15, p0, LVb/w0;->L:LH0/h;

    move-object/from16 p1, p16

    iput-object p1, p0, LVb/w0;->M:LVb/I;

    move/from16 p1, p17

    iput p1, p0, LVb/w0;->Q:I

    move-object/from16 p1, p18

    iput-object p1, p0, LVb/w0;->T:Lz1/X;

    move/from16 p1, p19

    iput p1, p0, LVb/w0;->U:I

    move/from16 p1, p20

    iput p1, p0, LVb/w0;->V:I

    move/from16 p1, p21

    iput p1, p0, LVb/w0;->W:I

    move/from16 p1, p22

    iput p1, p0, LVb/w0;->X:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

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
    iget v1, v0, LVb/w0;->V:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v20

    .line 22
    iget v1, v0, LVb/w0;->W:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v21

    .line 28
    iget v1, v0, LVb/w0;->U:I

    .line 29
    .line 30
    iget v2, v0, LVb/w0;->X:I

    .line 31
    .line 32
    iget-object v3, v0, LVb/w0;->a:LO0/i;

    .line 33
    .line 34
    move/from16 v18, v1

    .line 35
    .line 36
    iget-object v1, v0, LVb/w0;->b:Ljava/lang/String;

    .line 37
    .line 38
    move/from16 v22, v2

    .line 39
    .line 40
    iget-object v2, v0, LVb/w0;->c:Ljava/lang/Integer;

    .line 41
    .line 42
    move-object v4, v3

    .line 43
    iget-object v3, v0, LVb/w0;->d:Ljava/lang/String;

    .line 44
    .line 45
    move-object v5, v4

    .line 46
    iget-object v4, v0, LVb/w0;->e:Ljava/lang/String;

    .line 47
    .line 48
    move-object v6, v5

    .line 49
    iget-object v5, v0, LVb/w0;->f:Ljava/lang/String;

    .line 50
    .line 51
    move-object v7, v6

    .line 52
    iget-object v6, v0, LVb/w0;->g:Ljava/lang/String;

    .line 53
    .line 54
    move-object v8, v7

    .line 55
    iget-object v7, v0, LVb/w0;->h:Landroid/graphics/Bitmap;

    .line 56
    .line 57
    move-object v9, v8

    .line 58
    iget-object v8, v0, LVb/w0;->j:LV0/y;

    .line 59
    .line 60
    move-object v10, v9

    .line 61
    iget v9, v0, LVb/w0;->k:F

    .line 62
    .line 63
    move-object v11, v10

    .line 64
    iget-object v10, v0, LVb/w0;->l:Lj7/a;

    .line 65
    .line 66
    move-object v12, v11

    .line 67
    iget-boolean v11, v0, LVb/w0;->x:Z

    .line 68
    .line 69
    move-object v13, v12

    .line 70
    iget-boolean v12, v0, LVb/w0;->y:Z

    .line 71
    .line 72
    move-object v14, v13

    .line 73
    iget v13, v0, LVb/w0;->H:I

    .line 74
    .line 75
    move-object v15, v14

    .line 76
    iget-object v14, v0, LVb/w0;->L:LH0/h;

    .line 77
    .line 78
    move-object/from16 v16, v15

    .line 79
    .line 80
    iget-object v15, v0, LVb/w0;->M:LVb/I;

    .line 81
    .line 82
    move-object/from16 v17, v1

    .line 83
    .line 84
    iget v1, v0, LVb/w0;->Q:I

    .line 85
    .line 86
    iget-object v0, v0, LVb/w0;->T:Lz1/X;

    .line 87
    .line 88
    move-object/from16 v23, v17

    .line 89
    .line 90
    move-object/from16 v17, v0

    .line 91
    .line 92
    move-object/from16 v0, v16

    .line 93
    .line 94
    move/from16 v16, v1

    .line 95
    .line 96
    move-object/from16 v1, v23

    .line 97
    .line 98
    invoke-static/range {v0 .. v22}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 99
    .line 100
    .line 101
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    return-object v0
.end method
