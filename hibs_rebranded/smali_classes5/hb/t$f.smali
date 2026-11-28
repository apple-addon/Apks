.class public Lhb/t$f;
.super Lgb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation


# instance fields
.field public g:I

.field public h:Ljava/lang/String;

.field public i:Lhb/t$e;

.field public j:I

.field public k:Lgb/l$a;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lhb/t$e;ILgb/l$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/t$f;->h:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lhb/t$f;->i:Lhb/t$e;

    .line 7
    .line 8
    iput p3, p0, Lhb/t$f;->j:I

    .line 9
    .line 10
    iput-object p4, p0, Lhb/t$f;->k:Lgb/l$a;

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
    iget-object v0, p0, Lhb/t$f;->h:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lhb/t$f;->h:Ljava/lang/String;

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
    iget-object v0, p0, Lhb/t$f;->i:Lhb/t$e;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lhb/t$e;->m(Lib/a;)V

    .line 17
    .line 18
    .line 19
    iget v0, p0, Lhb/t$f;->j:I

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
    const/16 v0, 0x2c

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
    iget-object v0, p0, Lhb/t$f;->k:Lgb/l$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lgb/l$a;->k(Lib/a;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lib/a;->e()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lhb/t$f;->g:I

    .line 11
    .line 12
    return-void
.end method
