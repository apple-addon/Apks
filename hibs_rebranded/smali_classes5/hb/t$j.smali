.class public Lhb/t$j;
.super Lib/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "j"
.end annotation


# instance fields
.field public a:I

.field public b:[Lhb/t$q;

.field public c:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lib/e;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public k(Lib/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, Lib/a;->e()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, Lhb/t$j;->a:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lib/a;->e()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1}, Lib/a;->e()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iput v1, p0, Lhb/t$j;->c:I

    .line 20
    .line 21
    if-eqz v0, :cond_3

    .line 22
    .line 23
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 24
    .line 25
    invoke-virtual {p1}, Lib/a;->e()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget v1, p1, Lib/a;->e:I

    .line 30
    .line 31
    mul-int/lit8 v2, v0, 0xc

    .line 32
    .line 33
    invoke-virtual {p1, v2}, Lib/a;->a(I)V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lhb/t$j;->b:[Lhb/t$q;

    .line 37
    .line 38
    if-nez v2, :cond_1

    .line 39
    .line 40
    if-ltz v0, :cond_0

    .line 41
    .line 42
    const v2, 0xffff

    .line 43
    .line 44
    .line 45
    if-gt v0, v2, :cond_0

    .line 46
    .line 47
    new-array v2, v0, [Lhb/t$q;

    .line 48
    .line 49
    iput-object v2, p0, Lhb/t$j;->b:[Lhb/t$q;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    new-instance p1, Lib/b;

    .line 53
    .line 54
    const-string v0, "invalid array conformance"

    .line 55
    .line 56
    invoke-direct {p1, v0}, Lib/b;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p1

    .line 60
    :cond_1
    :goto_0
    invoke-virtual {p1, v1}, Lib/a;->i(I)Lib/a;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const/4 v1, 0x0

    .line 65
    :goto_1
    if-ge v1, v0, :cond_3

    .line 66
    .line 67
    iget-object v2, p0, Lhb/t$j;->b:[Lhb/t$q;

    .line 68
    .line 69
    aget-object v3, v2, v1

    .line 70
    .line 71
    if-nez v3, :cond_2

    .line 72
    .line 73
    new-instance v3, Lhb/t$q;

    .line 74
    .line 75
    invoke-direct {v3}, Lhb/t$q;-><init>()V

    .line 76
    .line 77
    .line 78
    aput-object v3, v2, v1

    .line 79
    .line 80
    :cond_2
    iget-object v2, p0, Lhb/t$j;->b:[Lhb/t$q;

    .line 81
    .line 82
    aget-object v2, v2, v1

    .line 83
    .line 84
    invoke-virtual {v2, p1}, Lhb/t$q;->k(Lib/a;)V

    .line 85
    .line 86
    .line 87
    add-int/lit8 v1, v1, 0x1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    return-void
.end method

.method public m(Lib/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    iget v0, p0, Lhb/t$j;->a:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lhb/t$j;->b:[Lhb/t$q;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    iget v0, p0, Lhb/t$j;->c:I

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lhb/t$j;->b:[Lhb/t$q;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 26
    .line 27
    iget v0, p0, Lhb/t$j;->a:I

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 30
    .line 31
    .line 32
    iget v1, p1, Lib/a;->e:I

    .line 33
    .line 34
    mul-int/lit8 v2, v0, 0xc

    .line 35
    .line 36
    invoke-virtual {p1, v2}, Lib/a;->a(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v1}, Lib/a;->i(I)Lib/a;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/4 v1, 0x0

    .line 44
    :goto_0
    if-ge v1, v0, :cond_0

    .line 45
    .line 46
    iget-object v2, p0, Lhb/t$j;->b:[Lhb/t$q;

    .line 47
    .line 48
    aget-object v2, v2, v1

    .line 49
    .line 50
    invoke-virtual {v2, p1}, Lhb/t$q;->m(Lib/a;)V

    .line 51
    .line 52
    .line 53
    add-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    return-void
.end method
