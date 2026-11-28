.class public Lw4/k;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lv4/b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-static {}, Lv4/e;->a()Lv4/b;

    move-result-object v0

    invoke-direct {p0, v0}, Lw4/k;-><init>(Lv4/b;)V

    return-void
.end method

.method public constructor <init>(Lv4/b;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lw4/k;->a:Lv4/b;

    return-void
.end method


# virtual methods
.method public a(Ly4/b;)Lb9/e;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    new-instance v3, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v4, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v6, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v7, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v0, "application/xml"

    .line 22
    .line 23
    const-string v1, "application/json"

    .line 24
    .line 25
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v2, p0, Lw4/k;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    const-string v2, "Accept"

    .line 38
    .line 39
    invoke-interface {v6, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    :cond_0
    filled-new-array {v1}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v1, p0, Lw4/k;->a:Lv4/b;

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v1, "Content-Type"

    .line 53
    .line 54
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    new-array v8, v0, [Ljava/lang/String;

    .line 59
    .line 60
    iget-object v0, p0, Lw4/k;->a:Lv4/b;

    .line 61
    .line 62
    const-string v2, "POST"

    .line 63
    .line 64
    const/4 v9, 0x0

    .line 65
    const-string v1, "/Users/authenticatebyname"

    .line 66
    .line 67
    move-object v5, p1

    .line 68
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    return-object p1
.end method
