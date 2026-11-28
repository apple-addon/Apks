.class public final synthetic Lw0/Z2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic L:I

.field public final synthetic M:LV0/f0;

.field public final synthetic Q:Lw0/u5;

.field public final synthetic T:I

.field public final synthetic a:LE1/L;

.field public final synthetic b:Loi/l;

.field public final synthetic c:LO0/i;

.field public final synthetic d:Z

.field public final synthetic e:Lz1/X;

.field public final synthetic f:LH0/h;

.field public final synthetic g:LH0/h;

.field public final synthetic h:LH0/h;

.field public final synthetic j:Z

.field public final synthetic k:LE1/Z;

.field public final synthetic l:Lb0/T0;

.field public final synthetic x:Lb0/S0;

.field public final synthetic y:Z


# direct methods
.method public synthetic constructor <init>(LE1/L;Loi/l;LO0/i;ZLz1/X;LH0/h;LH0/h;LH0/h;ZLE1/Z;Lb0/T0;Lb0/S0;ZIILV0/f0;Lw0/u5;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/Z2;->a:LE1/L;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/Z2;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/Z2;->c:LO0/i;

    .line 9
    .line 10
    iput-boolean p4, p0, Lw0/Z2;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lw0/Z2;->e:Lz1/X;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/Z2;->f:LH0/h;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/Z2;->g:LH0/h;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/Z2;->h:LH0/h;

    .line 19
    .line 20
    iput-boolean p9, p0, Lw0/Z2;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, Lw0/Z2;->k:LE1/Z;

    .line 23
    .line 24
    iput-object p11, p0, Lw0/Z2;->l:Lb0/T0;

    .line 25
    .line 26
    iput-object p12, p0, Lw0/Z2;->x:Lb0/S0;

    .line 27
    .line 28
    iput-boolean p13, p0, Lw0/Z2;->y:Z

    .line 29
    .line 30
    iput p14, p0, Lw0/Z2;->H:I

    .line 31
    .line 32
    iput p15, p0, Lw0/Z2;->L:I

    .line 33
    .line 34
    move-object/from16 p1, p16

    .line 35
    .line 36
    iput-object p1, p0, Lw0/Z2;->M:LV0/f0;

    .line 37
    .line 38
    move-object/from16 p1, p17

    .line 39
    .line 40
    iput-object p1, p0, Lw0/Z2;->Q:Lw0/u5;

    .line 41
    .line 42
    move/from16 p1, p18

    .line 43
    .line 44
    iput p1, p0, Lw0/Z2;->T:I

    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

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
    iget v1, v0, Lw0/Z2;->T:I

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
    iget-object v9, v0, Lw0/Z2;->k:LE1/Z;

    .line 23
    .line 24
    iget-object v10, v0, Lw0/Z2;->l:Lb0/T0;

    .line 25
    .line 26
    iget-object v15, v0, Lw0/Z2;->M:LV0/f0;

    .line 27
    .line 28
    iget-object v1, v0, Lw0/Z2;->Q:Lw0/u5;

    .line 29
    .line 30
    iget-object v2, v0, Lw0/Z2;->a:LE1/L;

    .line 31
    .line 32
    move-object/from16 v16, v1

    .line 33
    .line 34
    iget-object v1, v0, Lw0/Z2;->b:Loi/l;

    .line 35
    .line 36
    move-object v3, v2

    .line 37
    iget-object v2, v0, Lw0/Z2;->c:LO0/i;

    .line 38
    .line 39
    move-object v4, v3

    .line 40
    iget-boolean v3, v0, Lw0/Z2;->d:Z

    .line 41
    .line 42
    move-object v5, v4

    .line 43
    iget-object v4, v0, Lw0/Z2;->e:Lz1/X;

    .line 44
    .line 45
    move-object v6, v5

    .line 46
    iget-object v5, v0, Lw0/Z2;->f:LH0/h;

    .line 47
    .line 48
    move-object v7, v6

    .line 49
    iget-object v6, v0, Lw0/Z2;->g:LH0/h;

    .line 50
    .line 51
    move-object v8, v7

    .line 52
    iget-object v7, v0, Lw0/Z2;->h:LH0/h;

    .line 53
    .line 54
    move-object v11, v8

    .line 55
    iget-boolean v8, v0, Lw0/Z2;->j:Z

    .line 56
    .line 57
    move-object v12, v11

    .line 58
    iget-object v11, v0, Lw0/Z2;->x:Lb0/S0;

    .line 59
    .line 60
    move-object v13, v12

    .line 61
    iget-boolean v12, v0, Lw0/Z2;->y:Z

    .line 62
    .line 63
    move-object v14, v13

    .line 64
    iget v13, v0, Lw0/Z2;->H:I

    .line 65
    .line 66
    iget v0, v0, Lw0/Z2;->L:I

    .line 67
    .line 68
    move-object/from16 v19, v14

    .line 69
    .line 70
    move v14, v0

    .line 71
    move-object/from16 v0, v19

    .line 72
    .line 73
    invoke-static/range {v0 .. v18}, Lw0/j3;->a(LE1/L;Loi/l;LO0/i;ZLz1/X;LH0/h;LH0/h;LH0/h;ZLE1/Z;Lb0/T0;Lb0/S0;ZIILV0/f0;Lw0/u5;Lz0/n;I)V

    .line 74
    .line 75
    .line 76
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object v0
.end method
