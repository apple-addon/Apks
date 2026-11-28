.class public final synthetic Luc/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Landroid/graphics/Bitmap;

.field public final synthetic b:F

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:La3/m;

.field public final synthetic j:Z

.field public final synthetic k:LY2/e;

.field public final synthetic l:I

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(Landroid/graphics/Bitmap;FILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luc/l;->a:Landroid/graphics/Bitmap;

    .line 5
    .line 6
    iput p2, p0, Luc/l;->b:F

    .line 7
    .line 8
    iput p3, p0, Luc/l;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Luc/l;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Luc/l;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Luc/l;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Luc/l;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Luc/l;->h:La3/m;

    .line 19
    .line 20
    iput-boolean p9, p0, Luc/l;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, Luc/l;->k:LY2/e;

    .line 23
    .line 24
    iput p11, p0, Luc/l;->l:I

    .line 25
    .line 26
    iput p12, p0, Luc/l;->x:I

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Luc/l;->l:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v11

    .line 17
    iget-object v6, p0, Luc/l;->g:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v7, p0, Luc/l;->h:La3/m;

    .line 20
    .line 21
    iget-object v9, p0, Luc/l;->k:LY2/e;

    .line 22
    .line 23
    iget v12, p0, Luc/l;->x:I

    .line 24
    .line 25
    iget-object v0, p0, Luc/l;->a:Landroid/graphics/Bitmap;

    .line 26
    .line 27
    iget v1, p0, Luc/l;->b:F

    .line 28
    .line 29
    iget v2, p0, Luc/l;->c:I

    .line 30
    .line 31
    iget-object v3, p0, Luc/l;->d:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v4, p0, Luc/l;->e:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v5, p0, Luc/l;->f:Ljava/lang/String;

    .line 36
    .line 37
    iget-boolean v8, p0, Luc/l;->j:Z

    .line 38
    .line 39
    invoke-static/range {v0 .. v12}, Luc/G;->d(Landroid/graphics/Bitmap;FILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;La3/m;ZLY2/e;Lz0/n;II)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
