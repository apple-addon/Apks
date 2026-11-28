.class public Lio/objectbox/query/a$i;
.super Lio/objectbox/query/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/objectbox/query/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/objectbox/query/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final c:[F

.field public final d:I


# direct methods
.method public constructor <init>(LS9/m;[FI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;[FI)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lio/objectbox/query/a;-><init>(LS9/m;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lio/objectbox/query/a$i;->c:[F

    .line 5
    .line 6
    iput p3, p0, Lio/objectbox/query/a$i;->d:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lba/P;)Lba/P;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lio/objectbox/query/a;->a(Lba/P;)Lba/P;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic b(Lba/P;)Lba/P;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lio/objectbox/query/a;->b(Lba/P;)Lba/P;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d(Lio/objectbox/query/QueryBuilder;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 2
    .line 3
    iget-object v1, p0, Lio/objectbox/query/a$i;->c:[F

    .line 4
    .line 5
    iget v2, p0, Lio/objectbox/query/a$i;->d:I

    .line 6
    .line 7
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->q0(LS9/m;[FI)Lio/objectbox/query/QueryBuilder;

    .line 8
    .line 9
    .line 10
    return-void
.end method
