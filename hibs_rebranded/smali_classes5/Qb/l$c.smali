.class public LQb/l$c;
.super LSb/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQb/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public j:S

.field public k:S

.field public l:[S


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LSb/e;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LSb/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, LSb/a;->b(I)I

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, LSb/a;->f()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-short v0, v0

    .line 10
    iput-short v0, p0, LQb/l$c;->j:S

    .line 11
    .line 12
    invoke-virtual {p1}, LSb/a;->f()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    int-to-short v0, v0

    .line 17
    iput-short v0, p0, LQb/l$c;->k:S

    .line 18
    .line 19
    invoke-virtual {p1}, LSb/a;->e()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 26
    .line 27
    invoke-virtual {p1}, LSb/a;->e()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {p1}, LSb/a;->e()I

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, LSb/a;->e()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    iget v2, p1, LSb/a;->e:I

    .line 39
    .line 40
    mul-int/lit8 v3, v1, 0x2

    .line 41
    .line 42
    invoke-virtual {p1, v3}, LSb/a;->a(I)V

    .line 43
    .line 44
    .line 45
    iget-object v3, p0, LQb/l$c;->l:[S

    .line 46
    .line 47
    if-nez v3, :cond_1

    .line 48
    .line 49
    if-ltz v0, :cond_0

    .line 50
    .line 51
    const v3, 0xffff

    .line 52
    .line 53
    .line 54
    if-gt v0, v3, :cond_0

    .line 55
    .line 56
    new-array v0, v0, [S

    .line 57
    .line 58
    iput-object v0, p0, LQb/l$c;->l:[S

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    new-instance p1, LSb/b;

    .line 62
    .line 63
    const-string v0, "invalid array conformance"

    .line 64
    .line 65
    invoke-direct {p1, v0}, LSb/b;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p1

    .line 69
    :cond_1
    :goto_0
    invoke-virtual {p1, v2}, LSb/a;->i(I)LSb/a;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const/4 v0, 0x0

    .line 74
    :goto_1
    if-ge v0, v1, :cond_2

    .line 75
    .line 76
    iget-object v2, p0, LQb/l$c;->l:[S

    .line 77
    .line 78
    invoke-virtual {p1}, LSb/a;->f()I

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    int-to-short v3, v3

    .line 83
    aput-short v3, v2, v0

    .line 84
    .line 85
    add-int/lit8 v0, v0, 0x1

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    return-void
.end method

.method public b(LSb/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, LSb/a;->b(I)I

    .line 3
    .line 4
    .line 5
    iget-short v0, p0, LQb/l$c;->j:S

    .line 6
    .line 7
    invoke-virtual {p1, v0}, LSb/a;->m(I)V

    .line 8
    .line 9
    .line 10
    iget-short v0, p0, LQb/l$c;->k:S

    .line 11
    .line 12
    invoke-virtual {p1, v0}, LSb/a;->m(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LQb/l$c;->l:[S

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LQb/l$c;->l:[S

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 26
    .line 27
    iget-short v0, p0, LQb/l$c;->j:S

    .line 28
    .line 29
    div-int/lit8 v0, v0, 0x2

    .line 30
    .line 31
    iget-short v1, p0, LQb/l$c;->k:S

    .line 32
    .line 33
    div-int/lit8 v1, v1, 0x2

    .line 34
    .line 35
    invoke-virtual {p1, v1}, LSb/a;->k(I)V

    .line 36
    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-virtual {p1, v1}, LSb/a;->k(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 43
    .line 44
    .line 45
    iget v2, p1, LSb/a;->e:I

    .line 46
    .line 47
    mul-int/lit8 v3, v0, 0x2

    .line 48
    .line 49
    invoke-virtual {p1, v3}, LSb/a;->a(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v2}, LSb/a;->i(I)LSb/a;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    :goto_0
    if-ge v1, v0, :cond_0

    .line 57
    .line 58
    iget-object v2, p0, LQb/l$c;->l:[S

    .line 59
    .line 60
    aget-short v2, v2, v1

    .line 61
    .line 62
    invoke-virtual {p1, v2}, LSb/a;->m(I)V

    .line 63
    .line 64
    .line 65
    add-int/lit8 v1, v1, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    return-void
.end method
