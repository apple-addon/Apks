.class public final Lg8/a;
.super Lb8/a;
.source "SourceFile"


# instance fields
.field public final i:I

.field public final j:I

.field public final k:Lb8/b;

.field public final l:Lb8/b;


# direct methods
.method public constructor <init>(IILb8/b;Lb8/b;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lb8/a;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lb8/d;->m:Lb8/d;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lb8/a;->s(Lb8/d;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lb8/e;->b:Lb8/e;

    .line 10
    .line 11
    sget-object v1, Lb8/e;->c:Lb8/e;

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0}, Lb8/a;->t(Ljava/util/Set;)V

    .line 18
    .line 19
    .line 20
    const/16 v0, 0x48

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lb8/a;->o(S)V

    .line 23
    .line 24
    .line 25
    iput p1, p0, Lg8/a;->i:I

    .line 26
    .line 27
    iput p2, p0, Lg8/a;->j:I

    .line 28
    .line 29
    iput-object p3, p0, Lg8/a;->k:Lb8/b;

    .line 30
    .line 31
    iput-object p4, p0, Lg8/a;->l:Lb8/b;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public b(Ld8/e;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lb8/a;->b(Ld8/e;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lg8/a;->i:I

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 7
    .line 8
    .line 9
    iget v0, p0, Lg8/a;->j:I

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {p1, v1}, Ld8/g;->h(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ld8/g;->h(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v1}, Ld8/g;->h(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Ld8/g;->h(I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lg8/a;->k:Lb8/b;

    .line 38
    .line 39
    invoke-virtual {v0}, Lb8/b;->d()[B

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lg8/a;->k:Lb8/b;

    .line 47
    .line 48
    invoke-virtual {v0}, Lb8/b;->a()S

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lg8/a;->k:Lb8/b;

    .line 56
    .line 57
    invoke-virtual {v0}, Lb8/b;->b()S

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lg8/a;->l:Lb8/b;

    .line 65
    .line 66
    invoke-virtual {v0}, Lb8/b;->d()[B

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lg8/a;->l:Lb8/b;

    .line 74
    .line 75
    invoke-virtual {v0}, Lb8/b;->a()S

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lg8/a;->l:Lb8/b;

    .line 83
    .line 84
    invoke-virtual {v0}, Lb8/b;->b()S

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public d(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Unmarshal Not Implemented."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method
