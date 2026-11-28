.class public final LUf/O;
.super LUf/x0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LUf/x0<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:LTf/e;


# direct methods
.method public constructor <init>(Ljava/util/Iterator;LTf/e;)V
    .locals 0

    .line 1
    iput-object p2, p0, LUf/O;->b:LTf/e;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LUf/x0;-><init>(Ljava/util/Iterator;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/O;->b:LTf/e;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LTf/e;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
