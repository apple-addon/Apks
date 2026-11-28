.class public final LQj/m0;
.super LQj/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LQj/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lgi/i;


# direct methods
.method public constructor <init>(Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "LQj/h<",
            "-TT;>;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    check-cast p1, Lgi/i;

    .line 5
    .line 6
    iput-object p1, p0, LQj/m0;->a:Lgi/i;

    .line 7
    .line 8
    return-void
.end method
