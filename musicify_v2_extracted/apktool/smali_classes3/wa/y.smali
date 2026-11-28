.class public final synthetic Lwa/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Landroid/graphics/Bitmap;

.field public final synthetic b:Landroid/graphics/Bitmap;

.field public final synthetic c:Landroid/graphics/Bitmap;

.field public final synthetic d:Loi/a;

.field public final synthetic e:Loi/a;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Loi/a;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/y;->a:Landroid/graphics/Bitmap;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/y;->b:Landroid/graphics/Bitmap;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/y;->c:Landroid/graphics/Bitmap;

    .line 9
    .line 10
    iput-object p4, p0, Lwa/y;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, Lwa/y;->e:Loi/a;

    .line 13
    .line 14
    iput p6, p0, Lwa/y;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lwa/y;->f:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    iget-object v0, p0, Lwa/y;->a:Landroid/graphics/Bitmap;

    .line 18
    .line 19
    iget-object v1, p0, Lwa/y;->b:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    iget-object v2, p0, Lwa/y;->c:Landroid/graphics/Bitmap;

    .line 22
    .line 23
    iget-object v3, p0, Lwa/y;->d:Loi/a;

    .line 24
    .line 25
    iget-object v4, p0, Lwa/y;->e:Loi/a;

    .line 26
    .line 27
    invoke-static/range {v0 .. v6}, Lwa/J;->d(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Loi/a;Loi/a;Lz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
