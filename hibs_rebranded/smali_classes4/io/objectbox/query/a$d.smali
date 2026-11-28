.class public Lio/objectbox/query/a$d;
.super Lio/objectbox/query/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/objectbox/query/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/objectbox/query/a$d$a;
    }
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
.field public final c:Lio/objectbox/query/a$d$a;

.field public final d:D

.field public final e:D


# direct methods
.method public constructor <init>(LS9/m;Lio/objectbox/query/a$d$a;DD)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$d$a;",
            "DD)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lio/objectbox/query/a;-><init>(LS9/m;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lio/objectbox/query/a$d;->c:Lio/objectbox/query/a$d$a;

    .line 5
    .line 6
    iput-wide p3, p0, Lio/objectbox/query/a$d;->d:D

    .line 7
    .line 8
    iput-wide p5, p0, Lio/objectbox/query/a$d;->e:D

    .line 9
    .line 10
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
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/query/a$d;->c:Lio/objectbox/query/a$d$a;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$d$a;->a:Lio/objectbox/query/a$d$a;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v3, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 8
    .line 9
    iget-wide v4, p0, Lio/objectbox/query/a$d;->d:D

    .line 10
    .line 11
    iget-wide v6, p0, Lio/objectbox/query/a$d;->e:D

    .line 12
    .line 13
    move-object v2, p1

    .line 14
    invoke-virtual/range {v2 .. v7}, Lio/objectbox/query/QueryBuilder;->d(LS9/m;DD)Lio/objectbox/query/QueryBuilder;

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 19
    .line 20
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lio/objectbox/query/a$d;->c:Lio/objectbox/query/a$d$a;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, " is not supported with two double values"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p1
.end method
