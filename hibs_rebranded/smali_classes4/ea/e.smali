.class public final Lea/e;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Lio/objectbox/BoxStore;Ljava/lang/String;Lea/h;)Lio/objectbox/sync/a;
    .locals 1

    .line 1
    new-instance v0, Lio/objectbox/sync/a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lio/objectbox/sync/a;-><init>(Lio/objectbox/BoxStore;Ljava/lang/String;Lea/h;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static b(Lio/objectbox/BoxStore;Ljava/lang/String;[Lea/h;)Lio/objectbox/sync/a;
    .locals 1

    .line 1
    new-instance v0, Lio/objectbox/sync/a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lio/objectbox/sync/a;-><init>(Lio/objectbox/BoxStore;Ljava/lang/String;[Lea/h;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static c(LS9/f;Ljava/lang/String;Lea/h;)Lea/m;
    .locals 1

    .line 1
    new-instance v0, Lea/m;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lea/m;-><init>(LS9/f;Ljava/lang/String;Lea/h;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static d()Z
    .locals 1

    .line 1
    invoke-static {}, Lio/objectbox/BoxStore;->e3()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static e()Z
    .locals 1

    .line 1
    invoke-static {}, Lea/e;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lea/e;->f()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public static f()Z
    .locals 1

    .line 1
    invoke-static {}, Lio/objectbox/BoxStore;->i3()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static g(Lio/objectbox/BoxStore;Ljava/lang/String;Lea/h;)Lha/f;
    .locals 1

    .line 1
    new-instance v0, Lha/f;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lha/f;-><init>(Lio/objectbox/BoxStore;Ljava/lang/String;Lea/h;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static h(Lio/objectbox/BoxStore;Ljava/lang/String;[Lea/h;)Lha/f;
    .locals 1

    .line 1
    new-instance v0, Lha/f;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lha/f;-><init>(Lio/objectbox/BoxStore;Ljava/lang/String;[Lea/h;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
