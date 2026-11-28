.class public Lhb/w$e;
.super Lgb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public g:I

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;

.field public j:I

.field public k:Lib/e;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ILib/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/w$e;->h:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lhb/w$e;->i:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lhb/w$e;->j:I

    .line 9
    .line 10
    iput-object p4, p0, Lhb/w$e;->k:Lib/e;

    .line 11
    .line 12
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
    iget-object v0, p0, Lhb/w$e;->h:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lhb/w$e;->h:Ljava/lang/String;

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
    iget-object v0, p0, Lhb/w$e;->i:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lib/a;->o(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget v0, p0, Lhb/w$e;->j:I

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public D()I
    .locals 1

    .line 1
    const/16 v0, 0x10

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
    invoke-virtual {p1}, Lib/a;->e()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lhb/w$e;->k:Lib/e;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Lhb/w$f;

    .line 15
    .line 16
    invoke-direct {v0}, Lhb/w$f;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lhb/w$e;->k:Lib/e;

    .line 20
    .line 21
    :cond_0
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 22
    .line 23
    iget-object v0, p0, Lhb/w$e;->k:Lib/e;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Lib/e;->k(Lib/a;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-virtual {p1}, Lib/a;->e()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput p1, p0, Lhb/w$e;->g:I

    .line 33
    .line 34
    return-void
.end method
