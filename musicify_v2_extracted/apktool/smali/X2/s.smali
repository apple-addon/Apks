.class public interface abstract LX2/s;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX2/s$a;,
        LX2/s$b;
    }
.end annotation


# virtual methods
.method public abstract a(Loi/l;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LX2/s$b;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation
.end method

.method public abstract b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Loi/p<",
            "-TR;-",
            "LX2/s$b;",
            "+TR;>;)TR;"
        }
    .end annotation
.end method

.method public abstract c(LS/z1;)Z
.end method

.method public d(LX2/s;)LX2/s;
    .locals 1

    .line 1
    sget-object v0, LX2/s$a;->a:LX2/s$a;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LX2/h;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LX2/h;-><init>(LX2/s;LX2/s;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
