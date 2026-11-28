.class public final synthetic LJ6/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/medialibrary/results/l;

.field public final synthetic b:LJ6/q;

.field public final synthetic c:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public synthetic constructor <init>(LJ6/q;Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LJ6/o;->a:Lcom/apple/android/medialibrary/results/l;

    .line 5
    .line 6
    iput-object p1, p0, LJ6/o;->b:LJ6/q;

    .line 7
    .line 8
    iput-object p3, p0, LJ6/o;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    sget-object v0, LJ6/c;->a:LJ6/c;

    .line 2
    .line 3
    iget-object v1, p0, LJ6/o;->b:LJ6/q;

    .line 4
    .line 5
    iget-boolean v2, v1, LJ6/q;->b:Z

    .line 6
    .line 7
    iget-object v3, p0, LJ6/o;->a:Lcom/apple/android/medialibrary/results/l;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-virtual {v0, v3, v4, v2}, LJ6/c;->a(Lcom/apple/android/medialibrary/results/l;IZ)LJ6/b;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v0, v0, LJ6/b;->a:Ljava/util/List;

    .line 15
    .line 16
    check-cast v0, Ljava/lang/Iterable;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_4

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/lang/String;

    .line 33
    .line 34
    iget-object v4, v1, LJ6/q;->f:LJ6/e;

    .line 35
    .line 36
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    const-string v5, "storeID"

    .line 40
    .line 41
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v5, v4, LJ6/e;->a:Ljava/util/HashSet;

    .line 45
    .line 46
    invoke-virtual {v5, v2}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    invoke-virtual {v5}, Ljava/util/HashSet;->size()I

    .line 50
    .line 51
    .line 52
    iget-object v5, p0, LJ6/o;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 53
    .line 54
    if-eqz v5, :cond_1

    .line 55
    .line 56
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    if-nez v5, :cond_2

    .line 61
    .line 62
    :cond_1
    move-object v5, v2

    .line 63
    :cond_2
    iget-object v4, v4, LJ6/e;->b:Ljava/util/LinkedHashMap;

    .line 64
    .line 65
    invoke-static {v5, v4}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    check-cast v6, Ljava/util/HashMap;

    .line 70
    .line 71
    if-eqz v6, :cond_0

    .line 72
    .line 73
    invoke-interface {v6}, Ljava/util/Map;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    if-eqz v7, :cond_3

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    invoke-virtual {v6}, Ljava/util/HashMap;->size()I

    .line 81
    .line 82
    .line 83
    invoke-virtual {v6, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v6}, Ljava/util/HashMap;->size()I

    .line 87
    .line 88
    .line 89
    invoke-interface {v4, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    iget-object p0, v1, LJ6/q;->l:Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    return-void
.end method
