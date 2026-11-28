.class public final Lbj/a$d$c$a;
.super Lej/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lbj/a$d$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lej/b<",
        "Lbj/a$d$c;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Lej/d;Lej/f;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lej/j;
        }
    .end annotation

    .line 1
    new-instance p0, Lbj/a$d$c;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lbj/a$d$c;-><init>(Lej/d;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
