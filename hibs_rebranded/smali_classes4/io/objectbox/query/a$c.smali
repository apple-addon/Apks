.class public Lio/objectbox/query/a$c;
.super Lio/objectbox/query/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/objectbox/query/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/objectbox/query/a$c$a;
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
.field public final c:Lio/objectbox/query/a$c$a;

.field public final d:D


# direct methods
.method public constructor <init>(LS9/m;Lio/objectbox/query/a$c$a;D)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$c$a;",
            "D)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lio/objectbox/query/a;-><init>(LS9/m;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lio/objectbox/query/a$c;->c:Lio/objectbox/query/a$c$a;

    .line 5
    .line 6
    iput-wide p3, p0, Lio/objectbox/query/a$c;->d:D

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
    sget-object v0, Lio/objectbox/query/a$a;->e:[I

    .line 2
    .line 3
    iget-object v1, p0, Lio/objectbox/query/a$c;->c:Lio/objectbox/query/a$c$a;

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
    if-eq v0, v1, :cond_3

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 24
    .line 25
    iget-wide v1, p0, Lio/objectbox/query/a$c;->d:D

    .line 26
    .line 27
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->g0(LS9/m;D)Lio/objectbox/query/QueryBuilder;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 32
    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lio/objectbox/query/a$c;->c:Lio/objectbox/query/a$c$a;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, " is not supported for double"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_1
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 57
    .line 58
    iget-wide v1, p0, Lio/objectbox/query/a$c;->d:D

    .line 59
    .line 60
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->Y(LS9/m;D)Lio/objectbox/query/QueryBuilder;

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 65
    .line 66
    iget-wide v1, p0, Lio/objectbox/query/a$c;->d:D

    .line 67
    .line 68
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->J(LS9/m;D)Lio/objectbox/query/QueryBuilder;

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 73
    .line 74
    iget-wide v1, p0, Lio/objectbox/query/a$c;->d:D

    .line 75
    .line 76
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->B(LS9/m;D)Lio/objectbox/query/QueryBuilder;

    .line 77
    .line 78
    .line 79
    :goto_0
    return-void
.end method
