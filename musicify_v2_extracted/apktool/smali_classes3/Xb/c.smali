.class public final synthetic LXb/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lz1/X;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:LK1/h;

.field public final synthetic x:I

.field public final synthetic y:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LXb/c;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LXb/c;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LXb/c;->c:Lz1/X;

    .line 9
    .line 10
    iput p4, p0, LXb/c;->d:I

    .line 11
    .line 12
    iput p5, p0, LXb/c;->e:I

    .line 13
    .line 14
    iput-wide p6, p0, LXb/c;->f:J

    .line 15
    .line 16
    iput-wide p8, p0, LXb/c;->g:J

    .line 17
    .line 18
    iput-wide p10, p0, LXb/c;->h:J

    .line 19
    .line 20
    iput-boolean p12, p0, LXb/c;->j:Z

    .line 21
    .line 22
    iput-boolean p13, p0, LXb/c;->k:Z

    .line 23
    .line 24
    iput-object p14, p0, LXb/c;->l:LK1/h;

    .line 25
    .line 26
    iput p15, p0, LXb/c;->x:I

    .line 27
    .line 28
    move/from16 p1, p16

    .line 29
    .line 30
    iput p1, p0, LXb/c;->y:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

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
    iget v1, v0, LXb/c;->x:I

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
    iget-object v13, v0, LXb/c;->l:LK1/h;

    .line 23
    .line 24
    iget v1, v0, LXb/c;->y:I

    .line 25
    .line 26
    iget-object v2, v0, LXb/c;->a:LO0/i;

    .line 27
    .line 28
    move/from16 v16, v1

    .line 29
    .line 30
    iget-object v1, v0, LXb/c;->b:Ljava/lang/String;

    .line 31
    .line 32
    move-object v3, v2

    .line 33
    iget-object v2, v0, LXb/c;->c:Lz1/X;

    .line 34
    .line 35
    move-object v4, v3

    .line 36
    iget v3, v0, LXb/c;->d:I

    .line 37
    .line 38
    move-object v5, v4

    .line 39
    iget v4, v0, LXb/c;->e:I

    .line 40
    .line 41
    move-object v7, v5

    .line 42
    iget-wide v5, v0, LXb/c;->f:J

    .line 43
    .line 44
    move-object v9, v7

    .line 45
    iget-wide v7, v0, LXb/c;->g:J

    .line 46
    .line 47
    move-object v11, v9

    .line 48
    iget-wide v9, v0, LXb/c;->h:J

    .line 49
    .line 50
    move-object v12, v11

    .line 51
    iget-boolean v11, v0, LXb/c;->j:Z

    .line 52
    .line 53
    iget-boolean v0, v0, LXb/c;->k:Z

    .line 54
    .line 55
    move-object/from16 v17, v12

    .line 56
    .line 57
    move v12, v0

    .line 58
    move-object/from16 v0, v17

    .line 59
    .line 60
    invoke-static/range {v0 .. v16}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    .line 61
    .line 62
    .line 63
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object v0
.end method
