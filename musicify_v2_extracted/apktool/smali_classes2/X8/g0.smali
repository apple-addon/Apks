.class public final LX8/g0;
.super Lc8/a;
.source "MusicApp"


# instance fields
.field public final synthetic X:LX8/m0;


# direct methods
.method public constructor <init>(LX8/m0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX8/g0;->X:LX8/m0;

    .line 2
    .line 3
    invoke-direct {p0}, Lc8/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final u(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 2
    .line 3
    const-string v0, "view"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LX8/g0;->X:LX8/m0;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LX8/m0;->g:Lcom/apple/android/music/room/h;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/room/h;->a:Ljava/util/LinkedHashSet;

    .line 16
    .line 17
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final v(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 2
    .line 3
    const-string v0, "view"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LX8/g0;->X:LX8/m0;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LX8/m0;->g:Lcom/apple/android/music/room/h;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/room/h;->a:Ljava/util/LinkedHashSet;

    .line 16
    .line 17
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method
