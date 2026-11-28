.class public final synthetic Lw7/l0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lq7/j;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:I

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Lq7/j;Ljava/util/List;IZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/l0;->a:Lq7/j;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/l0;->b:Ljava/util/List;

    .line 7
    .line 8
    iput p3, p0, Lw7/l0;->c:I

    .line 9
    .line 10
    iput-boolean p4, p0, Lw7/l0;->d:Z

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
    iget v2, p0, Lw7/l0;->c:I

    .line 15
    .line 16
    iget-boolean v3, p0, Lw7/l0;->d:Z

    .line 17
    .line 18
    iget-object v0, p0, Lw7/l0;->a:Lq7/j;

    .line 19
    .line 20
    iget-object v1, p0, Lw7/l0;->b:Ljava/util/List;

    .line 21
    .line 22
    invoke-static/range {v0 .. v5}, Lw7/o0;->a(Lq7/j;Ljava/util/List;IZLz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
