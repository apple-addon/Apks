.class public final synthetic LUa/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lkotlin/Pair;

.field public final synthetic b:LV0/n;

.field public final synthetic c:LI/c;

.field public final synthetic d:LI/c;

.field public final synthetic e:F

.field public final synthetic f:I

.field public final synthetic g:I

.field public final synthetic h:F

.field public final synthetic j:F

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/Pair;LV0/n;LI/c;LI/c;FIIFFII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUa/l;->a:Lkotlin/Pair;

    .line 5
    .line 6
    iput-object p2, p0, LUa/l;->b:LV0/n;

    .line 7
    .line 8
    iput-object p3, p0, LUa/l;->c:LI/c;

    .line 9
    .line 10
    iput-object p4, p0, LUa/l;->d:LI/c;

    .line 11
    .line 12
    iput p5, p0, LUa/l;->e:F

    .line 13
    .line 14
    iput p6, p0, LUa/l;->f:I

    .line 15
    .line 16
    iput p7, p0, LUa/l;->g:I

    .line 17
    .line 18
    iput p8, p0, LUa/l;->h:F

    .line 19
    .line 20
    iput p9, p0, LUa/l;->j:F

    .line 21
    .line 22
    iput p10, p0, LUa/l;->k:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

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
    const/16 p1, 0x1201

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v11

    .line 15
    iget-object v0, p0, LUa/l;->a:Lkotlin/Pair;

    .line 16
    .line 17
    iget-object v1, p0, LUa/l;->b:LV0/n;

    .line 18
    .line 19
    iget v8, p0, LUa/l;->j:F

    .line 20
    .line 21
    iget v9, p0, LUa/l;->k:I

    .line 22
    .line 23
    iget-object v2, p0, LUa/l;->c:LI/c;

    .line 24
    .line 25
    iget-object v3, p0, LUa/l;->d:LI/c;

    .line 26
    .line 27
    iget v4, p0, LUa/l;->e:F

    .line 28
    .line 29
    iget v5, p0, LUa/l;->f:I

    .line 30
    .line 31
    iget v6, p0, LUa/l;->g:I

    .line 32
    .line 33
    iget v7, p0, LUa/l;->h:F

    .line 34
    .line 35
    invoke-static/range {v0 .. v11}, LUa/B;->b(Lkotlin/Pair;LV0/n;LI/c;LI/c;FIIFFILz0/n;I)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
