.class public final synthetic Lw7/j0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lq7/j;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lq7/j;Ljava/util/List;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/j0;->a:Lq7/j;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/j0;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-boolean p3, p0, Lw7/j0;->c:Z

    .line 9
    .line 10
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
    const/4 v2, 0x5

    .line 15
    iget-boolean v3, p0, Lw7/j0;->c:Z

    .line 16
    .line 17
    iget-object v0, p0, Lw7/j0;->a:Lq7/j;

    .line 18
    .line 19
    iget-object v1, p0, Lw7/j0;->b:Ljava/util/List;

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lw7/o0;->a(Lq7/j;Ljava/util/List;IZLz0/n;I)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method
