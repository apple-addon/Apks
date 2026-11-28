.class public interface abstract LO0/i;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO0/i$a;,
        LO0/i$b;,
        LO0/i$c;
    }
.end annotation


# virtual methods
.method public abstract b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Loi/p<",
            "-TR;-",
            "LO0/i$b;",
            "+TR;>;)TR;"
        }
    .end annotation
.end method

.method public d1(LO0/i;)LO0/i;
    .locals 1

    .line 1
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LO0/f;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LO0/f;-><init>(LO0/i;LO0/i;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public abstract l(Loi/l;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LO0/i$b;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation
.end method
