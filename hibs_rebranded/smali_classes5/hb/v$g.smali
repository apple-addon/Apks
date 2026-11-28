.class public Lhb/v$g;
.super Lgb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "g"
.end annotation


# instance fields
.field public g:I

.field public h:Lgb/l$a;

.field public i:I

.field public j:Lgb/l$b;

.field public k:Lgb/l$a;


# direct methods
.method public constructor <init>(Lgb/l$a;ILgb/l$b;Lgb/l$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/v$g;->h:Lgb/l$a;

    .line 5
    .line 6
    iput p2, p0, Lhb/v$g;->i:I

    .line 7
    .line 8
    iput-object p3, p0, Lhb/v$g;->j:Lgb/l$b;

    .line 9
    .line 10
    iput-object p4, p0, Lhb/v$g;->k:Lgb/l$a;

    .line 11
    .line 12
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
    iget-object v0, p0, Lhb/v$g;->h:Lgb/l$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lgb/l$a;->m(Lib/a;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lhb/v$g;->i:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lhb/v$g;->j:Lgb/l$b;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lgb/l$b;->m(Lib/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public D()I
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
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
    iget-object v0, p0, Lhb/v$g;->k:Lgb/l$a;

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
    iput p1, p0, Lhb/v$g;->g:I

    .line 11
    .line 12
    return-void
.end method
