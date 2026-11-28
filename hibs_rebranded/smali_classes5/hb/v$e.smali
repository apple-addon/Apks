.class public Lhb/v$e;
.super Lgb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public g:I

.field public h:Lgb/l$a;

.field public i:Lhb/t$k;


# direct methods
.method public constructor <init>(Lgb/l$a;Lhb/t$k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/v$e;->h:Lgb/l$a;

    .line 5
    .line 6
    iput-object p2, p0, Lhb/v$e;->i:Lhb/t$k;

    .line 7
    .line 8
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
    iget-object v0, p0, Lhb/v$e;->h:Lgb/l$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lgb/l$a;->m(Lib/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public D()I
    .locals 1

    .line 1
    const/16 v0, 0x21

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
    iget-object v0, p0, Lhb/v$e;->i:Lhb/t$k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lhb/t$k;->k(Lib/a;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lib/a;->e()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lhb/v$e;->g:I

    .line 11
    .line 12
    return-void
.end method
