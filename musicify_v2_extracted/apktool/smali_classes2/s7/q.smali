.class public final synthetic Ls7/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:J

.field public final synthetic c:Lz1/X;

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:F

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:J

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Loi/a;

.field public final synthetic l:I

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(LO0/i;JLz1/X;FFFLjava/lang/String;JLjava/lang/String;Loi/a;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls7/q;->a:LO0/i;

    .line 5
    .line 6
    iput-wide p2, p0, Ls7/q;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Ls7/q;->c:Lz1/X;

    .line 9
    .line 10
    iput p5, p0, Ls7/q;->d:F

    .line 11
    .line 12
    iput p6, p0, Ls7/q;->e:F

    .line 13
    .line 14
    iput p7, p0, Ls7/q;->f:F

    .line 15
    .line 16
    iput-object p8, p0, Ls7/q;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-wide p9, p0, Ls7/q;->h:J

    .line 19
    .line 20
    iput-object p11, p0, Ls7/q;->j:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p12, p0, Ls7/q;->k:Loi/a;

    .line 23
    .line 24
    iput p13, p0, Ls7/q;->l:I

    .line 25
    .line 26
    iput p14, p0, Ls7/q;->x:I

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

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
    iget v1, v0, Ls7/q;->l:I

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
    iget v1, v0, Ls7/q;->x:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v14

    .line 28
    iget-object v10, v0, Ls7/q;->j:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v11, v0, Ls7/q;->k:Loi/a;

    .line 31
    .line 32
    iget-object v1, v0, Ls7/q;->a:LO0/i;

    .line 33
    .line 34
    move-object v3, v1

    .line 35
    iget-wide v1, v0, Ls7/q;->b:J

    .line 36
    .line 37
    move-object v4, v3

    .line 38
    iget-object v3, v0, Ls7/q;->c:Lz1/X;

    .line 39
    .line 40
    move-object v5, v4

    .line 41
    iget v4, v0, Ls7/q;->d:F

    .line 42
    .line 43
    move-object v6, v5

    .line 44
    iget v5, v0, Ls7/q;->e:F

    .line 45
    .line 46
    move-object v7, v6

    .line 47
    iget v6, v0, Ls7/q;->f:F

    .line 48
    .line 49
    move-object v8, v7

    .line 50
    iget-object v7, v0, Ls7/q;->g:Ljava/lang/String;

    .line 51
    .line 52
    move-wide/from16 p1, v1

    .line 53
    .line 54
    iget-wide v0, v0, Ls7/q;->h:J

    .line 55
    .line 56
    move-wide v15, v0

    .line 57
    move-object v0, v8

    .line 58
    move-wide v8, v15

    .line 59
    move-wide/from16 v1, p1

    .line 60
    .line 61
    invoke-static/range {v0 .. v14}, Ls7/u;->b(LO0/i;JLz1/X;FFFLjava/lang/String;JLjava/lang/String;Loi/a;Lz0/n;II)V

    .line 62
    .line 63
    .line 64
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object v0
.end method
