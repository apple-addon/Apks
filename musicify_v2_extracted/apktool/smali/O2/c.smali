.class public final LO2/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK2/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LK2/i<",
        "LO2/e;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LK2/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK2/i<",
            "LO2/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LK2/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK2/i<",
            "LO2/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO2/c;->a:LK2/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Loi/p;Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LO2/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, LO2/b;-><init>(Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LO2/c;->a:LK2/i;

    .line 8
    .line 9
    invoke-interface {p0, v0, p2}, LK2/i;->a(Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final getData()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "LO2/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LO2/c;->a:LK2/i;

    .line 2
    .line 3
    invoke-interface {p0}, LK2/i;->getData()LQj/g;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
