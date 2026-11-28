.class public abstract Lba/g;
.super Lba/Q;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lba/g$b;,
        Lba/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lba/Q<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lba/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lba/Q<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lba/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lba/Q<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lba/Q;Lba/Q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lba/Q<",
            "TT;>;",
            "Lba/Q<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lba/Q;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lba/g;->a:Lba/Q;

    .line 5
    .line 6
    iput-object p2, p0, Lba/g;->b:Lba/Q;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public c(Lio/objectbox/query/QueryBuilder;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lba/g;->a:Lba/Q;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lba/Q;->c(Lio/objectbox/query/QueryBuilder;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lio/objectbox/query/QueryBuilder;->V()J

    .line 7
    .line 8
    .line 9
    move-result-wide v3

    .line 10
    iget-object v0, p0, Lba/g;->b:Lba/Q;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lba/Q;->c(Lio/objectbox/query/QueryBuilder;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lio/objectbox/query/QueryBuilder;->V()J

    .line 16
    .line 17
    .line 18
    move-result-wide v5

    .line 19
    move-object v1, p0

    .line 20
    move-object v2, p1

    .line 21
    invoke-virtual/range {v1 .. v6}, Lba/g;->d(Lio/objectbox/query/QueryBuilder;JJ)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public abstract d(Lio/objectbox/query/QueryBuilder;JJ)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;JJ)V"
        }
    .end annotation
.end method
