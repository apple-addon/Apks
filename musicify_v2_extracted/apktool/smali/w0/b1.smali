.class public final synthetic Lw0/b1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:J

.field public final synthetic d:I

.field public final synthetic e:Loi/p;

.field public final synthetic f:Loi/l;

.field public final synthetic g:Lx0/M;

.field public final synthetic h:Lui/f;

.field public final synthetic j:Lw0/H0;

.field public final synthetic k:Lw0/Z3;

.field public final synthetic l:Lw0/F0;

.field public final synthetic x:LT0/A;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Long;Ljava/lang/Long;JILoi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;LT0/A;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/b1;->a:Ljava/lang/Long;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/b1;->b:Ljava/lang/Long;

    .line 7
    .line 8
    iput-wide p3, p0, Lw0/b1;->c:J

    .line 9
    .line 10
    iput p5, p0, Lw0/b1;->d:I

    .line 11
    .line 12
    iput-object p6, p0, Lw0/b1;->e:Loi/p;

    .line 13
    .line 14
    iput-object p7, p0, Lw0/b1;->f:Loi/l;

    .line 15
    .line 16
    iput-object p8, p0, Lw0/b1;->g:Lx0/M;

    .line 17
    .line 18
    iput-object p9, p0, Lw0/b1;->h:Lui/f;

    .line 19
    .line 20
    iput-object p10, p0, Lw0/b1;->j:Lw0/H0;

    .line 21
    .line 22
    iput-object p11, p0, Lw0/b1;->k:Lw0/Z3;

    .line 23
    .line 24
    iput-object p12, p0, Lw0/b1;->l:Lw0/F0;

    .line 25
    .line 26
    iput-object p13, p0, Lw0/b1;->x:LT0/A;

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
    const/4 v1, 0x1

    .line 15
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v14

    .line 19
    iget-object v11, v0, Lw0/b1;->l:Lw0/F0;

    .line 20
    .line 21
    iget-object v12, v0, Lw0/b1;->x:LT0/A;

    .line 22
    .line 23
    iget-object v1, v0, Lw0/b1;->a:Ljava/lang/Long;

    .line 24
    .line 25
    move-object v2, v1

    .line 26
    iget-object v1, v0, Lw0/b1;->b:Ljava/lang/Long;

    .line 27
    .line 28
    move-object v4, v2

    .line 29
    iget-wide v2, v0, Lw0/b1;->c:J

    .line 30
    .line 31
    move-object v5, v4

    .line 32
    iget v4, v0, Lw0/b1;->d:I

    .line 33
    .line 34
    move-object v6, v5

    .line 35
    iget-object v5, v0, Lw0/b1;->e:Loi/p;

    .line 36
    .line 37
    move-object v7, v6

    .line 38
    iget-object v6, v0, Lw0/b1;->f:Loi/l;

    .line 39
    .line 40
    move-object v8, v7

    .line 41
    iget-object v7, v0, Lw0/b1;->g:Lx0/M;

    .line 42
    .line 43
    move-object v9, v8

    .line 44
    iget-object v8, v0, Lw0/b1;->h:Lui/f;

    .line 45
    .line 46
    move-object v10, v9

    .line 47
    iget-object v9, v0, Lw0/b1;->j:Lw0/H0;

    .line 48
    .line 49
    iget-object v0, v0, Lw0/b1;->k:Lw0/Z3;

    .line 50
    .line 51
    move-object v15, v10

    .line 52
    move-object v10, v0

    .line 53
    move-object v0, v15

    .line 54
    invoke-static/range {v0 .. v14}, Lw0/h1;->c(Ljava/lang/Long;Ljava/lang/Long;JILoi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;LT0/A;Lz0/n;I)V

    .line 55
    .line 56
    .line 57
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object v0
.end method
