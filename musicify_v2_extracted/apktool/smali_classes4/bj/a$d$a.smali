.class public final Lbj/a$d$a;
.super Lej/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lbj/a$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lej/b<",
        "Lbj/a$d;",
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
    new-instance p0, Lbj/a$d;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lbj/a$d;-><init>(Lej/d;Lej/f;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
