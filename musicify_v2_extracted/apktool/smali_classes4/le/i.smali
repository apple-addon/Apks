.class public final Lle/i;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Landroid/os/Looper;Ljava/lang/Object;Ljava/lang/String;)Lle/h;
    .locals 1

    .line 1
    const-string v0, "Listener must not be null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "Looper must not be null"

    .line 7
    .line 8
    invoke-static {p0, v0}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lle/h;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lle/h;-><init>(Landroid/os/Looper;Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
