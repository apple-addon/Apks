.class public final synthetic LSb/L2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Landroid/graphics/drawable/Drawable;

.field public final synthetic b:F

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Loi/a;


# direct methods
.method public synthetic constructor <init>(Landroid/graphics/drawable/Drawable;FLjava/lang/String;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/L2;->a:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    iput p2, p0, LSb/L2;->b:F

    .line 7
    .line 8
    iput-object p3, p0, LSb/L2;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LSb/L2;->d:Loi/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    iget-object v2, p0, LSb/L2;->c:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v3, p0, LSb/L2;->d:Loi/a;

    .line 17
    .line 18
    iget-object v0, p0, LSb/L2;->a:Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    iget v1, p0, LSb/L2;->b:F

    .line 21
    .line 22
    invoke-static/range {v0 .. v5}, LSb/M2;->a(Landroid/graphics/drawable/Drawable;FLjava/lang/String;Loi/a;Lz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
