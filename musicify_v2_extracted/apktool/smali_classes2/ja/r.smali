.class public final Lja/r;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lja/r;

.field public static final b:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final j:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field public static final k:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field public static final l:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final m:Ljava/lang/String;

.field public static final n:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static volatile o:Ljava/lang/Boolean;

.field public static volatile p:Ljava/lang/String;

.field public static volatile q:Ljava/lang/Boolean;

.field public static final r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LO2/e$a<",
            "Ljava/lang/Double;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final s:Lja/r$c;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lja/r;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lja/r;->a:Lja/r;

    .line 7
    .line 8
    const-string v0, "key_concerts_is_selected_location_nearby"

    .line 9
    .line 10
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lja/r;->b:LO2/e$a;

    .line 15
    .line 16
    const-string v0, "key_concerts_nearby_location_display_name"

    .line 17
    .line 18
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lja/r;->c:LO2/e$a;

    .line 23
    .line 24
    new-instance v0, LO2/e$a;

    .line 25
    .line 26
    const-string v1, "key_concerts_nearby_location_latitude"

    .line 27
    .line 28
    invoke-direct {v0, v1}, LO2/e$a;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lja/r;->d:LO2/e$a;

    .line 32
    .line 33
    new-instance v1, LO2/e$a;

    .line 34
    .line 35
    const-string v2, "key_concerts_nearby_location_longitude"

    .line 36
    .line 37
    invoke-direct {v1, v2}, LO2/e$a;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    sput-object v1, Lja/r;->e:LO2/e$a;

    .line 41
    .line 42
    const-string v2, "key_concerts_recent_locations_latitudes"

    .line 43
    .line 44
    invoke-static {v2}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    sput-object v2, Lja/r;->f:LO2/e$a;

    .line 49
    .line 50
    const-string v2, "key_concerts_recent_locations_longitudes"

    .line 51
    .line 52
    invoke-static {v2}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    sput-object v2, Lja/r;->g:LO2/e$a;

    .line 57
    .line 58
    const-string v2, "key_concerts_recent_locations_types"

    .line 59
    .line 60
    invoke-static {v2}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    sput-object v2, Lja/r;->h:LO2/e$a;

    .line 65
    .line 66
    const-string v2, "key_concerts_selected_location_city"

    .line 67
    .line 68
    invoke-static {v2}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    sput-object v2, Lja/r;->i:LO2/e$a;

    .line 73
    .line 74
    new-instance v2, LO2/e$a;

    .line 75
    .line 76
    const-string v3, "key_concerts_selected_location_latitude"

    .line 77
    .line 78
    invoke-direct {v2, v3}, LO2/e$a;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    sput-object v2, Lja/r;->j:LO2/e$a;

    .line 82
    .line 83
    new-instance v3, LO2/e$a;

    .line 84
    .line 85
    const-string v4, "key_concerts_selected_location_longitude"

    .line 86
    .line 87
    invoke-direct {v3, v4}, LO2/e$a;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    sput-object v3, Lja/r;->k:LO2/e$a;

    .line 91
    .line 92
    const-string v4, "key_concerts_selected_location_type"

    .line 93
    .line 94
    invoke-static {v4}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    sput-object v4, Lja/r;->l:LO2/e$a;

    .line 99
    .line 100
    const-string v4, "LOCALITY"

    .line 101
    .line 102
    sput-object v4, Lja/r;->m:Ljava/lang/String;

    .line 103
    .line 104
    const-string v4, "key_concerts_tooltip_dismissed"

    .line 105
    .line 106
    invoke-static {v4}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    sput-object v4, Lja/r;->n:LO2/e$a;

    .line 111
    .line 112
    filled-new-array {v0, v1, v2, v3}, [LO2/e$a;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    sput-object v0, Lja/r;->r:Ljava/util/List;

    .line 121
    .line 122
    new-instance v0, Lja/r$c;

    .line 123
    .line 124
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 125
    .line 126
    .line 127
    sput-object v0, Lja/r;->s:Lja/r$c;

    .line 128
    .line 129
    return-void
.end method

.method public static final a(Lgi/c;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lja/r;->a:Lja/r;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/r;->b()LQj/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p0}, Lcom/apple/android/music/library3/Q0;->v(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static b()LQj/g;
    .locals 7

    .line 1
    invoke-static {}, Lja/r;->f()Lja/E0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-wide v1, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lja/r;->j:LO2/e$a;

    .line 15
    .line 16
    invoke-virtual {v0, v2, v1}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {}, Lja/r;->f()Lja/E0;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sget-object v3, Lja/r;->k:LO2/e$a;

    .line 25
    .line 26
    invoke-virtual {v2, v3, v1}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {}, Lja/r;->f()Lja/E0;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 35
    .line 36
    sget-object v4, Lja/r;->b:LO2/e$a;

    .line 37
    .line 38
    invoke-virtual {v2, v4, v3}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-static {}, Lja/r;->f()Lja/E0;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    sget-object v4, Lja/r;->l:LO2/e$a;

    .line 47
    .line 48
    sget-object v5, Lja/r;->m:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v3, v4, v5}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    new-instance v4, Lja/r$b;

    .line 55
    .line 56
    const/4 v5, 0x5

    .line 57
    const/4 v6, 0x0

    .line 58
    invoke-direct {v4, v5, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 59
    .line 60
    .line 61
    const/4 v5, 0x4

    .line 62
    new-array v5, v5, [LQj/g;

    .line 63
    .line 64
    const/4 v6, 0x0

    .line 65
    aput-object v0, v5, v6

    .line 66
    .line 67
    const/4 v0, 0x1

    .line 68
    aput-object v1, v5, v0

    .line 69
    .line 70
    const/4 v0, 0x2

    .line 71
    aput-object v2, v5, v0

    .line 72
    .line 73
    const/4 v0, 0x3

    .line 74
    aput-object v3, v5, v0

    .line 75
    .line 76
    new-instance v0, LQj/e0;

    .line 77
    .line 78
    invoke-direct {v0, v5, v4}, LQj/e0;-><init>([LQj/g;Loi/s;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->o(LQj/g;)LQj/g;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    return-object v0
.end method

.method public static final c()Ljava/lang/String;
    .locals 5

    .line 1
    sget-object v0, Lja/r;->p:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    sget-object v0, Lja/r;->a:Lja/r;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    sget-object v1, Lja/r;->p:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-object v1

    .line 15
    :cond_1
    :try_start_1
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 16
    .line 17
    sget-object v1, LXj/b;->b:LXj/b;

    .line 18
    .line 19
    new-instance v2, Lja/r$a;

    .line 20
    .line 21
    const/4 v3, 0x2

    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-direct {v2, v3, v4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v1, v2}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/lang/String;

    .line 31
    .line 32
    sput-object v1, Lja/r;->p:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    .line 34
    monitor-exit v0

    .line 35
    return-object v1

    .line 36
    :catchall_0
    move-exception v1

    .line 37
    monitor-exit v0

    .line 38
    throw v1
.end method

.method public static f()Lja/E0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static g(Ljava/lang/String;)Ljava/util/List;
    .locals 6

    .line 1
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    if-eqz p0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :try_start_0
    new-instance v1, Lorg/json/JSONArray;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    new-instance v2, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v2, p0}, Ljava/util/ArrayList;-><init>(I)V

    .line 24
    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    :goto_0
    if-ge v3, p0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->getDouble(I)D

    .line 30
    .line 31
    .line 32
    move-result-wide v4

    .line 33
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return-object v2

    .line 44
    :catch_0
    :cond_2
    :goto_1
    return-object v0
.end method

.method public static final h(Lj8/B;Ljava/lang/String;)V
    .locals 11

    .line 1
    const-wide v0, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    iget-wide v2, p0, Lj8/B;->a:D

    .line 9
    .line 10
    move-wide v5, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide v5, v0

    .line 13
    :goto_0
    if-eqz p0, :cond_1

    .line 14
    .line 15
    iget-wide v0, p0, Lj8/B;->b:D

    .line 16
    .line 17
    :cond_1
    move-wide v7, v0

    .line 18
    sget-object p0, Lja/r;->a:Lja/r;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lja/r;->f()Lja/E0;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    new-instance v4, Lja/r$d;

    .line 28
    .line 29
    const/4 v10, 0x0

    .line 30
    move-object v9, p1

    .line 31
    invoke-direct/range {v4 .. v10}, Lja/r$d;-><init>(DDLjava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v4}, Lja/E0;->b(Loi/p;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public static i(Ljava/util/List;Lgi/i;)Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, Lorg/json/JSONArray;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lorg/json/JSONArray;

    .line 7
    .line 8
    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lorg/json/JSONArray;

    .line 12
    .line 13
    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Lj8/B;

    .line 31
    .line 32
    iget-wide v4, v3, Lj8/B;->a:D

    .line 33
    .line 34
    invoke-virtual {v0, v4, v5}, Lorg/json/JSONArray;->put(D)Lorg/json/JSONArray;

    .line 35
    .line 36
    .line 37
    iget-wide v4, v3, Lj8/B;->b:D

    .line 38
    .line 39
    invoke-virtual {v1, v4, v5}, Lorg/json/JSONArray;->put(D)Lorg/json/JSONArray;

    .line 40
    .line 41
    .line 42
    iget-object v3, v3, Lj8/B;->d:Lj8/K;

    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v2, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-static {}, Lja/r;->f()Lja/E0;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    iget-object p0, p0, Lja/E0;->a:LK2/i;

    .line 57
    .line 58
    new-instance v3, Lja/A;

    .line 59
    .line 60
    const/4 v4, 0x0

    .line 61
    invoke-direct {v3, v0, v1, v2, v4}, Lja/A;-><init>(Lorg/json/JSONArray;Lorg/json/JSONArray;Lorg/json/JSONArray;Lkotlin/coroutines/Continuation;)V

    .line 62
    .line 63
    .line 64
    invoke-static {p0, v3, p1}, LO2/j;->f(LK2/i;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 69
    .line 70
    if-ne p0, p1, :cond_1

    .line 71
    .line 72
    return-object p0

    .line 73
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0
.end method

.method public static final j(Lj8/B;Ljava/lang/String;)V
    .locals 13

    .line 1
    const-wide v0, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    iget-wide v2, p0, Lj8/B;->a:D

    .line 9
    .line 10
    move-wide v5, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide v5, v0

    .line 13
    :goto_0
    if-eqz p0, :cond_1

    .line 14
    .line 15
    iget-wide v0, p0, Lj8/B;->b:D

    .line 16
    .line 17
    :cond_1
    move-wide v7, v0

    .line 18
    if-eqz p0, :cond_2

    .line 19
    .line 20
    iget-boolean v0, p0, Lj8/B;->c:Z

    .line 21
    .line 22
    :goto_1
    move v9, v0

    .line 23
    goto :goto_2

    .line 24
    :cond_2
    const/4 v0, 0x0

    .line 25
    goto :goto_1

    .line 26
    :goto_2
    if-eqz p0, :cond_3

    .line 27
    .line 28
    iget-object v0, p0, Lj8/B;->d:Lj8/K;

    .line 29
    .line 30
    if-nez v0, :cond_4

    .line 31
    .line 32
    :cond_3
    sget-object v0, Lj8/K;->LOCALITY:Lj8/K;

    .line 33
    .line 34
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v10

    .line 38
    if-eqz p0, :cond_5

    .line 39
    .line 40
    :goto_3
    move-object v11, p1

    .line 41
    goto :goto_4

    .line 42
    :cond_5
    const/4 p1, 0x0

    .line 43
    goto :goto_3

    .line 44
    :goto_4
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    sput-object p0, Lja/r;->o:Ljava/lang/Boolean;

    .line 49
    .line 50
    if-nez v11, :cond_6

    .line 51
    .line 52
    const-string p0, ""

    .line 53
    .line 54
    goto :goto_5

    .line 55
    :cond_6
    move-object p0, v11

    .line 56
    :goto_5
    sput-object p0, Lja/r;->p:Ljava/lang/String;

    .line 57
    .line 58
    sget-object p0, Lja/r;->a:Lja/r;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lja/r;->f()Lja/E0;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    new-instance v4, Lja/r$e;

    .line 68
    .line 69
    const/4 v12, 0x0

    .line 70
    invoke-direct/range {v4 .. v12}, Lja/r$e;-><init>(DDZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v4}, Lja/E0;->b(Loi/p;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method


# virtual methods
.method public final d(Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p1, Lja/w;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lja/w;

    .line 7
    .line 8
    iget v1, v0, Lja/w;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lja/w;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lja/w;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lja/w;-><init>(Lja/r;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lja/w;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lja/w;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lja/r;->f()Lja/E0;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    iget-object p0, p0, Lja/E0;->a:LK2/i;

    .line 56
    .line 57
    invoke-interface {p0}, LK2/i;->getData()LQj/g;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    iput v2, v0, Lja/w;->c:I

    .line 62
    .line 63
    invoke-static {p0, v0}, Lcom/apple/android/music/library3/Q0;->v(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    if-ne p0, p1, :cond_3

    .line 68
    .line 69
    return-object p1

    .line 70
    :cond_3
    :goto_1
    check-cast p0, LO2/e;

    .line 71
    .line 72
    sget-object p1, Lja/r;->d:LO2/e$a;

    .line 73
    .line 74
    invoke-virtual {p0, p1}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Ljava/lang/Double;

    .line 79
    .line 80
    const-wide v0, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    if-eqz p1, :cond_4

    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 88
    .line 89
    .line 90
    move-result-wide v2

    .line 91
    move-wide v5, v2

    .line 92
    goto :goto_2

    .line 93
    :cond_4
    move-wide v5, v0

    .line 94
    :goto_2
    sget-object p1, Lja/r;->e:LO2/e$a;

    .line 95
    .line 96
    invoke-virtual {p0, p1}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    check-cast p0, Ljava/lang/Double;

    .line 101
    .line 102
    if-eqz p0, :cond_5

    .line 103
    .line 104
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 105
    .line 106
    .line 107
    move-result-wide p0

    .line 108
    move-wide v7, p0

    .line 109
    goto :goto_3

    .line 110
    :cond_5
    move-wide v7, v0

    .line 111
    :goto_3
    cmpg-double p0, v5, v0

    .line 112
    .line 113
    if-nez p0, :cond_6

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_6
    cmpg-double p0, v7, v0

    .line 117
    .line 118
    if-nez p0, :cond_7

    .line 119
    .line 120
    :goto_4
    const/4 p0, 0x0

    .line 121
    return-object p0

    .line 122
    :cond_7
    new-instance v4, Lj8/B;

    .line 123
    .line 124
    const/4 v9, 0x1

    .line 125
    sget-object v10, Lj8/K;->LOCALITY:Lj8/K;

    .line 126
    .line 127
    invoke-direct/range {v4 .. v10}, Lj8/B;-><init>(DDZLj8/K;)V

    .line 128
    .line 129
    .line 130
    return-object v4
.end method

.method public final e(Lgi/c;)Ljava/io/Serializable;
    .locals 12

    .line 1
    instance-of v0, p1, Lja/x;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lja/x;

    .line 7
    .line 8
    iget v1, v0, Lja/x;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lja/x;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lja/x;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lja/x;-><init>(Lja/r;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lja/x;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lja/x;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lja/x;->a:Lja/r;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lja/r;->f()Lja/E0;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object p1, p1, Lja/E0;->a:LK2/i;

    .line 58
    .line 59
    invoke-interface {p1}, LK2/i;->getData()LQj/g;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p0, v0, Lja/x;->a:Lja/r;

    .line 64
    .line 65
    iput v3, v0, Lja/x;->d:I

    .line 66
    .line 67
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->v(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-ne p1, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    check-cast p1, LO2/e;

    .line 75
    .line 76
    sget-object v0, Lja/r;->f:LO2/e$a;

    .line 77
    .line 78
    invoke-virtual {p1, v0}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    invoke-static {v0}, Lja/r;->g(Ljava/lang/String;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    sget-object v0, Lja/r;->g:LO2/e$a;

    .line 92
    .line 93
    invoke-virtual {p1, v0}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Ljava/lang/String;

    .line 98
    .line 99
    invoke-static {v0}, Lja/r;->g(Ljava/lang/String;)Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    sget-object v1, Lja/r;->h:LO2/e$a;

    .line 104
    .line 105
    invoke-virtual {p1, v1}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, Ljava/lang/String;

    .line 110
    .line 111
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 112
    .line 113
    const/4 v2, 0x0

    .line 114
    if-eqz p1, :cond_6

    .line 115
    .line 116
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    if-nez v3, :cond_4

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_4
    :try_start_0
    new-instance v3, Lorg/json/JSONArray;

    .line 124
    .line 125
    invoke-direct {v3, p1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    new-instance v4, Ljava/util/ArrayList;

    .line 133
    .line 134
    invoke-direct {v4, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 135
    .line 136
    .line 137
    move v5, v2

    .line 138
    :goto_2
    if-ge v5, p1, :cond_5

    .line 139
    .line 140
    invoke-virtual {v3, v5}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 145
    .line 146
    .line 147
    add-int/lit8 v5, v5, 0x1

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_5
    move-object v1, v4

    .line 151
    :catch_0
    :cond_6
    :goto_3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    invoke-static {v2, p1}, Lui/j;->n(II)Lui/f;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    new-instance v2, Ljava/util/ArrayList;

    .line 168
    .line 169
    const/16 v3, 0xa

    .line 170
    .line 171
    invoke-static {p1, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1}, Lui/d;->iterator()Ljava/util/Iterator;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    :goto_4
    move-object v3, p1

    .line 183
    check-cast v3, Lui/e;

    .line 184
    .line 185
    iget-boolean v3, v3, Lui/e;->c:Z

    .line 186
    .line 187
    if-eqz v3, :cond_8

    .line 188
    .line 189
    move-object v3, p1

    .line 190
    check-cast v3, Lbi/D;

    .line 191
    .line 192
    invoke-virtual {v3}, Lbi/D;->a()I

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    invoke-static {v3, v1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    check-cast v4, Ljava/lang/String;

    .line 201
    .line 202
    if-eqz v4, :cond_7

    .line 203
    .line 204
    sget-object v5, Lj8/J;->a:Lj8/J;

    .line 205
    .line 206
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    .line 208
    .line 209
    invoke-static {v4}, Lj8/J;->i(Ljava/lang/String;)Lj8/K;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    if-eqz v4, :cond_7

    .line 214
    .line 215
    :goto_5
    move-object v11, v4

    .line 216
    goto :goto_6

    .line 217
    :cond_7
    sget-object v4, Lj8/K;->LOCALITY:Lj8/K;

    .line 218
    .line 219
    goto :goto_5

    .line 220
    :goto_6
    new-instance v5, Lj8/B;

    .line 221
    .line 222
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    check-cast v4, Ljava/lang/Number;

    .line 227
    .line 228
    invoke-virtual {v4}, Ljava/lang/Number;->doubleValue()D

    .line 229
    .line 230
    .line 231
    move-result-wide v6

    .line 232
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    check-cast v3, Ljava/lang/Number;

    .line 237
    .line 238
    invoke-virtual {v3}, Ljava/lang/Number;->doubleValue()D

    .line 239
    .line 240
    .line 241
    move-result-wide v8

    .line 242
    const/4 v10, 0x0

    .line 243
    invoke-direct/range {v5 .. v11}, Lj8/B;-><init>(DDZLj8/K;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    goto :goto_4

    .line 250
    :cond_8
    return-object v2
.end method
