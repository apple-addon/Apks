.class public final synthetic Lla/N0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:Z

.field public final synthetic L:Lm1/k;

.field public final synthetic M:F

.field public final synthetic a:Lla/v0;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:Lmh/w;

.field public final synthetic g:LSb/R2;

.field public final synthetic h:Loi/a;

.field public final synthetic j:Loi/l;

.field public final synthetic k:F

.field public final synthetic l:LY0/e;

.field public final synthetic x:LY0/e;

.field public final synthetic y:Loi/a;


# direct methods
.method public synthetic constructor <init>(Lla/v0;Ljava/lang/String;FFFLmh/w;LSb/R2;Loi/a;Loi/l;FLY0/e;LY0/e;Loi/a;ZLm1/k;FI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/N0;->a:Lla/v0;

    .line 5
    .line 6
    iput-object p2, p0, Lla/N0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lla/N0;->c:F

    .line 9
    .line 10
    iput p4, p0, Lla/N0;->d:F

    .line 11
    .line 12
    iput p5, p0, Lla/N0;->e:F

    .line 13
    .line 14
    iput-object p6, p0, Lla/N0;->f:Lmh/w;

    .line 15
    .line 16
    iput-object p7, p0, Lla/N0;->g:LSb/R2;

    .line 17
    .line 18
    iput-object p8, p0, Lla/N0;->h:Loi/a;

    .line 19
    .line 20
    iput-object p9, p0, Lla/N0;->j:Loi/l;

    .line 21
    .line 22
    iput p10, p0, Lla/N0;->k:F

    .line 23
    .line 24
    iput-object p11, p0, Lla/N0;->l:LY0/e;

    .line 25
    .line 26
    iput-object p12, p0, Lla/N0;->x:LY0/e;

    .line 27
    .line 28
    iput-object p13, p0, Lla/N0;->y:Loi/a;

    .line 29
    .line 30
    iput-boolean p14, p0, Lla/N0;->H:Z

    .line 31
    .line 32
    iput-object p15, p0, Lla/N0;->L:Lm1/k;

    .line 33
    .line 34
    move/from16 p1, p16

    .line 35
    .line 36
    iput p1, p0, Lla/N0;->M:F

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v16, p1

    .line 4
    .line 5
    check-cast v16, Lz0/n;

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
    const/4 v1, 0x1

    .line 15
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v17

    .line 19
    iget-object v5, v0, Lla/N0;->f:Lmh/w;

    .line 20
    .line 21
    iget-object v6, v0, Lla/N0;->g:LSb/R2;

    .line 22
    .line 23
    iget-object v14, v0, Lla/N0;->L:Lm1/k;

    .line 24
    .line 25
    iget v15, v0, Lla/N0;->M:F

    .line 26
    .line 27
    iget-object v1, v0, Lla/N0;->a:Lla/v0;

    .line 28
    .line 29
    move-object v2, v1

    .line 30
    iget-object v1, v0, Lla/N0;->b:Ljava/lang/String;

    .line 31
    .line 32
    move-object v3, v2

    .line 33
    iget v2, v0, Lla/N0;->c:F

    .line 34
    .line 35
    move-object v4, v3

    .line 36
    iget v3, v0, Lla/N0;->d:F

    .line 37
    .line 38
    move-object v7, v4

    .line 39
    iget v4, v0, Lla/N0;->e:F

    .line 40
    .line 41
    move-object v8, v7

    .line 42
    iget-object v7, v0, Lla/N0;->h:Loi/a;

    .line 43
    .line 44
    move-object v9, v8

    .line 45
    iget-object v8, v0, Lla/N0;->j:Loi/l;

    .line 46
    .line 47
    move-object v10, v9

    .line 48
    iget v9, v0, Lla/N0;->k:F

    .line 49
    .line 50
    move-object v11, v10

    .line 51
    iget-object v10, v0, Lla/N0;->l:LY0/e;

    .line 52
    .line 53
    move-object v12, v11

    .line 54
    iget-object v11, v0, Lla/N0;->x:LY0/e;

    .line 55
    .line 56
    move-object v13, v12

    .line 57
    iget-object v12, v0, Lla/N0;->y:Loi/a;

    .line 58
    .line 59
    iget-boolean v0, v0, Lla/N0;->H:Z

    .line 60
    .line 61
    move-object/from16 v18, v13

    .line 62
    .line 63
    move v13, v0

    .line 64
    move-object/from16 v0, v18

    .line 65
    .line 66
    invoke-static/range {v0 .. v17}, Lla/T0;->i(Lla/v0;Ljava/lang/String;FFFLmh/w;LSb/R2;Loi/a;Loi/l;FLY0/e;LY0/e;Loi/a;ZLm1/k;FLz0/n;I)V

    .line 67
    .line 68
    .line 69
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object v0
.end method
