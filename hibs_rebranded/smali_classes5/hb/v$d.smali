.class public Lhb/v$d;
.super Lgb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public g:I

.field public h:Lgb/l$a;

.field public i:I

.field public j:I

.field public k:Lhb/v$j;

.field public l:I


# direct methods
.method public constructor <init>(Lgb/l$a;IILhb/v$j;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/v$d;->h:Lgb/l$a;

    .line 5
    .line 6
    iput p2, p0, Lhb/v$d;->i:I

    .line 7
    .line 8
    iput p3, p0, Lhb/v$d;->j:I

    .line 9
    .line 10
    iput-object p4, p0, Lhb/v$d;->k:Lhb/v$j;

    .line 11
    .line 12
    iput p5, p0, Lhb/v$d;->l:I

    .line 13
    .line 14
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
    iget-object v0, p0, Lhb/v$d;->h:Lgb/l$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lgb/l$a;->m(Lib/a;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lhb/v$d;->i:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lhb/v$d;->j:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 14
    .line 15
    .line 16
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
    iput v0, p0, Lhb/v$d;->i:I

    .line 6
    .line 7
    invoke-virtual {p1}, Lib/a;->e()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lhb/v$d;->k:Lhb/v$j;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Lhb/v$j;

    .line 18
    .line 19
    invoke-direct {v0}, Lhb/v$j;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lhb/v$d;->k:Lhb/v$j;

    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lhb/v$d;->k:Lhb/v$j;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lhb/v$j;->k(Lib/a;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-virtual {p1}, Lib/a;->e()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iput v0, p0, Lhb/v$d;->l:I

    .line 34
    .line 35
    invoke-virtual {p1}, Lib/a;->e()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iput p1, p0, Lhb/v$d;->g:I

    .line 40
    .line 41
    return-void
.end method
