.class public final Landroidx/lifecycle/Transformations;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroidx/lifecycle/H;Loi/l;)Landroidx/lifecycle/MediatorLiveData;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/lifecycle/H;->isInitialized()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Landroidx/lifecycle/MediatorLiveData;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {p1, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, Landroidx/lifecycle/MediatorLiveData;-><init>(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, Landroidx/lifecycle/MediatorLiveData;

    .line 27
    .line 28
    invoke-direct {v0}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 29
    .line 30
    .line 31
    :goto_0
    new-instance v1, LI/G0;

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    invoke-direct {v1, v0, v2, p1}, LI/G0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    new-instance p1, Landroidx/lifecycle/Transformations$sam$androidx_lifecycle_Observer$0;

    .line 38
    .line 39
    invoke-direct {p1, v1}, Landroidx/lifecycle/Transformations$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p0, p1}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 43
    .line 44
    .line 45
    return-object v0
.end method

.method public static final b(Landroidx/lifecycle/H;Loi/l;)Landroidx/lifecycle/MediatorLiveData;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 7
    .line 8
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/lifecycle/H;->isInitialized()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {p1, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Landroidx/lifecycle/H;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, Landroidx/lifecycle/H;->isInitialized()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    new-instance v2, Landroidx/lifecycle/MediatorLiveData;

    .line 36
    .line 37
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-direct {v2, v1}, Landroidx/lifecycle/MediatorLiveData;-><init>(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    new-instance v2, Landroidx/lifecycle/MediatorLiveData;

    .line 46
    .line 47
    invoke-direct {v2}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    new-instance v2, Landroidx/lifecycle/MediatorLiveData;

    .line 52
    .line 53
    invoke-direct {v2}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 54
    .line 55
    .line 56
    :goto_0
    new-instance v1, Landroidx/lifecycle/a0;

    .line 57
    .line 58
    invoke-direct {v1, p1, v0, v2}, Landroidx/lifecycle/a0;-><init>(Loi/l;Lkotlin/jvm/internal/F;Landroidx/lifecycle/MediatorLiveData;)V

    .line 59
    .line 60
    .line 61
    new-instance p1, Landroidx/lifecycle/Transformations$sam$androidx_lifecycle_Observer$0;

    .line 62
    .line 63
    invoke-direct {p1, v1}, Landroidx/lifecycle/Transformations$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, p0, p1}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 67
    .line 68
    .line 69
    return-object v2
.end method
