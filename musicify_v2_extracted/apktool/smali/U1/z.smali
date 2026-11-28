.class public interface abstract LU1/z;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static b(LU1/z;LU1/j$a;FI)V
    .locals 1

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    int-to-float p2, v0

    .line 7
    :cond_0
    int-to-float p3, v0

    .line 8
    invoke-interface {p0, p1, p2, p3}, LU1/z;->a(LU1/j$a;FF)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract a(LU1/j$a;FF)V
.end method
