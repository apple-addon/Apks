.class public final synthetic LJ6/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;


# instance fields
.field public final synthetic a:LJ6/q;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Ljava/util/concurrent/Semaphore;

.field public final synthetic e:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public synthetic constructor <init>(LJ6/q;Ljava/util/List;Ljava/util/List;Ljava/util/concurrent/Semaphore;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ6/p;->a:LJ6/q;

    .line 5
    .line 6
    iput-object p2, p0, LJ6/p;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LJ6/p;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, LJ6/p;->d:Ljava/util/concurrent/Semaphore;

    .line 11
    .line 12
    iput-object p5, p0, LJ6/p;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, LJ6/p;->a:LJ6/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, LJ6/p;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, LJ6/p;->b:Ljava/util/List;

    .line 18
    .line 19
    check-cast p1, Ljava/lang/Iterable;

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 36
    .line 37
    new-instance v3, LJ6/a;

    .line 38
    .line 39
    invoke-direct {v3, v2, v1}, LJ6/a;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v3}, LJ6/q;->b(LJ6/a;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget-object p1, p0, LJ6/p;->c:Ljava/util/List;

    .line 47
    .line 48
    check-cast p1, Ljava/lang/Iterable;

    .line 49
    .line 50
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_1

    .line 59
    .line 60
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 65
    .line 66
    new-instance v3, LJ6/a;

    .line 67
    .line 68
    invoke-direct {v3, v2, v1}, LJ6/a;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v3}, LJ6/q;->b(LJ6/a;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    invoke-virtual {v0}, LJ6/q;->e()V

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, LJ6/p;->d:Ljava/util/concurrent/Semaphore;

    .line 79
    .line 80
    invoke-virtual {p0}, Ljava/util/concurrent/Semaphore;->release()V

    .line 81
    .line 82
    .line 83
    return-void
.end method
