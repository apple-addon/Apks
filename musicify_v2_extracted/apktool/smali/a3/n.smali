.class public final La3/n;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Landroid/content/Intent;)La3/m;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [LY2/c$b;

    .line 3
    .line 4
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, [LY2/c$b;

    .line 9
    .line 10
    invoke-static {v0}, LY2/d;->a([LY2/c$b;)LY2/f;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, La3/m;

    .line 15
    .line 16
    invoke-direct {v1, p0, v0}, La3/m;-><init>(Landroid/content/Intent;LY2/f;)V

    .line 17
    .line 18
    .line 19
    return-object v1
.end method
