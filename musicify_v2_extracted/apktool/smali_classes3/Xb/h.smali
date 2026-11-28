.class public final synthetic LXb/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:Loi/p;

.field public final synthetic L:Lw0/u5;

.field public final synthetic M:I

.field public final synthetic Q:I

.field public final synthetic T:I

.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Lz1/X;

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LH0/h;

.field public final synthetic h:Z

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:I

.field public final synthetic x:I

.field public final synthetic y:Loi/a;


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Loi/l;Lz1/X;ILjava/lang/String;LH0/h;ZZZIILoi/a;Loi/p;Lw0/u5;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LXb/h;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LXb/h;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LXb/h;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, LXb/h;->d:Lz1/X;

    .line 11
    .line 12
    iput p5, p0, LXb/h;->e:I

    .line 13
    .line 14
    iput-object p6, p0, LXb/h;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, LXb/h;->g:LH0/h;

    .line 17
    .line 18
    iput-boolean p8, p0, LXb/h;->h:Z

    .line 19
    .line 20
    iput-boolean p9, p0, LXb/h;->j:Z

    .line 21
    .line 22
    iput-boolean p10, p0, LXb/h;->k:Z

    .line 23
    .line 24
    iput p11, p0, LXb/h;->l:I

    .line 25
    .line 26
    iput p12, p0, LXb/h;->x:I

    .line 27
    .line 28
    iput-object p13, p0, LXb/h;->y:Loi/a;

    .line 29
    .line 30
    iput-object p14, p0, LXb/h;->H:Loi/p;

    .line 31
    .line 32
    iput-object p15, p0, LXb/h;->L:Lw0/u5;

    .line 33
    .line 34
    move/from16 p1, p16

    .line 35
    .line 36
    iput p1, p0, LXb/h;->M:I

    .line 37
    .line 38
    move/from16 p1, p17

    .line 39
    .line 40
    iput p1, p0, LXb/h;->Q:I

    .line 41
    .line 42
    move/from16 p1, p18

    .line 43
    .line 44
    iput p1, p0, LXb/h;->T:I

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
    iget v1, v0, LXb/h;->M:I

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
    iget v1, v0, LXb/h;->Q:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v17

    .line 28
    iget-object v14, v0, LXb/h;->L:Lw0/u5;

    .line 29
    .line 30
    iget v1, v0, LXb/h;->T:I

    .line 31
    .line 32
    iget-object v2, v0, LXb/h;->a:LO0/i;

    .line 33
    .line 34
    move/from16 v18, v1

    .line 35
    .line 36
    iget-object v1, v0, LXb/h;->b:Ljava/lang/String;

    .line 37
    .line 38
    move-object v3, v2

    .line 39
    iget-object v2, v0, LXb/h;->c:Loi/l;

    .line 40
    .line 41
    move-object v4, v3

    .line 42
    iget-object v3, v0, LXb/h;->d:Lz1/X;

    .line 43
    .line 44
    move-object v5, v4

    .line 45
    iget v4, v0, LXb/h;->e:I

    .line 46
    .line 47
    move-object v6, v5

    .line 48
    iget-object v5, v0, LXb/h;->f:Ljava/lang/String;

    .line 49
    .line 50
    move-object v7, v6

    .line 51
    iget-object v6, v0, LXb/h;->g:LH0/h;

    .line 52
    .line 53
    move-object v8, v7

    .line 54
    iget-boolean v7, v0, LXb/h;->h:Z

    .line 55
    .line 56
    move-object v9, v8

    .line 57
    iget-boolean v8, v0, LXb/h;->j:Z

    .line 58
    .line 59
    move-object v10, v9

    .line 60
    iget-boolean v9, v0, LXb/h;->k:Z

    .line 61
    .line 62
    move-object v11, v10

    .line 63
    iget v10, v0, LXb/h;->l:I

    .line 64
    .line 65
    move-object v12, v11

    .line 66
    iget v11, v0, LXb/h;->x:I

    .line 67
    .line 68
    move-object v13, v12

    .line 69
    iget-object v12, v0, LXb/h;->y:Loi/a;

    .line 70
    .line 71
    iget-object v0, v0, LXb/h;->H:Loi/p;

    .line 72
    .line 73
    move-object/from16 v19, v13

    .line 74
    .line 75
    move-object v13, v0

    .line 76
    move-object/from16 v0, v19

    .line 77
    .line 78
    invoke-static/range {v0 .. v18}, LXb/m;->a(LO0/i;Ljava/lang/String;Loi/l;Lz1/X;ILjava/lang/String;LH0/h;ZZZIILoi/a;Loi/p;Lw0/u5;Lz0/n;III)V

    .line 79
    .line 80
    .line 81
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object v0
.end method
