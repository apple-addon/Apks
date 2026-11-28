.class public final synthetic Lb0/s0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:Z

.field public final synthetic L:LH0/h;

.field public final synthetic M:I

.field public final synthetic Q:I

.field public final synthetic a:LE1/L;

.field public final synthetic b:Loi/l;

.field public final synthetic c:LO0/i;

.field public final synthetic d:Lz1/X;

.field public final synthetic e:LE1/Z;

.field public final synthetic f:Loi/l;

.field public final synthetic g:LQ/k;

.field public final synthetic h:LV0/i0;

.field public final synthetic j:Z

.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic x:LE1/q;

.field public final synthetic y:Lb0/S0;


# direct methods
.method public synthetic constructor <init>(LE1/L;Loi/l;LO0/i;Lz1/X;LE1/Z;Loi/l;LQ/k;LV0/i0;ZIILE1/q;Lb0/S0;ZLH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/s0;->a:LE1/L;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/s0;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/s0;->c:LO0/i;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/s0;->d:Lz1/X;

    .line 11
    .line 12
    iput-object p5, p0, Lb0/s0;->e:LE1/Z;

    .line 13
    .line 14
    iput-object p6, p0, Lb0/s0;->f:Loi/l;

    .line 15
    .line 16
    iput-object p7, p0, Lb0/s0;->g:LQ/k;

    .line 17
    .line 18
    iput-object p8, p0, Lb0/s0;->h:LV0/i0;

    .line 19
    .line 20
    iput-boolean p9, p0, Lb0/s0;->j:Z

    .line 21
    .line 22
    iput p10, p0, Lb0/s0;->k:I

    .line 23
    .line 24
    iput p11, p0, Lb0/s0;->l:I

    .line 25
    .line 26
    iput-object p12, p0, Lb0/s0;->x:LE1/q;

    .line 27
    .line 28
    iput-object p13, p0, Lb0/s0;->y:Lb0/S0;

    .line 29
    .line 30
    iput-boolean p14, p0, Lb0/s0;->H:Z

    .line 31
    .line 32
    iput-object p15, p0, Lb0/s0;->L:LH0/h;

    .line 33
    .line 34
    move/from16 p1, p16

    .line 35
    .line 36
    iput p1, p0, Lb0/s0;->M:I

    .line 37
    .line 38
    move/from16 p1, p17

    .line 39
    .line 40
    iput p1, p0, Lb0/s0;->Q:I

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
    iget v1, v0, Lb0/s0;->M:I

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
    iget v1, v0, Lb0/s0;->Q:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v17

    .line 28
    iget-object v11, v0, Lb0/s0;->x:LE1/q;

    .line 29
    .line 30
    iget-boolean v13, v0, Lb0/s0;->H:Z

    .line 31
    .line 32
    iget-object v14, v0, Lb0/s0;->L:LH0/h;

    .line 33
    .line 34
    iget-object v1, v0, Lb0/s0;->a:LE1/L;

    .line 35
    .line 36
    move-object v2, v1

    .line 37
    iget-object v1, v0, Lb0/s0;->b:Loi/l;

    .line 38
    .line 39
    move-object v3, v2

    .line 40
    iget-object v2, v0, Lb0/s0;->c:LO0/i;

    .line 41
    .line 42
    move-object v4, v3

    .line 43
    iget-object v3, v0, Lb0/s0;->d:Lz1/X;

    .line 44
    .line 45
    move-object v5, v4

    .line 46
    iget-object v4, v0, Lb0/s0;->e:LE1/Z;

    .line 47
    .line 48
    move-object v6, v5

    .line 49
    iget-object v5, v0, Lb0/s0;->f:Loi/l;

    .line 50
    .line 51
    move-object v7, v6

    .line 52
    iget-object v6, v0, Lb0/s0;->g:LQ/k;

    .line 53
    .line 54
    move-object v8, v7

    .line 55
    iget-object v7, v0, Lb0/s0;->h:LV0/i0;

    .line 56
    .line 57
    move-object v9, v8

    .line 58
    iget-boolean v8, v0, Lb0/s0;->j:Z

    .line 59
    .line 60
    move-object v10, v9

    .line 61
    iget v9, v0, Lb0/s0;->k:I

    .line 62
    .line 63
    move-object v12, v10

    .line 64
    iget v10, v0, Lb0/s0;->l:I

    .line 65
    .line 66
    iget-object v0, v0, Lb0/s0;->y:Lb0/S0;

    .line 67
    .line 68
    move-object/from16 v18, v12

    .line 69
    .line 70
    move-object v12, v0

    .line 71
    move-object/from16 v0, v18

    .line 72
    .line 73
    invoke-static/range {v0 .. v17}, Lb0/B0;->a(LE1/L;Loi/l;LO0/i;Lz1/X;LE1/Z;Loi/l;LQ/k;LV0/i0;ZIILE1/q;Lb0/S0;ZLH0/h;Lz0/n;II)V

    .line 74
    .line 75
    .line 76
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object v0
.end method
