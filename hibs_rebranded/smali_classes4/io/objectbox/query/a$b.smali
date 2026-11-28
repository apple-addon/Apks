.class public Lio/objectbox/query/a$b;
.super Lio/objectbox/query/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/objectbox/query/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/objectbox/query/a$b$a;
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
.field public final c:Lio/objectbox/query/a$b$a;

.field public final d:[B


# direct methods
.method public constructor <init>(LS9/m;Lio/objectbox/query/a$b$a;[B)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$b$a;",
            "[B)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lio/objectbox/query/a;-><init>(LS9/m;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lio/objectbox/query/a$b;->c:Lio/objectbox/query/a$b$a;

    .line 5
    .line 6
    iput-object p3, p0, Lio/objectbox/query/a$b;->d:[B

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
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lio/objectbox/query/a$a;->g:[I

    .line 2
    .line 3
    iget-object v1, p0, Lio/objectbox/query/a$b;->c:Lio/objectbox/query/a$b$a;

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
    if-eq v0, v1, :cond_4

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_3

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq v0, v1, :cond_2

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    if-eq v0, v1, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x5

    .line 24
    if-ne v0, v1, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 27
    .line 28
    iget-object v1, p0, Lio/objectbox/query/a$b;->d:[B

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1}, Lio/objectbox/query/QueryBuilder;->k0(LS9/m;[B)Lio/objectbox/query/QueryBuilder;

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 35
    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lio/objectbox/query/a$b;->c:Lio/objectbox/query/a$b$a;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, " is not supported for byte[]"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :cond_1
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 60
    .line 61
    iget-object v1, p0, Lio/objectbox/query/a$b;->d:[B

    .line 62
    .line 63
    invoke-virtual {p1, v0, v1}, Lio/objectbox/query/QueryBuilder;->c0(LS9/m;[B)Lio/objectbox/query/QueryBuilder;

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 68
    .line 69
    iget-object v1, p0, Lio/objectbox/query/a$b;->d:[B

    .line 70
    .line 71
    invoke-virtual {p1, v0, v1}, Lio/objectbox/query/QueryBuilder;->N(LS9/m;[B)Lio/objectbox/query/QueryBuilder;

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 76
    .line 77
    iget-object v1, p0, Lio/objectbox/query/a$b;->d:[B

    .line 78
    .line 79
    invoke-virtual {p1, v0, v1}, Lio/objectbox/query/QueryBuilder;->F(LS9/m;[B)Lio/objectbox/query/QueryBuilder;

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_4
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 84
    .line 85
    iget-object v1, p0, Lio/objectbox/query/a$b;->d:[B

    .line 86
    .line 87
    invoke-virtual {p1, v0, v1}, Lio/objectbox/query/QueryBuilder;->w(LS9/m;[B)Lio/objectbox/query/QueryBuilder;

    .line 88
    .line 89
    .line 90
    :goto_0
    return-void
.end method
