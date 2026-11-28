.class public final synthetic Lq0/d1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i$a;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:I

.field public final synthetic g:Z

.field public final synthetic h:I

.field public final synthetic j:Loi/l;

.field public final synthetic k:Lz1/X;


# direct methods
.method public synthetic constructor <init>(LO0/i$a;JJJJIZILoi/l;Lz1/X;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/d1;->a:LO0/i$a;

    .line 5
    .line 6
    iput-wide p2, p0, Lq0/d1;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, Lq0/d1;->c:J

    .line 9
    .line 10
    iput-wide p6, p0, Lq0/d1;->d:J

    .line 11
    .line 12
    iput-wide p8, p0, Lq0/d1;->e:J

    .line 13
    .line 14
    iput p10, p0, Lq0/d1;->f:I

    .line 15
    .line 16
    iput-boolean p11, p0, Lq0/d1;->g:Z

    .line 17
    .line 18
    iput p12, p0, Lq0/d1;->h:I

    .line 19
    .line 20
    iput-object p13, p0, Lq0/d1;->j:Loi/l;

    .line 21
    .line 22
    iput-object p14, p0, Lq0/d1;->k:Lz1/X;

    .line 23
    .line 24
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
    const/4 v1, 0x7

    .line 15
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v15

    .line 19
    iget-object v12, v0, Lq0/d1;->j:Loi/l;

    .line 20
    .line 21
    iget-object v13, v0, Lq0/d1;->k:Lz1/X;

    .line 22
    .line 23
    iget-object v1, v0, Lq0/d1;->a:LO0/i$a;

    .line 24
    .line 25
    move-object v3, v1

    .line 26
    iget-wide v1, v0, Lq0/d1;->b:J

    .line 27
    .line 28
    move-object v5, v3

    .line 29
    iget-wide v3, v0, Lq0/d1;->c:J

    .line 30
    .line 31
    move-object v7, v5

    .line 32
    iget-wide v5, v0, Lq0/d1;->d:J

    .line 33
    .line 34
    move-object v9, v7

    .line 35
    iget-wide v7, v0, Lq0/d1;->e:J

    .line 36
    .line 37
    move-object v10, v9

    .line 38
    iget v9, v0, Lq0/d1;->f:I

    .line 39
    .line 40
    move-object v11, v10

    .line 41
    iget-boolean v10, v0, Lq0/d1;->g:Z

    .line 42
    .line 43
    iget v0, v0, Lq0/d1;->h:I

    .line 44
    .line 45
    move-object/from16 v16, v11

    .line 46
    .line 47
    move v11, v0

    .line 48
    move-object/from16 v0, v16

    .line 49
    .line 50
    invoke-static/range {v0 .. v15}, Lq0/g1;->c(LO0/i$a;JJJJIZILoi/l;Lz1/X;Lz0/n;I)V

    .line 51
    .line 52
    .line 53
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object v0
.end method
