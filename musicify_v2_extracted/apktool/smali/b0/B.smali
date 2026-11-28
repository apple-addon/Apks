.class public final synthetic Lb0/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:LV0/i0;

.field public final synthetic L:LH0/h;

.field public final synthetic a:LE1/L;

.field public final synthetic b:Loi/l;

.field public final synthetic c:LO0/i;

.field public final synthetic d:Z

.field public final synthetic e:Lz1/X;

.field public final synthetic f:Lb0/T0;

.field public final synthetic g:Lb0/S0;

.field public final synthetic h:Z

.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:LE1/Z;

.field public final synthetic x:Loi/l;

.field public final synthetic y:LQ/k;


# direct methods
.method public synthetic constructor <init>(LE1/L;Loi/l;LO0/i;ZLz1/X;Lb0/T0;Lb0/S0;ZIILE1/Z;Loi/l;LQ/k;LV0/i0;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/B;->a:LE1/L;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/B;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/B;->c:LO0/i;

    .line 9
    .line 10
    iput-boolean p4, p0, Lb0/B;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lb0/B;->e:Lz1/X;

    .line 13
    .line 14
    iput-object p6, p0, Lb0/B;->f:Lb0/T0;

    .line 15
    .line 16
    iput-object p7, p0, Lb0/B;->g:Lb0/S0;

    .line 17
    .line 18
    iput-boolean p8, p0, Lb0/B;->h:Z

    .line 19
    .line 20
    iput p9, p0, Lb0/B;->j:I

    .line 21
    .line 22
    iput p10, p0, Lb0/B;->k:I

    .line 23
    .line 24
    iput-object p11, p0, Lb0/B;->l:LE1/Z;

    .line 25
    .line 26
    iput-object p12, p0, Lb0/B;->x:Loi/l;

    .line 27
    .line 28
    iput-object p13, p0, Lb0/B;->y:LQ/k;

    .line 29
    .line 30
    iput-object p14, p0, Lb0/B;->H:LV0/i0;

    .line 31
    .line 32
    iput-object p15, p0, Lb0/B;->L:LH0/h;

    .line 33
    .line 34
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
    const/4 v1, 0x1

    .line 15
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v16

    .line 19
    iget-object v5, v0, Lb0/B;->f:Lb0/T0;

    .line 20
    .line 21
    iget-object v10, v0, Lb0/B;->l:LE1/Z;

    .line 22
    .line 23
    iget-object v13, v0, Lb0/B;->H:LV0/i0;

    .line 24
    .line 25
    iget-object v14, v0, Lb0/B;->L:LH0/h;

    .line 26
    .line 27
    iget-object v1, v0, Lb0/B;->a:LE1/L;

    .line 28
    .line 29
    move-object v2, v1

    .line 30
    iget-object v1, v0, Lb0/B;->b:Loi/l;

    .line 31
    .line 32
    move-object v3, v2

    .line 33
    iget-object v2, v0, Lb0/B;->c:LO0/i;

    .line 34
    .line 35
    move-object v4, v3

    .line 36
    iget-boolean v3, v0, Lb0/B;->d:Z

    .line 37
    .line 38
    move-object v6, v4

    .line 39
    iget-object v4, v0, Lb0/B;->e:Lz1/X;

    .line 40
    .line 41
    move-object v7, v6

    .line 42
    iget-object v6, v0, Lb0/B;->g:Lb0/S0;

    .line 43
    .line 44
    move-object v8, v7

    .line 45
    iget-boolean v7, v0, Lb0/B;->h:Z

    .line 46
    .line 47
    move-object v9, v8

    .line 48
    iget v8, v0, Lb0/B;->j:I

    .line 49
    .line 50
    move-object v11, v9

    .line 51
    iget v9, v0, Lb0/B;->k:I

    .line 52
    .line 53
    move-object v12, v11

    .line 54
    iget-object v11, v0, Lb0/B;->x:Loi/l;

    .line 55
    .line 56
    iget-object v0, v0, Lb0/B;->y:LQ/k;

    .line 57
    .line 58
    move-object/from16 v17, v12

    .line 59
    .line 60
    move-object v12, v0

    .line 61
    move-object/from16 v0, v17

    .line 62
    .line 63
    invoke-static/range {v0 .. v16}, Lb0/J;->a(LE1/L;Loi/l;LO0/i;ZLz1/X;Lb0/T0;Lb0/S0;ZIILE1/Z;Loi/l;LQ/k;LV0/i0;LH0/h;Lz0/n;I)V

    .line 64
    .line 65
    .line 66
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object v0
.end method
