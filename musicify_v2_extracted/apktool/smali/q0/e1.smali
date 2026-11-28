.class public final synthetic Lq0/e1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic L:I

.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LO0/i$a;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:I

.field public final synthetic h:Z

.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:Loi/l;

.field public final synthetic x:Lz1/X;

.field public final synthetic y:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LO0/i$a;JJJJIZIILoi/l;Lz1/X;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/e1;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/e1;->b:LO0/i$a;

    .line 7
    .line 8
    iput-wide p3, p0, Lq0/e1;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, Lq0/e1;->d:J

    .line 11
    .line 12
    iput-wide p7, p0, Lq0/e1;->e:J

    .line 13
    .line 14
    iput-wide p9, p0, Lq0/e1;->f:J

    .line 15
    .line 16
    iput p11, p0, Lq0/e1;->g:I

    .line 17
    .line 18
    iput-boolean p12, p0, Lq0/e1;->h:Z

    .line 19
    .line 20
    iput p13, p0, Lq0/e1;->j:I

    .line 21
    .line 22
    iput p14, p0, Lq0/e1;->k:I

    .line 23
    .line 24
    iput-object p15, p0, Lq0/e1;->l:Loi/l;

    .line 25
    .line 26
    move-object/from16 p1, p16

    .line 27
    .line 28
    iput-object p1, p0, Lq0/e1;->x:Lz1/X;

    .line 29
    .line 30
    move/from16 p1, p17

    .line 31
    .line 32
    iput p1, p0, Lq0/e1;->y:I

    .line 33
    .line 34
    move/from16 p1, p18

    .line 35
    .line 36
    iput p1, p0, Lq0/e1;->H:I

    .line 37
    .line 38
    move/from16 p1, p19

    .line 39
    .line 40
    iput p1, p0, Lq0/e1;->L:I

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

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
    iget v1, v0, Lq0/e1;->y:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v17

    .line 22
    iget v1, v0, Lq0/e1;->H:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v18

    .line 28
    iget-object v15, v0, Lq0/e1;->x:Lz1/X;

    .line 29
    .line 30
    iget v1, v0, Lq0/e1;->L:I

    .line 31
    .line 32
    iget-object v2, v0, Lq0/e1;->a:Ljava/lang/String;

    .line 33
    .line 34
    move/from16 v19, v1

    .line 35
    .line 36
    iget-object v1, v0, Lq0/e1;->b:LO0/i$a;

    .line 37
    .line 38
    move-object v4, v2

    .line 39
    iget-wide v2, v0, Lq0/e1;->c:J

    .line 40
    .line 41
    move-object v6, v4

    .line 42
    iget-wide v4, v0, Lq0/e1;->d:J

    .line 43
    .line 44
    move-object v8, v6

    .line 45
    iget-wide v6, v0, Lq0/e1;->e:J

    .line 46
    .line 47
    move-object v10, v8

    .line 48
    iget-wide v8, v0, Lq0/e1;->f:J

    .line 49
    .line 50
    move-object v11, v10

    .line 51
    iget v10, v0, Lq0/e1;->g:I

    .line 52
    .line 53
    move-object v12, v11

    .line 54
    iget-boolean v11, v0, Lq0/e1;->h:Z

    .line 55
    .line 56
    move-object v13, v12

    .line 57
    iget v12, v0, Lq0/e1;->j:I

    .line 58
    .line 59
    move-object v14, v13

    .line 60
    iget v13, v0, Lq0/e1;->k:I

    .line 61
    .line 62
    iget-object v0, v0, Lq0/e1;->l:Loi/l;

    .line 63
    .line 64
    move-object/from16 v20, v14

    .line 65
    .line 66
    move-object v14, v0

    .line 67
    move-object/from16 v0, v20

    .line 68
    .line 69
    invoke-static/range {v0 .. v19}, Lq0/g1;->b(Ljava/lang/String;LO0/i$a;JJJJIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 70
    .line 71
    .line 72
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object v0
.end method
