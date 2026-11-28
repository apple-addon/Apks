.class public final synthetic Lb0/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lz1/c;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Lz1/X;

.field public final synthetic d:Loi/l;

.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic j:Ljava/util/Map;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lz1/c;LO0/i;Lz1/X;Loi/l;IZIILjava/util/Map;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/O;->a:Lz1/c;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/O;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/O;->c:Lz1/X;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/O;->d:Loi/l;

    .line 11
    .line 12
    iput p5, p0, Lb0/O;->e:I

    .line 13
    .line 14
    iput-boolean p6, p0, Lb0/O;->f:Z

    .line 15
    .line 16
    iput p7, p0, Lb0/O;->g:I

    .line 17
    .line 18
    iput p8, p0, Lb0/O;->h:I

    .line 19
    .line 20
    iput-object p9, p0, Lb0/O;->j:Ljava/util/Map;

    .line 21
    .line 22
    iput p10, p0, Lb0/O;->k:I

    .line 23
    .line 24
    iput p11, p0, Lb0/O;->l:I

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
    iget p1, p0, Lb0/O;->k:I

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
    iget p1, p0, Lb0/O;->l:I

    .line 18
    .line 19
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 20
    .line 21
    .line 22
    move-result v11

    .line 23
    iget v7, p0, Lb0/O;->h:I

    .line 24
    .line 25
    iget-object v8, p0, Lb0/O;->j:Ljava/util/Map;

    .line 26
    .line 27
    iget-object v0, p0, Lb0/O;->a:Lz1/c;

    .line 28
    .line 29
    iget-object v1, p0, Lb0/O;->b:LO0/i;

    .line 30
    .line 31
    iget-object v2, p0, Lb0/O;->c:Lz1/X;

    .line 32
    .line 33
    iget-object v3, p0, Lb0/O;->d:Loi/l;

    .line 34
    .line 35
    iget v4, p0, Lb0/O;->e:I

    .line 36
    .line 37
    iget-boolean v5, p0, Lb0/O;->f:Z

    .line 38
    .line 39
    iget v6, p0, Lb0/O;->g:I

    .line 40
    .line 41
    invoke-static/range {v0 .. v11}, Lb0/S;->a(Lz1/c;LO0/i;Lz1/X;Loi/l;IZIILjava/util/Map;Lz0/n;II)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method
