.class public final LYi/a$b$c$a;
.super Lej/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LYi/a$b$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lej/b<",
        "LYi/a$b$c;",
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
    new-instance p0, LYi/a$b$c;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, LYi/a$b$c;-><init>(Lej/d;Lej/f;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
