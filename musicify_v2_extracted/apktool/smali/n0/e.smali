.class public final Ln0/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v0, 0x64

    .line 7
    .line 8
    iput v0, p0, Ln0/e;->a:I

    .line 9
    .line 10
    new-instance v0, LM0/q;

    .line 11
    .line 12
    invoke-direct {v0}, LM0/q;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, LM0/q;->addAll(Ljava/util/Collection;)Z

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Ln0/e;->b:LM0/q;

    .line 19
    .line 20
    new-instance v0, LM0/q;

    .line 21
    .line 22
    invoke-direct {v0}, LM0/q;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p1}, LM0/q;->addAll(Ljava/util/Collection;)Z

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Ln0/e;->c:LM0/q;

    .line 29
    .line 30
    return-void
.end method
