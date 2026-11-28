.class public final LUf/r;
.super LUf/s$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LUf/s<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">.b<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LUf/s;


# direct methods
.method public constructor <init>(LUf/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUf/r;->e:LUf/s;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LUf/s$b;-><init>(LUf/s;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(I)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/r;->e:LUf/s;

    .line 2
    .line 3
    invoke-virtual {p0}, LUf/s;->o()[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    aget-object p0, p0, p1

    .line 8
    .line 9
    return-object p0
.end method
