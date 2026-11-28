.class public Lhb/w$g;
.super Lib/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "g"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public c:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lib/e;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public k(Lib/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, Lib/a;->e()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1}, Lib/a;->e()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iput v1, p0, Lhb/w$g;->b:I

    .line 14
    .line 15
    invoke-virtual {p1}, Lib/a;->e()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 22
    .line 23
    invoke-virtual {p1}, Lib/a;->h()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lhb/w$g;->a:Ljava/lang/String;

    .line 28
    .line 29
    :cond_0
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 32
    .line 33
    invoke-virtual {p1}, Lib/a;->h()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lhb/w$g;->c:Ljava/lang/String;

    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public m(Lib/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lhb/w$g;->a:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lhb/w$g;->b:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lhb/w$g;->c:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lhb/w$g;->a:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lib/a;->o(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lhb/w$g;->c:Ljava/lang/String;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lib/a;->o(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method
