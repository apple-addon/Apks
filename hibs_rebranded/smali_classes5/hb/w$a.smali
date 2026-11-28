.class public Lhb/w$a;
.super Lgb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public g:I

.field public h:Ljava/lang/String;

.field public i:Lhb/w$l;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lhb/w$l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/w$a;->h:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lhb/w$a;->i:Lhb/w$l;

    .line 7
    .line 8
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
    iget-object v0, p0, Lhb/w$a;->h:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lhb/w$a;->h:Ljava/lang/String;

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
    return-void
.end method

.method public D()I
    .locals 1

    .line 1
    const/16 v0, 0x1c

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
    iget-object v0, p0, Lhb/w$a;->i:Lhb/w$l;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lhb/w$l;

    .line 12
    .line 13
    invoke-direct {v0}, Lhb/w$l;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lhb/w$a;->i:Lhb/w$l;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lhb/w$a;->i:Lhb/w$l;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lhb/w$l;->k(Lib/a;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-virtual {p1}, Lib/a;->e()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iput p1, p0, Lhb/w$a;->g:I

    .line 28
    .line 29
    return-void
.end method
