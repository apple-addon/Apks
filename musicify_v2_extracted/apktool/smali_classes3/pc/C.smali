.class public final synthetic Lpc/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:F

.field public final synthetic c:Z

.field public final synthetic d:Ljava/lang/Integer;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;FZLjava/lang/Integer;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/C;->a:Ljava/util/List;

    .line 5
    .line 6
    iput p2, p0, Lpc/C;->b:F

    .line 7
    .line 8
    iput-boolean p3, p0, Lpc/C;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lpc/C;->d:Ljava/lang/Integer;

    .line 11
    .line 12
    iput p6, p0, Lpc/C;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    const/16 p1, 0x1b1

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    iget-object v3, p0, Lpc/C;->d:Ljava/lang/Integer;

    .line 16
    .line 17
    iget v6, p0, Lpc/C;->e:I

    .line 18
    .line 19
    iget-object v0, p0, Lpc/C;->a:Ljava/util/List;

    .line 20
    .line 21
    iget v1, p0, Lpc/C;->b:F

    .line 22
    .line 23
    iget-boolean v2, p0, Lpc/C;->c:Z

    .line 24
    .line 25
    invoke-static/range {v0 .. v6}, Lpc/E;->b(Ljava/util/List;FZLjava/lang/Integer;Lz0/n;II)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
