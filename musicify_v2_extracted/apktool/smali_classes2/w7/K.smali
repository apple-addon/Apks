.class public final synthetic Lw7/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:Z

.field public final synthetic L:Loi/l;

.field public final synthetic M:I

.field public final synthetic a:LU/d;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Lq7/j;

.field public final synthetic d:Lq7/k;

.field public final synthetic e:LCk/r0;

.field public final synthetic f:I

.field public final synthetic g:I

.field public final synthetic h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic j:Loi/a;

.field public final synthetic k:Loi/a;

.field public final synthetic l:Ld1/a;

.field public final synthetic x:Loi/a;

.field public final synthetic y:Z


# direct methods
.method public synthetic constructor <init>(LU/d;LO0/i;Lq7/j;Lq7/k;LCk/r0;IILcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;Ld1/a;Loi/a;ZZLoi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/K;->a:LU/d;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/K;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lw7/K;->c:Lq7/j;

    .line 9
    .line 10
    iput-object p4, p0, Lw7/K;->d:Lq7/k;

    .line 11
    .line 12
    iput-object p5, p0, Lw7/K;->e:LCk/r0;

    .line 13
    .line 14
    iput p6, p0, Lw7/K;->f:I

    .line 15
    .line 16
    iput p7, p0, Lw7/K;->g:I

    .line 17
    .line 18
    iput-object p8, p0, Lw7/K;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    iput-object p9, p0, Lw7/K;->j:Loi/a;

    .line 21
    .line 22
    iput-object p10, p0, Lw7/K;->k:Loi/a;

    .line 23
    .line 24
    iput-object p11, p0, Lw7/K;->l:Ld1/a;

    .line 25
    .line 26
    iput-object p12, p0, Lw7/K;->x:Loi/a;

    .line 27
    .line 28
    iput-boolean p13, p0, Lw7/K;->y:Z

    .line 29
    .line 30
    iput-boolean p14, p0, Lw7/K;->H:Z

    .line 31
    .line 32
    iput-object p15, p0, Lw7/K;->L:Loi/l;

    .line 33
    .line 34
    move/from16 p1, p16

    .line 35
    .line 36
    iput p1, p0, Lw7/K;->M:I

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
    iget v1, v0, Lw7/K;->M:I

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
    iget-object v3, v0, Lw7/K;->d:Lq7/k;

    .line 23
    .line 24
    iget-object v7, v0, Lw7/K;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    .line 26
    iget-boolean v13, v0, Lw7/K;->H:Z

    .line 27
    .line 28
    iget-object v14, v0, Lw7/K;->L:Loi/l;

    .line 29
    .line 30
    iget-object v1, v0, Lw7/K;->a:LU/d;

    .line 31
    .line 32
    move-object v2, v1

    .line 33
    iget-object v1, v0, Lw7/K;->b:LO0/i;

    .line 34
    .line 35
    move-object v4, v2

    .line 36
    iget-object v2, v0, Lw7/K;->c:Lq7/j;

    .line 37
    .line 38
    move-object v5, v4

    .line 39
    iget-object v4, v0, Lw7/K;->e:LCk/r0;

    .line 40
    .line 41
    move-object v6, v5

    .line 42
    iget v5, v0, Lw7/K;->f:I

    .line 43
    .line 44
    move-object v8, v6

    .line 45
    iget v6, v0, Lw7/K;->g:I

    .line 46
    .line 47
    move-object v9, v8

    .line 48
    iget-object v8, v0, Lw7/K;->j:Loi/a;

    .line 49
    .line 50
    move-object v10, v9

    .line 51
    iget-object v9, v0, Lw7/K;->k:Loi/a;

    .line 52
    .line 53
    move-object v11, v10

    .line 54
    iget-object v10, v0, Lw7/K;->l:Ld1/a;

    .line 55
    .line 56
    move-object v12, v11

    .line 57
    iget-object v11, v0, Lw7/K;->x:Loi/a;

    .line 58
    .line 59
    iget-boolean v0, v0, Lw7/K;->y:Z

    .line 60
    .line 61
    move-object/from16 v17, v12

    .line 62
    .line 63
    move v12, v0

    .line 64
    move-object/from16 v0, v17

    .line 65
    .line 66
    invoke-static/range {v0 .. v16}, Lw7/W;->c(LU/d;LO0/i;Lq7/j;Lq7/k;LCk/r0;IILcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;Ld1/a;Loi/a;ZZLoi/l;Lz0/n;I)V

    .line 67
    .line 68
    .line 69
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object v0
.end method
