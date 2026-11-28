.class public final Ltb/c$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ltb/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Z

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:Ltb/g;

.field public h:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "-",
            "Lcom/apple/android/music/storeapi/modelprivate/Request;",
            "-",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lxb/d;",
            ">;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public i:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Ltb/c$a;->b:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Ltb/c$a;->c:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Ltb/c$a;->d:Z

    .line 10
    .line 11
    sget-object v0, Lbi/z;->a:Lbi/z;

    .line 12
    .line 13
    iput-object v0, p0, Ltb/c$a;->i:Ljava/util/Set;

    .line 14
    .line 15
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a()Ltb/b;
    .locals 4

    .line 1
    new-instance v0, Ltb/b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ltb/b;-><init>(Ltb/c$a;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v1, p0, Ltb/c$a;->b:Z

    .line 7
    .line 8
    iget-object v2, v0, Ltb/c;->c:Ljava/util/ArrayList;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lub/e;

    .line 13
    .line 14
    invoke-direct {v1}, Lub/e;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-boolean v1, p0, Ltb/c$a;->c:Z

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    new-instance v1, Lub/a;

    .line 25
    .line 26
    invoke-direct {v1}, Lub/a;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-boolean v1, p0, Ltb/c$a;->d:Z

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    new-instance v1, Lub/c;

    .line 37
    .line 38
    invoke-direct {v1}, Lub/c;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-boolean v1, p0, Ltb/c$a;->e:Z

    .line 45
    .line 46
    const-string v2, "<this>"

    .line 47
    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    iget-object v1, v0, Ltb/c;->d:Ljava/util/List;

    .line 51
    .line 52
    new-instance v3, Lwb/v$a;

    .line 53
    .line 54
    invoke-direct {v3}, Lxb/d$b;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    check-cast v1, Ljava/util/Collection;

    .line 61
    .line 62
    invoke-static {v1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    iput-object v1, v0, Ltb/c;->d:Ljava/util/List;

    .line 70
    .line 71
    :cond_3
    iget-boolean v1, p0, Ltb/c$a;->f:Z

    .line 72
    .line 73
    if-eqz v1, :cond_4

    .line 74
    .line 75
    iget-object v1, v0, Ltb/c;->d:Ljava/util/List;

    .line 76
    .line 77
    new-instance v3, Lwb/v$a;

    .line 78
    .line 79
    invoke-direct {v3}, Lxb/d$b;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    check-cast v1, Ljava/util/Collection;

    .line 86
    .line 87
    invoke-static {v1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    iput-object v1, v0, Ltb/c;->d:Ljava/util/List;

    .line 95
    .line 96
    :cond_4
    iget-object v1, p0, Ltb/c$a;->g:Ltb/g;

    .line 97
    .line 98
    if-eqz v1, :cond_5

    .line 99
    .line 100
    iput-object v1, v0, Ltb/c;->e:Ltb/g;

    .line 101
    .line 102
    :cond_5
    iget-object p0, p0, Ltb/c$a;->i:Ljava/util/Set;

    .line 103
    .line 104
    iput-object p0, v0, Ltb/c;->f:Ljava/util/Set;

    .line 105
    .line 106
    return-object v0
.end method

.method public final b([B)V
    .locals 1

    .line 1
    const-string v0, "body"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setBody([B)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final d(Ljava/util/Map;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/lang/String;

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/lang/String;

    .line 34
    .line 35
    iget-object v2, p0, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 36
    .line 37
    invoke-virtual {v2, v1, v0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
.end method

.method public final e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V
    .locals 1

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setMethod(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final f(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 7
    .line 8
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setUri(Landroid/net/Uri;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final g(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setParam(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final h(Ljava/util/HashMap;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/lang/String;

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/lang/String;

    .line 34
    .line 35
    iget-object v2, p0, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 36
    .line 37
    invoke-virtual {v2, v1, v0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setParam(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
.end method
