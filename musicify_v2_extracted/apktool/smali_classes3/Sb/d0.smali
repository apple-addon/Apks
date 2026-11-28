.class public final synthetic LSb/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LO0/i;

.field public final synthetic c:F

.field public final synthetic d:Z

.field public final synthetic e:Loi/a;

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic j:I

.field public final synthetic k:La1/j;

.field public final synthetic l:LH0/h;

.field public final synthetic x:I

.field public final synthetic y:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LO0/i;FZLoi/a;JJFILa1/j;LH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/d0;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/d0;->b:LO0/i;

    .line 7
    .line 8
    iput p3, p0, LSb/d0;->c:F

    .line 9
    .line 10
    iput-boolean p4, p0, LSb/d0;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, LSb/d0;->e:Loi/a;

    .line 13
    .line 14
    iput-wide p6, p0, LSb/d0;->f:J

    .line 15
    .line 16
    iput-wide p8, p0, LSb/d0;->g:J

    .line 17
    .line 18
    iput p10, p0, LSb/d0;->h:F

    .line 19
    .line 20
    iput p11, p0, LSb/d0;->j:I

    .line 21
    .line 22
    iput-object p12, p0, LSb/d0;->k:La1/j;

    .line 23
    .line 24
    iput-object p13, p0, LSb/d0;->l:LH0/h;

    .line 25
    .line 26
    iput p14, p0, LSb/d0;->x:I

    .line 27
    .line 28
    iput p15, p0, LSb/d0;->y:I

    .line 29
    .line 30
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
    iget v1, v0, LSb/d0;->x:I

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
    iget-object v12, v0, LSb/d0;->l:LH0/h;

    .line 23
    .line 24
    iget v15, v0, LSb/d0;->y:I

    .line 25
    .line 26
    iget-object v1, v0, LSb/d0;->a:LO0/i;

    .line 27
    .line 28
    move-object v2, v1

    .line 29
    iget-object v1, v0, LSb/d0;->b:LO0/i;

    .line 30
    .line 31
    move-object v3, v2

    .line 32
    iget v2, v0, LSb/d0;->c:F

    .line 33
    .line 34
    move-object v4, v3

    .line 35
    iget-boolean v3, v0, LSb/d0;->d:Z

    .line 36
    .line 37
    move-object v5, v4

    .line 38
    iget-object v4, v0, LSb/d0;->e:Loi/a;

    .line 39
    .line 40
    move-object v7, v5

    .line 41
    iget-wide v5, v0, LSb/d0;->f:J

    .line 42
    .line 43
    move-object v9, v7

    .line 44
    iget-wide v7, v0, LSb/d0;->g:J

    .line 45
    .line 46
    move-object v10, v9

    .line 47
    iget v9, v0, LSb/d0;->h:F

    .line 48
    .line 49
    move-object v11, v10

    .line 50
    iget v10, v0, LSb/d0;->j:I

    .line 51
    .line 52
    iget-object v0, v0, LSb/d0;->k:La1/j;

    .line 53
    .line 54
    move-object/from16 v16, v11

    .line 55
    .line 56
    move-object v11, v0

    .line 57
    move-object/from16 v0, v16

    .line 58
    .line 59
    invoke-static/range {v0 .. v15}, LSb/e0;->a(LO0/i;LO0/i;FZLoi/a;JJFILa1/j;LH0/h;Lz0/n;II)V

    .line 60
    .line 61
    .line 62
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object v0
.end method
