.class public final Lde/P;
.super Landroid/util/LruCache;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lde/d;


# direct methods
.method public constructor <init>(Lde/d;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lde/P;->a:Lde/d;

    .line 5
    .line 6
    const/16 p1, 0x14

    .line 7
    .line 8
    invoke-direct {p0, p1}, Landroid/util/LruCache;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final bridge synthetic entryRemoved(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/lang/Integer;

    .line 2
    .line 3
    check-cast p3, Lbe/n;

    .line 4
    .line 5
    check-cast p4, Lbe/n;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p0, p0, Lde/P;->a:Lde/d;

    .line 11
    .line 12
    iget-object p0, p0, Lde/d;->g:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method
