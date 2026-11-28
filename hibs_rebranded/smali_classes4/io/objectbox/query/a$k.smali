.class public Lio/objectbox/query/a$k;
.super Lio/objectbox/query/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/objectbox/query/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "k"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/objectbox/query/a$k$a;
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
.field public final c:Lio/objectbox/query/a$k$a;

.field public final d:[Ljava/lang/String;

.field public final e:Lio/objectbox/query/QueryBuilder$b;


# direct methods
.method public constructor <init>(LS9/m;Lio/objectbox/query/a$k$a;[Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$k$a;",
            "[",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 5
    sget-object v0, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    invoke-direct {p0, p1, p2, p3, v0}, Lio/objectbox/query/a$k;-><init>(LS9/m;Lio/objectbox/query/a$k$a;[Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    return-void
.end method

.method public constructor <init>(LS9/m;Lio/objectbox/query/a$k$a;[Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$k$a;",
            "[",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lio/objectbox/query/a;-><init>(LS9/m;)V

    .line 2
    iput-object p2, p0, Lio/objectbox/query/a$k;->c:Lio/objectbox/query/a$k$a;

    .line 3
    iput-object p3, p0, Lio/objectbox/query/a$k;->d:[Ljava/lang/String;

    .line 4
    iput-object p4, p0, Lio/objectbox/query/a$k;->e:Lio/objectbox/query/QueryBuilder$b;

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
    iget-object v0, p0, Lio/objectbox/query/a$k;->c:Lio/objectbox/query/a$k$a;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$k$a;->a:Lio/objectbox/query/a$k$a;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 8
    .line 9
    iget-object v1, p0, Lio/objectbox/query/a$k;->d:[Ljava/lang/String;

    .line 10
    .line 11
    iget-object v2, p0, Lio/objectbox/query/a$k;->e:Lio/objectbox/query/QueryBuilder$b;

    .line 12
    .line 13
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->T(LS9/m;[Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 18
    .line 19
    new-instance v0, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lio/objectbox/query/a$k;->c:Lio/objectbox/query/a$k$a;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v1, " is not supported for String[]"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p1
.end method
