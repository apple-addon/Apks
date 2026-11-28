.class public final synthetic LVb/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic L:I

.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LV0/y;

.field public final synthetic f:Z

.field public final synthetic g:Lj7/a;

.field public final synthetic h:I

.field public final synthetic j:Z

.field public final synthetic k:La0/g;

.field public final synthetic l:LVb/I;

.field public final synthetic x:Lz1/X;

.field public final synthetic y:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;ZLj7/a;IZLa0/g;LVb/I;Lz1/X;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVb/a;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LVb/a;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LVb/a;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LVb/a;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, LVb/a;->e:LV0/y;

    .line 13
    .line 14
    iput-boolean p6, p0, LVb/a;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, LVb/a;->g:Lj7/a;

    .line 17
    .line 18
    iput p8, p0, LVb/a;->h:I

    .line 19
    .line 20
    iput-boolean p9, p0, LVb/a;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, LVb/a;->k:La0/g;

    .line 23
    .line 24
    iput-object p11, p0, LVb/a;->l:LVb/I;

    .line 25
    .line 26
    iput-object p12, p0, LVb/a;->x:Lz1/X;

    .line 27
    .line 28
    iput p13, p0, LVb/a;->y:I

    .line 29
    .line 30
    iput p14, p0, LVb/a;->H:I

    .line 31
    .line 32
    iput p15, p0, LVb/a;->L:I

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
    iget v1, v0, LVb/a;->H:I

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
    iget v12, v0, LVb/a;->y:I

    .line 23
    .line 24
    iget v15, v0, LVb/a;->L:I

    .line 25
    .line 26
    iget-object v1, v0, LVb/a;->a:LO0/i;

    .line 27
    .line 28
    move-object v2, v1

    .line 29
    iget-object v1, v0, LVb/a;->b:Ljava/lang/String;

    .line 30
    .line 31
    move-object v3, v2

    .line 32
    iget-object v2, v0, LVb/a;->c:Ljava/lang/String;

    .line 33
    .line 34
    move-object v4, v3

    .line 35
    iget-object v3, v0, LVb/a;->d:Ljava/lang/String;

    .line 36
    .line 37
    move-object v5, v4

    .line 38
    iget-object v4, v0, LVb/a;->e:LV0/y;

    .line 39
    .line 40
    move-object v6, v5

    .line 41
    iget-boolean v5, v0, LVb/a;->f:Z

    .line 42
    .line 43
    move-object v7, v6

    .line 44
    iget-object v6, v0, LVb/a;->g:Lj7/a;

    .line 45
    .line 46
    move-object v8, v7

    .line 47
    iget v7, v0, LVb/a;->h:I

    .line 48
    .line 49
    move-object v9, v8

    .line 50
    iget-boolean v8, v0, LVb/a;->j:Z

    .line 51
    .line 52
    move-object v10, v9

    .line 53
    iget-object v9, v0, LVb/a;->k:La0/g;

    .line 54
    .line 55
    move-object v11, v10

    .line 56
    iget-object v10, v0, LVb/a;->l:LVb/I;

    .line 57
    .line 58
    iget-object v0, v0, LVb/a;->x:Lz1/X;

    .line 59
    .line 60
    move-object/from16 v16, v11

    .line 61
    .line 62
    move-object v11, v0

    .line 63
    move-object/from16 v0, v16

    .line 64
    .line 65
    invoke-static/range {v0 .. v15}, LVb/b;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;ZLj7/a;IZLa0/g;LVb/I;Lz1/X;ILz0/n;II)V

    .line 66
    .line 67
    .line 68
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object v0
.end method
