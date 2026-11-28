.class public Lio/objectbox/query/a$m;
.super Lio/objectbox/query/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/objectbox/query/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "m"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/objectbox/query/a$m$a;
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
.field public final c:Lio/objectbox/query/a$m$a;

.field public final d:Ljava/lang/String;

.field public final e:D


# direct methods
.method public constructor <init>(LS9/m;Lio/objectbox/query/a$m$a;Ljava/lang/String;D)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$m$a;",
            "Ljava/lang/String;",
            "D)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lio/objectbox/query/a;-><init>(LS9/m;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lio/objectbox/query/a$m;->c:Lio/objectbox/query/a$m$a;

    .line 5
    .line 6
    iput-object p3, p0, Lio/objectbox/query/a$m;->d:Ljava/lang/String;

    .line 7
    .line 8
    iput-wide p4, p0, Lio/objectbox/query/a$m;->e:D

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
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/query/a$m;->c:Lio/objectbox/query/a$m$a;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$m$a;->a:Lio/objectbox/query/a$m$a;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 8
    .line 9
    iget-object v1, p0, Lio/objectbox/query/a$m;->d:Ljava/lang/String;

    .line 10
    .line 11
    iget-wide v2, p0, Lio/objectbox/query/a$m;->e:D

    .line 12
    .line 13
    invoke-virtual {p1, v0, v1, v2, v3}, Lio/objectbox/query/QueryBuilder;->x(LS9/m;Ljava/lang/String;D)Lio/objectbox/query/QueryBuilder;

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v1, Lio/objectbox/query/a$m$a;->b:Lio/objectbox/query/a$m$a;

    .line 18
    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 22
    .line 23
    iget-object v1, p0, Lio/objectbox/query/a$m;->d:Ljava/lang/String;

    .line 24
    .line 25
    iget-wide v2, p0, Lio/objectbox/query/a$m;->e:D

    .line 26
    .line 27
    invoke-virtual {p1, v0, v1, v2, v3}, Lio/objectbox/query/QueryBuilder;->G(LS9/m;Ljava/lang/String;D)Lio/objectbox/query/QueryBuilder;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    sget-object v1, Lio/objectbox/query/a$m$a;->c:Lio/objectbox/query/a$m$a;

    .line 32
    .line 33
    if-ne v0, v1, :cond_2

    .line 34
    .line 35
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 36
    .line 37
    iget-object v1, p0, Lio/objectbox/query/a$m;->d:Ljava/lang/String;

    .line 38
    .line 39
    iget-wide v2, p0, Lio/objectbox/query/a$m;->e:D

    .line 40
    .line 41
    invoke-virtual {p1, v0, v1, v2, v3}, Lio/objectbox/query/QueryBuilder;->O(LS9/m;Ljava/lang/String;D)Lio/objectbox/query/QueryBuilder;

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    sget-object v1, Lio/objectbox/query/a$m$a;->d:Lio/objectbox/query/a$m$a;

    .line 46
    .line 47
    if-ne v0, v1, :cond_3

    .line 48
    .line 49
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 50
    .line 51
    iget-object v1, p0, Lio/objectbox/query/a$m;->d:Ljava/lang/String;

    .line 52
    .line 53
    iget-wide v2, p0, Lio/objectbox/query/a$m;->e:D

    .line 54
    .line 55
    invoke-virtual {p1, v0, v1, v2, v3}, Lio/objectbox/query/QueryBuilder;->d0(LS9/m;Ljava/lang/String;D)Lio/objectbox/query/QueryBuilder;

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    sget-object v1, Lio/objectbox/query/a$m$a;->e:Lio/objectbox/query/a$m$a;

    .line 60
    .line 61
    if-ne v0, v1, :cond_4

    .line 62
    .line 63
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 64
    .line 65
    iget-object v1, p0, Lio/objectbox/query/a$m;->d:Ljava/lang/String;

    .line 66
    .line 67
    iget-wide v2, p0, Lio/objectbox/query/a$m;->e:D

    .line 68
    .line 69
    invoke-virtual {p1, v0, v1, v2, v3}, Lio/objectbox/query/QueryBuilder;->l0(LS9/m;Ljava/lang/String;D)Lio/objectbox/query/QueryBuilder;

    .line 70
    .line 71
    .line 72
    :goto_0
    return-void

    .line 73
    :cond_4
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 74
    .line 75
    new-instance v0, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lio/objectbox/query/a$m;->c:Lio/objectbox/query/a$m$a;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v1, " is not supported with two String values"

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p1
.end method
