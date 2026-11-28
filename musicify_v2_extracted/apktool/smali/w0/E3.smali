.class public final synthetic Lw0/E3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LH0/h;

.field public final synthetic c:LH0/h;

.field public final synthetic d:LH0/h;

.field public final synthetic e:LH0/h;

.field public final synthetic f:I

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic j:LS/k1;

.field public final synthetic k:LH0/h;

.field public final synthetic l:I

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LH0/h;LH0/h;LH0/h;LH0/h;IJJLS/k1;LH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/E3;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/E3;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/E3;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/E3;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/E3;->e:LH0/h;

    .line 13
    .line 14
    iput p6, p0, Lw0/E3;->f:I

    .line 15
    .line 16
    iput-wide p7, p0, Lw0/E3;->g:J

    .line 17
    .line 18
    iput-wide p9, p0, Lw0/E3;->h:J

    .line 19
    .line 20
    iput-object p11, p0, Lw0/E3;->j:LS/k1;

    .line 21
    .line 22
    iput-object p12, p0, Lw0/E3;->k:LH0/h;

    .line 23
    .line 24
    iput p13, p0, Lw0/E3;->l:I

    .line 25
    .line 26
    iput p14, p0, Lw0/E3;->x:I

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v12, p1

    .line 4
    .line 5
    check-cast v12, Lz0/n;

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
    iget v1, v0, Lw0/E3;->l:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v13

    .line 22
    iget-object v11, v0, Lw0/E3;->k:LH0/h;

    .line 23
    .line 24
    iget v14, v0, Lw0/E3;->x:I

    .line 25
    .line 26
    iget-object v1, v0, Lw0/E3;->a:LO0/i;

    .line 27
    .line 28
    move-object v2, v1

    .line 29
    iget-object v1, v0, Lw0/E3;->b:LH0/h;

    .line 30
    .line 31
    move-object v3, v2

    .line 32
    iget-object v2, v0, Lw0/E3;->c:LH0/h;

    .line 33
    .line 34
    move-object v4, v3

    .line 35
    iget-object v3, v0, Lw0/E3;->d:LH0/h;

    .line 36
    .line 37
    move-object v5, v4

    .line 38
    iget-object v4, v0, Lw0/E3;->e:LH0/h;

    .line 39
    .line 40
    move-object v6, v5

    .line 41
    iget v5, v0, Lw0/E3;->f:I

    .line 42
    .line 43
    move-object v8, v6

    .line 44
    iget-wide v6, v0, Lw0/E3;->g:J

    .line 45
    .line 46
    move-object v10, v8

    .line 47
    iget-wide v8, v0, Lw0/E3;->h:J

    .line 48
    .line 49
    iget-object v0, v0, Lw0/E3;->j:LS/k1;

    .line 50
    .line 51
    move-object v15, v10

    .line 52
    move-object v10, v0

    .line 53
    move-object v0, v15

    .line 54
    invoke-static/range {v0 .. v14}, Lw0/P3;->a(LO0/i;LH0/h;LH0/h;LH0/h;LH0/h;IJJLS/k1;LH0/h;Lz0/n;II)V

    .line 55
    .line 56
    .line 57
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object v0
.end method
