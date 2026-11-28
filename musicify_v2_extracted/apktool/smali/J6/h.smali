.class public final synthetic LJ6/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;


# instance fields
.field public final synthetic a:LJ6/q;

.field public final synthetic b:LJ6/b;

.field public final synthetic c:Ljava/util/LinkedList;

.field public final synthetic d:Ljava/util/concurrent/Semaphore;

.field public final synthetic e:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public synthetic constructor <init>(LJ6/q;LJ6/b;Ljava/util/LinkedList;Ljava/util/concurrent/Semaphore;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ6/h;->a:LJ6/q;

    .line 5
    .line 6
    iput-object p2, p0, LJ6/h;->b:LJ6/b;

    .line 7
    .line 8
    iput-object p3, p0, LJ6/h;->c:Ljava/util/LinkedList;

    .line 9
    .line 10
    iput-object p4, p0, LJ6/h;->d:Ljava/util/concurrent/Semaphore;

    .line 11
    .line 12
    iput-object p5, p0, LJ6/h;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 13

    .line 1
    iget-object v0, p0, LJ6/h;->a:LJ6/q;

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
    iget-object v1, p0, LJ6/h;->b:LJ6/b;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    iget-object v3, v1, LJ6/b;->e:LJ6/r;

    .line 17
    .line 18
    iget-object v4, p0, LJ6/h;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 19
    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    iget-object p1, v1, LJ6/b;->a:Ljava/util/List;

    .line 23
    .line 24
    check-cast p1, Ljava/lang/Iterable;

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 v1, 0x0

    .line 31
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_4

    .line 36
    .line 37
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    add-int/lit8 v6, v1, 0x1

    .line 42
    .line 43
    if-ltz v1, :cond_1

    .line 44
    .line 45
    move-object v8, v5

    .line 46
    check-cast v8, Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v3, v8}, LJ6/r;->a(Ljava/lang/String;)J

    .line 49
    .line 50
    .line 51
    move-result-wide v9

    .line 52
    if-eqz v4, :cond_0

    .line 53
    .line 54
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    move-object v11, v1

    .line 59
    goto :goto_1

    .line 60
    :cond_0
    move-object v11, v2

    .line 61
    :goto_1
    iget-object v7, v0, LJ6/q;->f:LJ6/e;

    .line 62
    .line 63
    const/4 v12, 0x0

    .line 64
    invoke-virtual/range {v7 .. v12}, LJ6/e;->b(Ljava/lang/String;JLjava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 65
    .line 66
    .line 67
    move v1, v6

    .line 68
    goto :goto_0

    .line 69
    :cond_1
    invoke-static {}, Lbi/o;->z()V

    .line 70
    .line 71
    .line 72
    throw v2

    .line 73
    :cond_2
    iget-object p1, p0, LJ6/h;->c:Ljava/util/LinkedList;

    .line 74
    .line 75
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_4

    .line 84
    .line 85
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    move-object v6, v1

    .line 90
    check-cast v6, Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {v3, v6}, LJ6/r;->a(Ljava/lang/String;)J

    .line 93
    .line 94
    .line 95
    move-result-wide v7

    .line 96
    if-eqz v4, :cond_3

    .line 97
    .line 98
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    move-object v9, v1

    .line 103
    goto :goto_3

    .line 104
    :cond_3
    move-object v9, v2

    .line 105
    :goto_3
    iget-object v5, v0, LJ6/q;->f:LJ6/e;

    .line 106
    .line 107
    const/4 v10, 0x0

    .line 108
    invoke-virtual/range {v5 .. v10}, LJ6/e;->b(Ljava/lang/String;JLjava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_4
    invoke-virtual {v0}, LJ6/q;->e()V

    .line 113
    .line 114
    .line 115
    iget-object p0, p0, LJ6/h;->d:Ljava/util/concurrent/Semaphore;

    .line 116
    .line 117
    invoke-virtual {p0}, Ljava/util/concurrent/Semaphore;->release()V

    .line 118
    .line 119
    .line 120
    return-void
.end method
