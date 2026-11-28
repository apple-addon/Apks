.class public Lhb/t$h;
.super Lgb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation


# instance fields
.field public g:I

.field public h:Lgb/l$a;

.field public i:S

.field public j:Lib/e;


# direct methods
.method public constructor <init>(Lgb/l$a;SLib/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/t$h;->h:Lgb/l$a;

    .line 5
    .line 6
    iput-short p2, p0, Lhb/t$h;->i:S

    .line 7
    .line 8
    iput-object p3, p0, Lhb/t$h;->j:Lib/e;

    .line 9
    .line 10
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
    iget-object v0, p0, Lhb/t$h;->h:Lgb/l$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lgb/l$a;->m(Lib/a;)V

    .line 4
    .line 5
    .line 6
    iget-short v0, p0, Lhb/t$h;->i:S

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public D()I
    .locals 1

    .line 1
    const/16 v0, 0x2e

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
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lib/a;->f()I

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lhb/t$h;->j:Lib/e;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lib/e;->k(Lib/a;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p1}, Lib/a;->e()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iput p1, p0, Lhb/t$h;->g:I

    .line 20
    .line 21
    return-void
.end method
