.class public Lhb/w$k;
.super Lib/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "k"
.end annotation


# instance fields
.field public a:I

.field public b:[Lhb/w$h;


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
    iput v0, p0, Lhb/w$k;->a:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lib/a;->e()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 18
    .line 19
    invoke-virtual {p1}, Lib/a;->e()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget v1, p1, Lib/a;->e:I

    .line 24
    .line 25
    mul-int/lit8 v2, v0, 0x28

    .line 26
    .line 27
    invoke-virtual {p1, v2}, Lib/a;->a(I)V

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, Lhb/w$k;->b:[Lhb/w$h;

    .line 31
    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    if-ltz v0, :cond_0

    .line 35
    .line 36
    const v2, 0xffff

    .line 37
    .line 38
    .line 39
    if-gt v0, v2, :cond_0

    .line 40
    .line 41
    new-array v2, v0, [Lhb/w$h;

    .line 42
    .line 43
    iput-object v2, p0, Lhb/w$k;->b:[Lhb/w$h;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance p1, Lib/b;

    .line 47
    .line 48
    const-string v0, "invalid array conformance"

    .line 49
    .line 50
    invoke-direct {p1, v0}, Lib/b;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1

    .line 54
    :cond_1
    :goto_0
    invoke-virtual {p1, v1}, Lib/a;->i(I)Lib/a;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const/4 v1, 0x0

    .line 59
    :goto_1
    if-ge v1, v0, :cond_3

    .line 60
    .line 61
    iget-object v2, p0, Lhb/w$k;->b:[Lhb/w$h;

    .line 62
    .line 63
    aget-object v3, v2, v1

    .line 64
    .line 65
    if-nez v3, :cond_2

    .line 66
    .line 67
    new-instance v3, Lhb/w$h;

    .line 68
    .line 69
    invoke-direct {v3}, Lhb/w$h;-><init>()V

    .line 70
    .line 71
    .line 72
    aput-object v3, v2, v1

    .line 73
    .line 74
    :cond_2
    iget-object v2, p0, Lhb/w$k;->b:[Lhb/w$h;

    .line 75
    .line 76
    aget-object v2, v2, v1

    .line 77
    .line 78
    invoke-virtual {v2, p1}, Lhb/w$h;->k(Lib/a;)V

    .line 79
    .line 80
    .line 81
    add-int/lit8 v1, v1, 0x1

    .line 82
    .line 83
    goto :goto_1

    .line 84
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
    iget v0, p0, Lhb/w$k;->a:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lhb/w$k;->b:[Lhb/w$h;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lhb/w$k;->b:[Lhb/w$h;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 21
    .line 22
    iget v0, p0, Lhb/w$k;->a:I

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 25
    .line 26
    .line 27
    iget v1, p1, Lib/a;->e:I

    .line 28
    .line 29
    mul-int/lit8 v2, v0, 0x28

    .line 30
    .line 31
    invoke-virtual {p1, v2}, Lib/a;->a(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v1}, Lib/a;->i(I)Lib/a;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const/4 v1, 0x0

    .line 39
    :goto_0
    if-ge v1, v0, :cond_0

    .line 40
    .line 41
    iget-object v2, p0, Lhb/w$k;->b:[Lhb/w$h;

    .line 42
    .line 43
    aget-object v2, v2, v1

    .line 44
    .line 45
    invoke-virtual {v2, p1}, Lhb/w$h;->m(Lib/a;)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    return-void
.end method
