.class public final synthetic LSb/E0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic L:I

.field public final synthetic M:I

.field public final synthetic a:LO0/i;

.field public final synthetic b:F

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lm1/k;

.field public final synthetic g:Landroid/graphics/drawable/ColorDrawable;

.field public final synthetic h:LV0/B;

.field public final synthetic j:I

.field public final synthetic k:Ljava/util/List;

.field public final synthetic l:LZ0/c;

.field public final synthetic x:LU0/f;

.field public final synthetic y:Loi/l;


# direct methods
.method public synthetic constructor <init>(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/E0;->a:LO0/i;

    .line 5
    .line 6
    iput p2, p0, LSb/E0;->b:F

    .line 7
    .line 8
    iput-object p3, p0, LSb/E0;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LSb/E0;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, LSb/E0;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LSb/E0;->f:Lm1/k;

    .line 15
    .line 16
    iput-object p7, p0, LSb/E0;->g:Landroid/graphics/drawable/ColorDrawable;

    .line 17
    .line 18
    iput-object p8, p0, LSb/E0;->h:LV0/B;

    .line 19
    .line 20
    iput p9, p0, LSb/E0;->j:I

    .line 21
    .line 22
    iput-object p10, p0, LSb/E0;->k:Ljava/util/List;

    .line 23
    .line 24
    iput-object p11, p0, LSb/E0;->l:LZ0/c;

    .line 25
    .line 26
    iput-object p12, p0, LSb/E0;->x:LU0/f;

    .line 27
    .line 28
    iput-object p13, p0, LSb/E0;->y:Loi/l;

    .line 29
    .line 30
    iput p14, p0, LSb/E0;->H:I

    .line 31
    .line 32
    iput p15, p0, LSb/E0;->L:I

    .line 33
    .line 34
    move/from16 p1, p16

    .line 35
    .line 36
    iput p1, p0, LSb/E0;->M:I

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
    iget v1, v0, LSb/E0;->H:I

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
    iget v1, v0, LSb/E0;->L:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v15

    .line 28
    iget-object v12, v0, LSb/E0;->y:Loi/l;

    .line 29
    .line 30
    iget v1, v0, LSb/E0;->M:I

    .line 31
    .line 32
    iget-object v2, v0, LSb/E0;->a:LO0/i;

    .line 33
    .line 34
    move/from16 v16, v1

    .line 35
    .line 36
    iget v1, v0, LSb/E0;->b:F

    .line 37
    .line 38
    move-object v3, v2

    .line 39
    iget-object v2, v0, LSb/E0;->c:Ljava/lang/String;

    .line 40
    .line 41
    move-object v4, v3

    .line 42
    iget-object v3, v0, LSb/E0;->d:Ljava/lang/String;

    .line 43
    .line 44
    move-object v5, v4

    .line 45
    iget-object v4, v0, LSb/E0;->e:Ljava/lang/String;

    .line 46
    .line 47
    move-object v6, v5

    .line 48
    iget-object v5, v0, LSb/E0;->f:Lm1/k;

    .line 49
    .line 50
    move-object v7, v6

    .line 51
    iget-object v6, v0, LSb/E0;->g:Landroid/graphics/drawable/ColorDrawable;

    .line 52
    .line 53
    move-object v8, v7

    .line 54
    iget-object v7, v0, LSb/E0;->h:LV0/B;

    .line 55
    .line 56
    move-object v9, v8

    .line 57
    iget v8, v0, LSb/E0;->j:I

    .line 58
    .line 59
    move-object v10, v9

    .line 60
    iget-object v9, v0, LSb/E0;->k:Ljava/util/List;

    .line 61
    .line 62
    move-object v11, v10

    .line 63
    iget-object v10, v0, LSb/E0;->l:LZ0/c;

    .line 64
    .line 65
    iget-object v0, v0, LSb/E0;->x:LU0/f;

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
    invoke-static/range {v0 .. v16}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 73
    .line 74
    .line 75
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object v0
.end method
