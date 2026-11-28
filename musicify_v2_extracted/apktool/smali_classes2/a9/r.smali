.class public final synthetic La9/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Loi/l;

.field public final synthetic c:LO0/i$a;

.field public final synthetic d:LO0/i;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Z

.field public final synthetic h:I

.field public final synthetic j:I

.field public final synthetic k:Loi/a;

.field public final synthetic l:LH0/h;

.field public final synthetic x:I

.field public final synthetic y:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Loi/l;LO0/i$a;LO0/i;Ljava/lang/String;Ljava/lang/String;ZIILoi/a;LH0/h;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La9/r;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, La9/r;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, La9/r;->c:LO0/i$a;

    .line 9
    .line 10
    iput-object p4, p0, La9/r;->d:LO0/i;

    .line 11
    .line 12
    iput-object p5, p0, La9/r;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, La9/r;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-boolean p7, p0, La9/r;->g:Z

    .line 17
    .line 18
    iput p8, p0, La9/r;->h:I

    .line 19
    .line 20
    iput p9, p0, La9/r;->j:I

    .line 21
    .line 22
    iput-object p10, p0, La9/r;->k:Loi/a;

    .line 23
    .line 24
    iput-object p11, p0, La9/r;->l:LH0/h;

    .line 25
    .line 26
    iput p12, p0, La9/r;->x:I

    .line 27
    .line 28
    iput p13, p0, La9/r;->y:I

    .line 29
    .line 30
    iput p14, p0, La9/r;->H:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v11, p1

    .line 4
    .line 5
    check-cast v11, Lz0/n;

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
    iget v1, v0, La9/r;->x:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v12

    .line 22
    iget v1, v0, La9/r;->y:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v13

    .line 28
    iget-object v10, v0, La9/r;->l:LH0/h;

    .line 29
    .line 30
    iget v14, v0, La9/r;->H:I

    .line 31
    .line 32
    iget-object v1, v0, La9/r;->a:Ljava/lang/String;

    .line 33
    .line 34
    move-object v2, v1

    .line 35
    iget-object v1, v0, La9/r;->b:Loi/l;

    .line 36
    .line 37
    move-object v3, v2

    .line 38
    iget-object v2, v0, La9/r;->c:LO0/i$a;

    .line 39
    .line 40
    move-object v4, v3

    .line 41
    iget-object v3, v0, La9/r;->d:LO0/i;

    .line 42
    .line 43
    move-object v5, v4

    .line 44
    iget-object v4, v0, La9/r;->e:Ljava/lang/String;

    .line 45
    .line 46
    move-object v6, v5

    .line 47
    iget-object v5, v0, La9/r;->f:Ljava/lang/String;

    .line 48
    .line 49
    move-object v7, v6

    .line 50
    iget-boolean v6, v0, La9/r;->g:Z

    .line 51
    .line 52
    move-object v8, v7

    .line 53
    iget v7, v0, La9/r;->h:I

    .line 54
    .line 55
    move-object v9, v8

    .line 56
    iget v8, v0, La9/r;->j:I

    .line 57
    .line 58
    iget-object v0, v0, La9/r;->k:Loi/a;

    .line 59
    .line 60
    move-object v15, v9

    .line 61
    move-object v9, v0

    .line 62
    move-object v0, v15

    .line 63
    invoke-static/range {v0 .. v14}, La9/s;->c(Ljava/lang/String;Loi/l;LO0/i$a;LO0/i;Ljava/lang/String;Ljava/lang/String;ZIILoi/a;LH0/h;Lz0/n;III)V

    .line 64
    .line 65
    .line 66
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object v0
.end method
