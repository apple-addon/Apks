.class public final Lׅ/pv1;
.super Lׅ/zt;
.source "_"


# static fields
.field public static final B:Lׅ/pv1;

.field public static final А:Ljava/util/HashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/pv1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lׅ/zt;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/pv1;->B:Lׅ/pv1;

    .line 8
    .line 9
    new-instance v0, Ljava/util/HashMap;

    .line 10
    .line 11
    const/16 v1, 0x8

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lׅ/pv1;->А:Ljava/util/HashMap;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/String;)Lׅ/o30;
    .locals 3

    .line 1
    new-instance v0, Lׅ/o30;

    .line 2
    .line 3
    new-instance v1, Lׅ/g00;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p1, v2}, Lׅ/g00;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, p1, v1, v2}, Lׅ/o30;-><init>(Ljava/lang/String;Lׅ/tu0;Z)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final x(Lcom/auris/audioplayer/plugin/SkinInfo;)Lׅ/o30;
    .locals 4

    .line 1
    iget-object v0, p1, Lcom/auris/audioplayer/plugin/SkinInfo;->d:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auris/audioplayer/plugin/SkinInfo;->X()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    sget-object p1, Lׅ/pv1;->А:Ljava/util/HashMap;

    .line 10
    .line 11
    monitor-enter p1

    .line 12
    :try_start_0
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lׅ/o30;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    monitor-exit p1

    .line 21
    return-object v1

    .line 22
    :cond_0
    :try_start_1
    new-instance v1, Lׅ/ay0;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-direct {v1, v0, v2, v3}, Lׅ/o30;-><init>(Ljava/lang/String;Lׅ/tu0;Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    .line 31
    .line 32
    monitor-exit p1

    .line 33
    return-object v1

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    monitor-exit p1

    .line 36
    throw v0

    .line 37
    :cond_1
    sget-object p1, Lׅ/pv1;->А:Ljava/util/HashMap;

    .line 38
    .line 39
    monitor-enter p1

    .line 40
    :try_start_2
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Lׅ/o30;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 45
    .line 46
    monitor-exit p1

    .line 47
    invoke-virtual {p0, v0}, Lׅ/zt;->А(Ljava/lang/String;)Lׅ/o30;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :catchall_1
    move-exception v0

    .line 53
    monitor-exit p1

    .line 54
    throw v0
.end method
