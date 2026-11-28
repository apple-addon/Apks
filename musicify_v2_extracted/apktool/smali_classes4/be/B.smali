.class public final Lbe/B;
.super Lke/a$a;
.source "MusicApp"


# virtual methods
.method public final bridge synthetic b(Landroid/content/Context;Landroid/os/Looper;Lne/d;Ljava/lang/Object;Lke/g$a;Lke/g$b;)Lke/a$f;
    .locals 12

    .line 1
    move-object/from16 p0, p4

    .line 2
    .line 3
    check-cast p0, Lbe/e$b;

    .line 4
    .line 5
    const-string v0, "Setting the API options is required."

    .line 6
    .line 7
    invoke-static {p0, v0}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lge/K;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    int-to-long v6, v0

    .line 14
    move-object/from16 v10, p5

    .line 15
    .line 16
    check-cast v10, Lle/y;

    .line 17
    .line 18
    move-object/from16 v11, p6

    .line 19
    .line 20
    check-cast v11, Lle/y;

    .line 21
    .line 22
    iget-object v5, p0, Lbe/e$b;->a:Lcom/google/android/gms/cast/CastDevice;

    .line 23
    .line 24
    iget-object v8, p0, Lbe/e$b;->c:Landroid/os/Bundle;

    .line 25
    .line 26
    iget-object v9, p0, Lbe/e$b;->d:Ljava/lang/String;

    .line 27
    .line 28
    move-object v2, p1

    .line 29
    move-object v3, p2

    .line 30
    move-object v4, p3

    .line 31
    invoke-direct/range {v1 .. v11}, Lge/K;-><init>(Landroid/content/Context;Landroid/os/Looper;Lne/d;Lcom/google/android/gms/cast/CastDevice;JLandroid/os/Bundle;Ljava/lang/String;Lle/y;Lle/y;)V

    .line 32
    .line 33
    .line 34
    return-object v1
.end method
