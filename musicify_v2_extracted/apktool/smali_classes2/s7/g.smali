.class public final synthetic Ls7/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Lz1/X;

.field public final synthetic e:LH0/h;

.field public final synthetic f:I

.field public final synthetic g:Lw0/u5;

.field public final synthetic h:J

.field public final synthetic j:I

.field public final synthetic k:Loi/l;

.field public final synthetic l:I

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Loi/l;Lz1/X;LH0/h;ILw0/u5;JILoi/l;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls7/g;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Ls7/g;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Ls7/g;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Ls7/g;->d:Lz1/X;

    .line 11
    .line 12
    iput-object p5, p0, Ls7/g;->e:LH0/h;

    .line 13
    .line 14
    iput p6, p0, Ls7/g;->f:I

    .line 15
    .line 16
    iput-object p7, p0, Ls7/g;->g:Lw0/u5;

    .line 17
    .line 18
    iput-wide p8, p0, Ls7/g;->h:J

    .line 19
    .line 20
    iput p10, p0, Ls7/g;->j:I

    .line 21
    .line 22
    iput-object p11, p0, Ls7/g;->k:Loi/l;

    .line 23
    .line 24
    iput p12, p0, Ls7/g;->l:I

    .line 25
    .line 26
    iput p13, p0, Ls7/g;->x:I

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v11, p1

    .line 2
    check-cast v11, Lz0/n;

    .line 3
    .line 4
    move-object/from16 v0, p2

    .line 5
    .line 6
    check-cast v0, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget v0, p0, Ls7/g;->l:I

    .line 12
    .line 13
    or-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v12

    .line 19
    iget-object v4, p0, Ls7/g;->e:LH0/h;

    .line 20
    .line 21
    iget-object v10, p0, Ls7/g;->k:Loi/l;

    .line 22
    .line 23
    iget v13, p0, Ls7/g;->x:I

    .line 24
    .line 25
    iget-object v0, p0, Ls7/g;->a:LO0/i;

    .line 26
    .line 27
    iget-object v1, p0, Ls7/g;->b:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v2, p0, Ls7/g;->c:Loi/l;

    .line 30
    .line 31
    iget-object v3, p0, Ls7/g;->d:Lz1/X;

    .line 32
    .line 33
    iget v5, p0, Ls7/g;->f:I

    .line 34
    .line 35
    iget-object v6, p0, Ls7/g;->g:Lw0/u5;

    .line 36
    .line 37
    iget-wide v7, p0, Ls7/g;->h:J

    .line 38
    .line 39
    iget v9, p0, Ls7/g;->j:I

    .line 40
    .line 41
    invoke-static/range {v0 .. v13}, Ls7/m;->a(LO0/i;Ljava/lang/String;Loi/l;Lz1/X;LH0/h;ILw0/u5;JILoi/l;Lz0/n;II)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method
