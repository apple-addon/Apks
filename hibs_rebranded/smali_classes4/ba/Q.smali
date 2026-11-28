.class public abstract Lba/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lba/P;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lba/P<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Lba/P;)Lba/P;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lba/P<",
            "TT;>;)",
            "Lba/P<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lba/g$b;

    .line 2
    .line 3
    check-cast p1, Lba/Q;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lba/g$b;-><init>(Lba/Q;Lba/Q;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public b(Lba/P;)Lba/P;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lba/P<",
            "TT;>;)",
            "Lba/P<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lba/g$a;

    .line 2
    .line 3
    check-cast p1, Lba/Q;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lba/g$a;-><init>(Lba/Q;Lba/Q;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public abstract c(Lio/objectbox/query/QueryBuilder;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;)V"
        }
    .end annotation
.end method
