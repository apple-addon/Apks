.class public Lhb/w$d;
.super Lgb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public g:I

.field public h:Ljava/lang/String;

.field public i:I

.field public j:Lib/e;

.field public k:I

.field public l:I

.field public m:I


# direct methods
.method public constructor <init>(Ljava/lang/String;ILib/e;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/w$d;->h:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lhb/w$d;->i:I

    .line 7
    .line 8
    iput-object p3, p0, Lhb/w$d;->j:Lib/e;

    .line 9
    .line 10
    iput p4, p0, Lhb/w$d;->k:I

    .line 11
    .line 12
    iput p5, p0, Lhb/w$d;->l:I

    .line 13
    .line 14
    iput p6, p0, Lhb/w$d;->m:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public C(Lib/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lhb/w$d;->h:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lhb/w$d;->h:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lib/a;->o(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget v0, p0, Lhb/w$d;->i:I

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 17
    .line 18
    .line 19
    iget v0, p0, Lhb/w$d;->i:I

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lhb/w$d;->j:Lib/e;

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lhb/w$d;->j:Lib/e;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Lib/e;->m(Lib/a;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget v0, p0, Lhb/w$d;->k:I

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 41
    .line 42
    .line 43
    iget v0, p0, Lhb/w$d;->m:I

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public D()I
    .locals 1

    .line 1
    const/16 v0, 0xf

    .line 2
    .line 3
    return v0
.end method

.method public s(Lib/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lib/a;->e()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lhb/w$d;->i:I

    .line 6
    .line 7
    invoke-virtual {p1}, Lib/a;->e()I

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lib/a;->e()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lhb/w$d;->j:Lib/e;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    new-instance v0, Lhb/w$i;

    .line 21
    .line 22
    invoke-direct {v0}, Lhb/w$i;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lhb/w$d;->j:Lib/e;

    .line 26
    .line 27
    :cond_0
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 28
    .line 29
    iget-object v0, p0, Lhb/w$d;->j:Lib/e;

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Lib/e;->k(Lib/a;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p1}, Lib/a;->e()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iput v0, p0, Lhb/w$d;->l:I

    .line 39
    .line 40
    invoke-virtual {p1}, Lib/a;->e()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iput v0, p0, Lhb/w$d;->m:I

    .line 45
    .line 46
    invoke-virtual {p1}, Lib/a;->e()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    iput p1, p0, Lhb/w$d;->g:I

    .line 51
    .line 52
    return-void
.end method
