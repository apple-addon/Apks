.class public final synthetic Lla/N1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LV0/y;

.field public final synthetic f:F

.field public final synthetic g:Lj7/a;

.field public final synthetic h:I

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:I

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;IZZIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/N1;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lla/N1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lla/N1;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lla/N1;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lla/N1;->e:LV0/y;

    .line 13
    .line 14
    iput p6, p0, Lla/N1;->f:F

    .line 15
    .line 16
    iput-object p7, p0, Lla/N1;->g:Lj7/a;

    .line 17
    .line 18
    iput p8, p0, Lla/N1;->h:I

    .line 19
    .line 20
    iput-boolean p9, p0, Lla/N1;->j:Z

    .line 21
    .line 22
    iput-boolean p10, p0, Lla/N1;->k:Z

    .line 23
    .line 24
    iput p11, p0, Lla/N1;->l:I

    .line 25
    .line 26
    iput p13, p0, Lla/N1;->x:I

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
    const v0, 0xc00001

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result v12

    .line 18
    iget v10, p0, Lla/N1;->l:I

    .line 19
    .line 20
    iget v13, p0, Lla/N1;->x:I

    .line 21
    .line 22
    iget-object v0, p0, Lla/N1;->a:LO0/i;

    .line 23
    .line 24
    iget-object v1, p0, Lla/N1;->b:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v2, p0, Lla/N1;->c:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v3, p0, Lla/N1;->d:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v4, p0, Lla/N1;->e:LV0/y;

    .line 31
    .line 32
    iget v5, p0, Lla/N1;->f:F

    .line 33
    .line 34
    iget-object v6, p0, Lla/N1;->g:Lj7/a;

    .line 35
    .line 36
    iget v7, p0, Lla/N1;->h:I

    .line 37
    .line 38
    iget-boolean v8, p0, Lla/N1;->j:Z

    .line 39
    .line 40
    iget-boolean v9, p0, Lla/N1;->k:Z

    .line 41
    .line 42
    invoke-static/range {v0 .. v13}, Lla/O1;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;IZZILz0/n;II)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method
