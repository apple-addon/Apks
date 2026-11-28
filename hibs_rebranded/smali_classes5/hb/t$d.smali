.class public Lhb/t$d;
.super Lgb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public g:I

.field public h:Lgb/l$a;

.field public i:Lhb/t$k;

.field public j:Lhb/t$j;

.field public k:Lhb/t$m;

.field public l:S

.field public m:I


# direct methods
.method public constructor <init>(Lgb/l$a;Lhb/t$k;Lhb/t$j;Lhb/t$m;SI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/t$d;->h:Lgb/l$a;

    .line 5
    .line 6
    iput-object p2, p0, Lhb/t$d;->i:Lhb/t$k;

    .line 7
    .line 8
    iput-object p3, p0, Lhb/t$d;->j:Lhb/t$j;

    .line 9
    .line 10
    iput-object p4, p0, Lhb/t$d;->k:Lhb/t$m;

    .line 11
    .line 12
    iput-short p5, p0, Lhb/t$d;->l:S

    .line 13
    .line 14
    iput p6, p0, Lhb/t$d;->m:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public C(Lib/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lhb/t$d;->h:Lgb/l$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lgb/l$a;->m(Lib/a;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lhb/t$d;->i:Lhb/t$k;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lhb/t$k;->m(Lib/a;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lhb/t$d;->k:Lhb/t$m;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lhb/t$m;->m(Lib/a;)V

    .line 14
    .line 15
    .line 16
    iget-short v0, p0, Lhb/t$d;->l:S

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 19
    .line 20
    .line 21
    iget v0, p0, Lhb/t$d;->m:I

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 24
    .line 25
    .line 26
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
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lhb/t$d;->j:Lhb/t$j;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lhb/t$j;

    .line 12
    .line 13
    invoke-direct {v0}, Lhb/t$j;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lhb/t$d;->j:Lhb/t$j;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lhb/t$d;->j:Lhb/t$j;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lhb/t$j;->k(Lib/a;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, Lhb/t$d;->k:Lhb/t$m;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Lhb/t$m;->k(Lib/a;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Lib/a;->e()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iput v0, p0, Lhb/t$d;->m:I

    .line 33
    .line 34
    invoke-virtual {p1}, Lib/a;->e()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iput p1, p0, Lhb/t$d;->g:I

    .line 39
    .line 40
    return-void
.end method
