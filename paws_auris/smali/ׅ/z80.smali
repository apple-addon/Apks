.class public final Lׅ/z80;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/ib0;
.implements Lׅ/sm1;
.implements Lׅ/h82;


# instance fields
.field public final A:Lׅ/g82;

.field public final B:Landroidx/fragment/app/B;

.field public final X:Lׅ/Н;

.field public x:Lׅ/sk0;

.field public y:Lׅ/vb1;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/B;Lׅ/g82;Lׅ/Н;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lׅ/z80;->x:Lׅ/sk0;

    .line 6
    .line 7
    iput-object v0, p0, Lׅ/z80;->y:Lׅ/vb1;

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/z80;->B:Landroidx/fragment/app/B;

    .line 10
    .line 11
    iput-object p2, p0, Lׅ/z80;->A:Lׅ/g82;

    .line 12
    .line 13
    iput-object p3, p0, Lׅ/z80;->X:Lׅ/Н;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/z80;->x:Lׅ/sk0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/sk0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/sk0;-><init>(Lׅ/qk0;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/z80;->x:Lׅ/sk0;

    .line 11
    .line 12
    new-instance v0, Lׅ/rm1;

    .line 13
    .line 14
    new-instance v1, Lׅ/fg1;

    .line 15
    .line 16
    const/4 v2, 0x5

    .line 17
    invoke-direct {v1, v2, p0}, Lׅ/fg1;-><init>(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, p0, v1}, Lׅ/rm1;-><init>(Lׅ/sm1;Lׅ/fg1;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Lׅ/vb1;

    .line 24
    .line 25
    invoke-direct {v1, v0}, Lׅ/vb1;-><init>(Lׅ/rm1;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lׅ/z80;->y:Lׅ/vb1;

    .line 29
    .line 30
    invoke-virtual {v1}, Lׅ/vb1;->K()V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lׅ/z80;->X:Lׅ/Н;

    .line 34
    .line 35
    invoke-virtual {v0}, Lׅ/Н;->run()V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public final getDefaultViewModelCreationExtras()Lׅ/vq;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/z80;->B:Landroidx/fragment/app/B;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :goto_0
    instance-of v2, v1, Landroid/content/ContextWrapper;

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    instance-of v2, v1, Landroid/app/Application;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    check-cast v1, Landroid/app/Application;

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    check-cast v1, Landroid/content/ContextWrapper;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v1, 0x0

    .line 30
    :goto_1
    new-instance v2, Lׅ/ww0;

    .line 31
    .line 32
    invoke-direct {v2}, Lׅ/ww0;-><init>()V

    .line 33
    .line 34
    .line 35
    iget-object v3, v2, Lׅ/vq;->В:Ljava/util/LinkedHashMap;

    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    sget-object v4, Lׅ/e82;->х:Lׅ/xy;

    .line 40
    .line 41
    invoke-interface {v3, v4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    :cond_2
    sget-object v1, Lׅ/uh;->Х:Lׅ/qc0;

    .line 45
    .line 46
    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    sget-object v1, Lׅ/uh;->X:Lׅ/rc0;

    .line 50
    .line 51
    invoke-interface {v3, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    iget-object v0, v0, Landroidx/fragment/app/B;->z0:Landroid/os/Bundle;

    .line 55
    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    sget-object v1, Lׅ/uh;->x:Lׅ/sc0;

    .line 59
    .line 60
    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    :cond_3
    return-object v2
.end method

.method public final getLifecycle()Lׅ/kk0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/z80;->B()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/z80;->x:Lׅ/sk0;

    .line 5
    .line 6
    return-object v0
.end method

.method public final getSavedStateRegistry()Lׅ/pm1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/z80;->B()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/z80;->y:Lׅ/vb1;

    .line 5
    .line 6
    iget-object v0, v0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/pm1;

    .line 9
    .line 10
    return-object v0
.end method

.method public final getViewModelStore()Lׅ/g82;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/z80;->B()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/z80;->A:Lׅ/g82;

    .line 5
    .line 6
    return-object v0
.end method

.method public final В(Lׅ/ik0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/z80;->x:Lׅ/sk0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/sk0;->х(Lׅ/ik0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
