.class public final synthetic LSb/s2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/model/LibraryState;

.field public final synthetic b:Z

.field public final synthetic c:LN8/q;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library/model/LibraryState;ZLN8/q;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/s2;->a:Lcom/apple/android/music/library/model/LibraryState;

    .line 5
    .line 6
    iput-boolean p2, p0, LSb/s2;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, LSb/s2;->c:LN8/q;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 p2, 0x1

    .line 9
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    iget-boolean v0, p0, LSb/s2;->b:Z

    .line 14
    .line 15
    iget-object v1, p0, LSb/s2;->c:LN8/q;

    .line 16
    .line 17
    iget-object p0, p0, LSb/s2;->a:Lcom/apple/android/music/library/model/LibraryState;

    .line 18
    .line 19
    invoke-static {p0, v0, v1, p1, p2}, LSb/t2;->a(Lcom/apple/android/music/library/model/LibraryState;ZLN8/q;Lz0/n;I)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0
.end method
