.class public final synthetic Lw0/W2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:LH0/h;

.field public final synthetic L:I

.field public final synthetic a:Lw0/Y2;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/p;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:LE1/Z;

.field public final synthetic g:LQ/k;

.field public final synthetic h:Z

.field public final synthetic j:LH0/h;

.field public final synthetic k:LH0/h;

.field public final synthetic l:LH0/h;

.field public final synthetic x:Lw0/u5;

.field public final synthetic y:LS/T0;


# direct methods
.method public synthetic constructor <init>(Lw0/Y2;Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;LH0/h;LH0/h;Lw0/u5;LS/T0;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/W2;->a:Lw0/Y2;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/W2;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/W2;->c:Loi/p;

    .line 9
    .line 10
    iput-boolean p4, p0, Lw0/W2;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lw0/W2;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lw0/W2;->f:LE1/Z;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/W2;->g:LQ/k;

    .line 17
    .line 18
    iput-boolean p8, p0, Lw0/W2;->h:Z

    .line 19
    .line 20
    iput-object p9, p0, Lw0/W2;->j:LH0/h;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/W2;->k:LH0/h;

    .line 23
    .line 24
    iput-object p11, p0, Lw0/W2;->l:LH0/h;

    .line 25
    .line 26
    iput-object p12, p0, Lw0/W2;->x:Lw0/u5;

    .line 27
    .line 28
    iput-object p13, p0, Lw0/W2;->y:LS/T0;

    .line 29
    .line 30
    iput-object p14, p0, Lw0/W2;->H:LH0/h;

    .line 31
    .line 32
    iput p15, p0, Lw0/W2;->L:I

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
    move-object/from16 v14, p1

    .line 4
    .line 5
    check-cast v14, Lz0/n;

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
    iget v1, v0, Lw0/W2;->L:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v15

    .line 22
    iget-object v11, v0, Lw0/W2;->x:Lw0/u5;

    .line 23
    .line 24
    iget-object v13, v0, Lw0/W2;->H:LH0/h;

    .line 25
    .line 26
    iget-object v1, v0, Lw0/W2;->a:Lw0/Y2;

    .line 27
    .line 28
    move-object v2, v1

    .line 29
    iget-object v1, v0, Lw0/W2;->b:Ljava/lang/String;

    .line 30
    .line 31
    move-object v3, v2

    .line 32
    iget-object v2, v0, Lw0/W2;->c:Loi/p;

    .line 33
    .line 34
    move-object v4, v3

    .line 35
    iget-boolean v3, v0, Lw0/W2;->d:Z

    .line 36
    .line 37
    move-object v5, v4

    .line 38
    iget-boolean v4, v0, Lw0/W2;->e:Z

    .line 39
    .line 40
    move-object v6, v5

    .line 41
    iget-object v5, v0, Lw0/W2;->f:LE1/Z;

    .line 42
    .line 43
    move-object v7, v6

    .line 44
    iget-object v6, v0, Lw0/W2;->g:LQ/k;

    .line 45
    .line 46
    move-object v8, v7

    .line 47
    iget-boolean v7, v0, Lw0/W2;->h:Z

    .line 48
    .line 49
    move-object v9, v8

    .line 50
    iget-object v8, v0, Lw0/W2;->j:LH0/h;

    .line 51
    .line 52
    move-object v10, v9

    .line 53
    iget-object v9, v0, Lw0/W2;->k:LH0/h;

    .line 54
    .line 55
    move-object v12, v10

    .line 56
    iget-object v10, v0, Lw0/W2;->l:LH0/h;

    .line 57
    .line 58
    iget-object v0, v0, Lw0/W2;->y:LS/T0;

    .line 59
    .line 60
    move-object/from16 v16, v12

    .line 61
    .line 62
    move-object v12, v0

    .line 63
    move-object/from16 v0, v16

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v15}, Lw0/Y2;->b(Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;LH0/h;LH0/h;Lw0/u5;LS/T0;LH0/h;Lz0/n;I)V

    .line 66
    .line 67
    .line 68
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object v0
.end method
