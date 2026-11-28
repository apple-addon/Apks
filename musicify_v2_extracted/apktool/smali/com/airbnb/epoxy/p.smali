.class public abstract Lcom/airbnb/epoxy/p;
.super Lcom/airbnb/epoxy/f;
.source "MusicApp"


# instance fields
.field public final i:Lcom/airbnb/epoxy/Z;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/airbnb/epoxy/Q;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/airbnb/epoxy/w;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/airbnb/epoxy/Z;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/airbnb/epoxy/p;->i:Lcom/airbnb/epoxy/Z;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final x()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/p;->i:Lcom/airbnb/epoxy/Z;

    .line 2
    .line 3
    return-object p0
.end method

.method public final y(I)Lcom/airbnb/epoxy/w;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/p;->i:Lcom/airbnb/epoxy/Z;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/airbnb/epoxy/w;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    return-object p0
.end method
