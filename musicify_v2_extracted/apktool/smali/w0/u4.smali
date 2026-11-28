.class public final synthetic Lw0/u4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lw0/y4;

.field public final synthetic b:Lw0/M4;

.field public final synthetic c:LO0/i;

.field public final synthetic d:Z

.field public final synthetic e:Lw0/r4;

.field public final synthetic f:Loi/p;

.field public final synthetic g:Loi/q;

.field public final synthetic h:F

.field public final synthetic j:F

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lw0/y4;Lw0/M4;LO0/i;ZLw0/r4;Loi/p;Loi/q;FFII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/u4;->a:Lw0/y4;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/u4;->b:Lw0/M4;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/u4;->c:LO0/i;

    .line 9
    .line 10
    iput-boolean p4, p0, Lw0/u4;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lw0/u4;->e:Lw0/r4;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/u4;->f:Loi/p;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/u4;->g:Loi/q;

    .line 17
    .line 18
    iput p8, p0, Lw0/u4;->h:F

    .line 19
    .line 20
    iput p9, p0, Lw0/u4;->j:F

    .line 21
    .line 22
    iput p10, p0, Lw0/u4;->k:I

    .line 23
    .line 24
    iput p11, p0, Lw0/u4;->l:I

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lw0/u4;->k:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v10

    .line 17
    iget v8, p0, Lw0/u4;->j:F

    .line 18
    .line 19
    iget v11, p0, Lw0/u4;->l:I

    .line 20
    .line 21
    iget-object v0, p0, Lw0/u4;->a:Lw0/y4;

    .line 22
    .line 23
    iget-object v1, p0, Lw0/u4;->b:Lw0/M4;

    .line 24
    .line 25
    iget-object v2, p0, Lw0/u4;->c:LO0/i;

    .line 26
    .line 27
    iget-boolean v3, p0, Lw0/u4;->d:Z

    .line 28
    .line 29
    iget-object v4, p0, Lw0/u4;->e:Lw0/r4;

    .line 30
    .line 31
    iget-object v5, p0, Lw0/u4;->f:Loi/p;

    .line 32
    .line 33
    iget-object v6, p0, Lw0/u4;->g:Loi/q;

    .line 34
    .line 35
    iget v7, p0, Lw0/u4;->h:F

    .line 36
    .line 37
    invoke-virtual/range {v0 .. v11}, Lw0/y4;->b(Lw0/M4;LO0/i;ZLw0/r4;Loi/p;Loi/q;FFLz0/n;II)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0
.end method
