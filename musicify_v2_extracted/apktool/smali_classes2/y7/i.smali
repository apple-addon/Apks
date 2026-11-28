.class public final synthetic Ly7/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:Loi/p;

.field public final synthetic L:I

.field public final synthetic a:LO0/i;

.field public final synthetic b:LD7/h;

.field public final synthetic c:LD7/u;

.field public final synthetic d:LSb/A5;

.field public final synthetic e:LWb/s;

.field public final synthetic f:LSb/z5;

.field public final synthetic g:LSb/B5;

.field public final synthetic h:I

.field public final synthetic j:Z

.field public final synthetic k:LD7/q;

.field public final synthetic l:LD7/r;

.field public final synthetic x:Loi/l;

.field public final synthetic y:Loi/p;


# direct methods
.method public synthetic constructor <init>(LO0/i;LD7/h;LD7/u;LSb/A5;LWb/s;LSb/z5;LSb/B5;IZLD7/q;LD7/r;Loi/l;Loi/p;Loi/p;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/i;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Ly7/i;->b:LD7/h;

    .line 7
    .line 8
    iput-object p3, p0, Ly7/i;->c:LD7/u;

    .line 9
    .line 10
    iput-object p4, p0, Ly7/i;->d:LSb/A5;

    .line 11
    .line 12
    iput-object p5, p0, Ly7/i;->e:LWb/s;

    .line 13
    .line 14
    iput-object p6, p0, Ly7/i;->f:LSb/z5;

    .line 15
    .line 16
    iput-object p7, p0, Ly7/i;->g:LSb/B5;

    .line 17
    .line 18
    iput p8, p0, Ly7/i;->h:I

    .line 19
    .line 20
    iput-boolean p9, p0, Ly7/i;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, Ly7/i;->k:LD7/q;

    .line 23
    .line 24
    iput-object p11, p0, Ly7/i;->l:LD7/r;

    .line 25
    .line 26
    iput-object p12, p0, Ly7/i;->x:Loi/l;

    .line 27
    .line 28
    iput-object p13, p0, Ly7/i;->y:Loi/p;

    .line 29
    .line 30
    iput-object p14, p0, Ly7/i;->H:Loi/p;

    .line 31
    .line 32
    iput p15, p0, Ly7/i;->L:I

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
    iget v1, v0, Ly7/i;->L:I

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
    iget-object v9, v0, Ly7/i;->k:LD7/q;

    .line 23
    .line 24
    iget-object v10, v0, Ly7/i;->l:LD7/r;

    .line 25
    .line 26
    iget-object v12, v0, Ly7/i;->y:Loi/p;

    .line 27
    .line 28
    iget-object v13, v0, Ly7/i;->H:Loi/p;

    .line 29
    .line 30
    iget-object v1, v0, Ly7/i;->a:LO0/i;

    .line 31
    .line 32
    move-object v2, v1

    .line 33
    iget-object v1, v0, Ly7/i;->b:LD7/h;

    .line 34
    .line 35
    move-object v3, v2

    .line 36
    iget-object v2, v0, Ly7/i;->c:LD7/u;

    .line 37
    .line 38
    move-object v4, v3

    .line 39
    iget-object v3, v0, Ly7/i;->d:LSb/A5;

    .line 40
    .line 41
    move-object v5, v4

    .line 42
    iget-object v4, v0, Ly7/i;->e:LWb/s;

    .line 43
    .line 44
    move-object v6, v5

    .line 45
    iget-object v5, v0, Ly7/i;->f:LSb/z5;

    .line 46
    .line 47
    move-object v7, v6

    .line 48
    iget-object v6, v0, Ly7/i;->g:LSb/B5;

    .line 49
    .line 50
    move-object v8, v7

    .line 51
    iget v7, v0, Ly7/i;->h:I

    .line 52
    .line 53
    move-object v11, v8

    .line 54
    iget-boolean v8, v0, Ly7/i;->j:Z

    .line 55
    .line 56
    iget-object v0, v0, Ly7/i;->x:Loi/l;

    .line 57
    .line 58
    move-object/from16 v16, v11

    .line 59
    .line 60
    move-object v11, v0

    .line 61
    move-object/from16 v0, v16

    .line 62
    .line 63
    invoke-static/range {v0 .. v15}, Ly7/m;->a(LO0/i;LD7/h;LD7/u;LSb/A5;LWb/s;LSb/z5;LSb/B5;IZLD7/q;LD7/r;Loi/l;Loi/p;Loi/p;Lz0/n;I)V

    .line 64
    .line 65
    .line 66
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object v0
.end method
