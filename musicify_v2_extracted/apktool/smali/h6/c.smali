.class public final Lh6/c;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:J

.field public final d:J

.field public final e:Z

.field public final f:Ljk/t;


# direct methods
.method public constructor <init>(Ljk/D;)V
    .locals 2

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    sget-object v0, Lai/m;->NONE:Lai/m;

    new-instance v1, Lh6/a;

    invoke-direct {v1, p0}, Lh6/a;-><init>(Lh6/c;)V

    invoke-static {v0, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object v1

    iput-object v1, p0, Lh6/c;->a:Ljava/lang/Object;

    .line 21
    new-instance v1, Lh6/b;

    invoke-direct {v1, p0}, Lh6/b;-><init>(Lh6/c;)V

    invoke-static {v0, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object v0

    iput-object v0, p0, Lh6/c;->b:Ljava/lang/Object;

    .line 22
    iget-wide v0, p1, Ljk/D;->l:J

    iput-wide v0, p0, Lh6/c;->c:J

    .line 23
    iget-wide v0, p1, Ljk/D;->x:J

    iput-wide v0, p0, Lh6/c;->d:J

    .line 24
    iget-object v0, p1, Ljk/D;->e:Ljk/s;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Lh6/c;->e:Z

    .line 25
    iget-object p1, p1, Ljk/D;->f:Ljk/t;

    iput-object p1, p0, Lh6/c;->f:Ljk/t;

    return-void
.end method

.method public constructor <init>(Lwk/C;)V
    .locals 11

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v1, Lai/m;->NONE:Lai/m;

    new-instance v2, Lh6/a;

    invoke-direct {v2, p0}, Lh6/a;-><init>(Lh6/c;)V

    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object v2

    iput-object v2, p0, Lh6/c;->a:Ljava/lang/Object;

    .line 3
    new-instance v2, Lh6/b;

    invoke-direct {v2, p0}, Lh6/b;-><init>(Lh6/c;)V

    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object v1

    iput-object v1, p0, Lh6/c;->b:Ljava/lang/Object;

    const-wide v1, 0x7fffffffffffffffL

    .line 4
    invoke-virtual {p1, v1, v2}, Lwk/C;->o(J)Ljava/lang/String;

    move-result-object v3

    .line 5
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v3

    iput-wide v3, p0, Lh6/c;->c:J

    .line 6
    invoke-virtual {p1, v1, v2}, Lwk/C;->o(J)Ljava/lang/String;

    move-result-object v3

    .line 7
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v3

    iput-wide v3, p0, Lh6/c;->d:J

    .line 8
    invoke-virtual {p1, v1, v2}, Lwk/C;->o(J)Ljava/lang/String;

    move-result-object v3

    .line 9
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    const/4 v4, 0x0

    if-lez v3, :cond_0

    move v3, v0

    goto :goto_0

    :cond_0
    move v3, v4

    :goto_0
    iput-boolean v3, p0, Lh6/c;->e:Z

    .line 10
    invoke-virtual {p1, v1, v2}, Lwk/C;->o(J)Ljava/lang/String;

    move-result-object v3

    .line 11
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    .line 12
    new-instance v5, Ljk/t$a;

    invoke-direct {v5}, Ljk/t$a;-><init>()V

    move v6, v4

    :goto_1
    if-ge v6, v3, :cond_2

    .line 13
    invoke-virtual {p1, v1, v2}, Lwk/C;->o(J)Ljava/lang/String;

    move-result-object v7

    .line 14
    sget-object v8, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    const/16 v8, 0x3a

    const/4 v9, 0x6

    .line 15
    invoke-static {v7, v8, v4, v9}, LGj/A;->N(Ljava/lang/CharSequence;CII)I

    move-result v8

    const/4 v9, -0x1

    if-eq v8, v9, :cond_1

    .line 16
    invoke-virtual {v7, v4, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v9

    const-string v10, "substring(...)"

    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v9}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    add-int/2addr v8, v0

    invoke-virtual {v7, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v5, v9, v7}, Ljk/t$a;->d(Ljava/lang/String;Ljava/lang/String;)V

    add-int/2addr v6, v0

    goto :goto_1

    .line 17
    :cond_1
    const-string p0, "Unexpected header: "

    invoke-virtual {p0, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 18
    :cond_2
    invoke-virtual {v5}, Ljk/t$a;->e()Ljk/t;

    move-result-object p1

    iput-object p1, p0, Lh6/c;->f:Ljk/t;

    return-void
.end method


# virtual methods
.method public final a(Lwk/B;)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lh6/c;->c:J

    .line 2
    .line 3
    invoke-virtual {p1, v0, v1}, Lwk/B;->Z(J)Lwk/g;

    .line 4
    .line 5
    .line 6
    const/16 v0, 0xa

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lwk/B;->k0(I)Lwk/g;

    .line 9
    .line 10
    .line 11
    iget-wide v1, p0, Lh6/c;->d:J

    .line 12
    .line 13
    invoke-virtual {p1, v1, v2}, Lwk/B;->Z(J)Lwk/g;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lwk/B;->k0(I)Lwk/g;

    .line 17
    .line 18
    .line 19
    iget-boolean v1, p0, Lh6/c;->e:Z

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    const-wide/16 v1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-wide/16 v1, 0x0

    .line 27
    .line 28
    :goto_0
    invoke-virtual {p1, v1, v2}, Lwk/B;->Z(J)Lwk/g;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lwk/B;->k0(I)Lwk/g;

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lh6/c;->f:Ljk/t;

    .line 35
    .line 36
    invoke-virtual {p0}, Ljk/t;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    int-to-long v1, v1

    .line 41
    invoke-virtual {p1, v1, v2}, Lwk/B;->Z(J)Lwk/g;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lwk/B;->k0(I)Lwk/g;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Ljk/t;->size()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    const/4 v2, 0x0

    .line 52
    :goto_1
    if-ge v2, v1, :cond_1

    .line 53
    .line 54
    invoke-virtual {p0, v2}, Ljk/t;->e(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {p1, v3}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 59
    .line 60
    .line 61
    const-string v3, ": "

    .line 62
    .line 63
    invoke-virtual {p1, v3}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v2}, Ljk/t;->q(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-interface {p1, v3}, Lwk/g;->P(Ljava/lang/String;)Lwk/g;

    .line 71
    .line 72
    .line 73
    invoke-interface {p1, v0}, Lwk/g;->k0(I)Lwk/g;

    .line 74
    .line 75
    .line 76
    add-int/lit8 v2, v2, 0x1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    return-void
.end method
