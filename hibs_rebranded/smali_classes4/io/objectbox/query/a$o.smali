.class public Lio/objectbox/query/a$o;
.super Lio/objectbox/query/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/objectbox/query/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "o"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/objectbox/query/a$o$a;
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
.field public final c:Lio/objectbox/query/a$o$a;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;

.field public final f:Lio/objectbox/query/QueryBuilder$b;


# direct methods
.method public constructor <init>(LS9/m;Lio/objectbox/query/a$o$a;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$o$a;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lio/objectbox/query/a;-><init>(LS9/m;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lio/objectbox/query/a$o;->c:Lio/objectbox/query/a$o$a;

    .line 5
    .line 6
    iput-object p3, p0, Lio/objectbox/query/a$o;->d:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, Lio/objectbox/query/a$o;->e:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p5, p0, Lio/objectbox/query/a$o;->f:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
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
    iget-object v0, p0, Lio/objectbox/query/a$o;->c:Lio/objectbox/query/a$o$a;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$o$a;->a:Lio/objectbox/query/a$o$a;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 8
    .line 9
    iget-object v1, p0, Lio/objectbox/query/a$o;->d:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v2, p0, Lio/objectbox/query/a$o;->e:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v3, p0, Lio/objectbox/query/a$o;->f:Lio/objectbox/query/QueryBuilder$b;

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1, v2, v3}, Lio/objectbox/query/QueryBuilder;->z(LS9/m;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object v1, Lio/objectbox/query/a$o$a;->b:Lio/objectbox/query/a$o$a;

    .line 20
    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 24
    .line 25
    iget-object v1, p0, Lio/objectbox/query/a$o;->d:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v2, p0, Lio/objectbox/query/a$o;->e:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p0, Lio/objectbox/query/a$o;->f:Lio/objectbox/query/QueryBuilder$b;

    .line 30
    .line 31
    invoke-virtual {p1, v0, v1, v2, v3}, Lio/objectbox/query/QueryBuilder;->I(LS9/m;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    sget-object v1, Lio/objectbox/query/a$o$a;->c:Lio/objectbox/query/a$o$a;

    .line 36
    .line 37
    if-ne v0, v1, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 40
    .line 41
    iget-object v1, p0, Lio/objectbox/query/a$o;->d:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v2, p0, Lio/objectbox/query/a$o;->e:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v3, p0, Lio/objectbox/query/a$o;->f:Lio/objectbox/query/QueryBuilder$b;

    .line 46
    .line 47
    invoke-virtual {p1, v0, v1, v2, v3}, Lio/objectbox/query/QueryBuilder;->Q(LS9/m;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    sget-object v1, Lio/objectbox/query/a$o$a;->d:Lio/objectbox/query/a$o$a;

    .line 52
    .line 53
    if-ne v0, v1, :cond_3

    .line 54
    .line 55
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 56
    .line 57
    iget-object v1, p0, Lio/objectbox/query/a$o;->d:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v2, p0, Lio/objectbox/query/a$o;->e:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v3, p0, Lio/objectbox/query/a$o;->f:Lio/objectbox/query/QueryBuilder$b;

    .line 62
    .line 63
    invoke-virtual {p1, v0, v1, v2, v3}, Lio/objectbox/query/QueryBuilder;->f0(LS9/m;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    sget-object v1, Lio/objectbox/query/a$o$a;->e:Lio/objectbox/query/a$o$a;

    .line 68
    .line 69
    if-ne v0, v1, :cond_4

    .line 70
    .line 71
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 72
    .line 73
    iget-object v1, p0, Lio/objectbox/query/a$o;->d:Ljava/lang/String;

    .line 74
    .line 75
    iget-object v2, p0, Lio/objectbox/query/a$o;->e:Ljava/lang/String;

    .line 76
    .line 77
    iget-object v3, p0, Lio/objectbox/query/a$o;->f:Lio/objectbox/query/QueryBuilder$b;

    .line 78
    .line 79
    invoke-virtual {p1, v0, v1, v2, v3}, Lio/objectbox/query/QueryBuilder;->n0(LS9/m;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 80
    .line 81
    .line 82
    :goto_0
    return-void

    .line 83
    :cond_4
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 84
    .line 85
    new-instance v0, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lio/objectbox/query/a$o;->c:Lio/objectbox/query/a$o$a;

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v1, " is not supported with two String values"

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw p1
.end method
