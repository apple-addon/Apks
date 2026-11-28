.class public Lio/objectbox/query/a$f;
.super Lio/objectbox/query/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/objectbox/query/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/objectbox/query/a$f$a;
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
.field public final c:Lio/objectbox/query/a$f$a;

.field public final d:[J


# direct methods
.method public constructor <init>(LS9/m;Lio/objectbox/query/a$f$a;[J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$f$a;",
            "[J)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lio/objectbox/query/a;-><init>(LS9/m;)V

    .line 2
    iput-object p2, p0, Lio/objectbox/query/a$f;->c:Lio/objectbox/query/a$f$a;

    .line 3
    iput-object p3, p0, Lio/objectbox/query/a$f;->d:[J

    return-void
.end method

.method public constructor <init>(LS9/m;Lio/objectbox/query/a$f$a;[Ljava/util/Date;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$f$a;",
            "[",
            "Ljava/util/Date;",
            ")V"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p1}, Lio/objectbox/query/a;-><init>(LS9/m;)V

    .line 5
    iput-object p2, p0, Lio/objectbox/query/a$f;->c:Lio/objectbox/query/a$f$a;

    .line 6
    array-length p1, p3

    new-array p1, p1, [J

    iput-object p1, p0, Lio/objectbox/query/a$f;->d:[J

    const/4 p1, 0x0

    .line 7
    :goto_0
    array-length p2, p3

    if-ge p1, p2, :cond_0

    .line 8
    iget-object p2, p0, Lio/objectbox/query/a$f;->d:[J

    aget-object v0, p3, p1

    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    move-result-wide v0

    aput-wide v0, p2, p1

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_0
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
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lio/objectbox/query/a$a;->d:[I

    .line 2
    .line 3
    iget-object v1, p0, Lio/objectbox/query/a$f;->c:Lio/objectbox/query/a$f$a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 18
    .line 19
    iget-object v1, p0, Lio/objectbox/query/a$f;->d:[J

    .line 20
    .line 21
    invoke-virtual {p1, v0, v1}, Lio/objectbox/query/QueryBuilder;->w0(LS9/m;[J)Lio/objectbox/query/QueryBuilder;

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lio/objectbox/query/a$f;->c:Lio/objectbox/query/a$f$a;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v1, " is not supported for long[]"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_1
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 51
    .line 52
    iget-object v1, p0, Lio/objectbox/query/a$f;->d:[J

    .line 53
    .line 54
    invoke-virtual {p1, v0, v1}, Lio/objectbox/query/QueryBuilder;->S(LS9/m;[J)Lio/objectbox/query/QueryBuilder;

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method
