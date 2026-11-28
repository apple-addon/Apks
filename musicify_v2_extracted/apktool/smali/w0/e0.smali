.class public final synthetic Lw0/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic L:I

.field public final synthetic a:Z

.field public final synthetic b:LO0/i;

.field public final synthetic c:Loi/a;

.field public final synthetic d:Z

.field public final synthetic e:LH0/h;

.field public final synthetic f:Lz1/X;

.field public final synthetic g:LH0/h;

.field public final synthetic h:LV0/f0;

.field public final synthetic j:Lw0/V3;

.field public final synthetic k:Lw0/Y3;

.field public final synthetic l:LK/M;

.field public final synthetic x:F

.field public final synthetic y:LS/T0;


# direct methods
.method public synthetic constructor <init>(ZLO0/i;Loi/a;ZLH0/h;Lz1/X;LH0/h;LV0/f0;Lw0/V3;Lw0/Y3;LK/M;FLS/T0;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw0/e0;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lw0/e0;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/e0;->c:Loi/a;

    .line 9
    .line 10
    iput-boolean p4, p0, Lw0/e0;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lw0/e0;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/e0;->f:Lz1/X;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/e0;->g:LH0/h;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/e0;->h:LV0/f0;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/e0;->j:Lw0/V3;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/e0;->k:Lw0/Y3;

    .line 23
    .line 24
    iput-object p11, p0, Lw0/e0;->l:LK/M;

    .line 25
    .line 26
    iput p12, p0, Lw0/e0;->x:F

    .line 27
    .line 28
    iput-object p13, p0, Lw0/e0;->y:LS/T0;

    .line 29
    .line 30
    iput p14, p0, Lw0/e0;->H:I

    .line 31
    .line 32
    iput p15, p0, Lw0/e0;->L:I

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
    iget v1, v0, Lw0/e0;->H:I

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
    iget v1, v0, Lw0/e0;->L:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v15

    .line 28
    iget-object v4, v0, Lw0/e0;->e:LH0/h;

    .line 29
    .line 30
    iget-object v8, v0, Lw0/e0;->j:Lw0/V3;

    .line 31
    .line 32
    iget v11, v0, Lw0/e0;->x:F

    .line 33
    .line 34
    iget-object v12, v0, Lw0/e0;->y:LS/T0;

    .line 35
    .line 36
    iget-boolean v1, v0, Lw0/e0;->a:Z

    .line 37
    .line 38
    move v2, v1

    .line 39
    iget-object v1, v0, Lw0/e0;->b:LO0/i;

    .line 40
    .line 41
    move v3, v2

    .line 42
    iget-object v2, v0, Lw0/e0;->c:Loi/a;

    .line 43
    .line 44
    move v5, v3

    .line 45
    iget-boolean v3, v0, Lw0/e0;->d:Z

    .line 46
    .line 47
    move v6, v5

    .line 48
    iget-object v5, v0, Lw0/e0;->f:Lz1/X;

    .line 49
    .line 50
    move v7, v6

    .line 51
    iget-object v6, v0, Lw0/e0;->g:LH0/h;

    .line 52
    .line 53
    move v9, v7

    .line 54
    iget-object v7, v0, Lw0/e0;->h:LV0/f0;

    .line 55
    .line 56
    move v10, v9

    .line 57
    iget-object v9, v0, Lw0/e0;->k:Lw0/Y3;

    .line 58
    .line 59
    iget-object v0, v0, Lw0/e0;->l:LK/M;

    .line 60
    .line 61
    move/from16 v16, v10

    .line 62
    .line 63
    move-object v10, v0

    .line 64
    move/from16 v0, v16

    .line 65
    .line 66
    invoke-static/range {v0 .. v15}, Lw0/l0;->c(ZLO0/i;Loi/a;ZLH0/h;Lz1/X;LH0/h;LV0/f0;Lw0/V3;Lw0/Y3;LK/M;FLS/T0;Lz0/n;II)V

    .line 67
    .line 68
    .line 69
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object v0
.end method
