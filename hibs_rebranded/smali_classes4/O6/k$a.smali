.class public LO6/k$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters3/m$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO6/k;->u()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LO6/k;


# direct methods
.method public constructor <init>(LO6/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO6/k$a;->a:LO6/k;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(ILjava/lang/String;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LO6/k$a;->a:LO6/k;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3}, LO6/k;->j(LO6/k;ILjava/lang/String;Z)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, LO6/k$a;->a:LO6/k;

    .line 7
    .line 8
    invoke-static {p2}, LO6/k;->k(LO6/k;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, LE4/g;

    .line 17
    .line 18
    if-eqz p3, :cond_0

    .line 19
    .line 20
    const-string p2, "1"

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-string p2, "0"

    .line 24
    .line 25
    :goto_0
    invoke-virtual {p1, p2}, LE4/g;->k(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LO6/k$a;->a:LO6/k;

    .line 29
    .line 30
    invoke-static {p1}, LO6/k;->l(LO6/k;)Lcom/auraudio/music/ui/adapters3/m;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object p2, p0, LO6/k$a;->a:LO6/k;

    .line 35
    .line 36
    invoke-static {p2}, LO6/k;->k(LO6/k;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/adapters3/m;->o(Ljava/util/List;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public b(ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, LO6/k$a;->a:LO6/k;

    .line 2
    .line 3
    invoke-static {p1, p2, p3}, LO6/k;->n(LO6/k;Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO6/k$a;->a:LO6/k;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3}, LO6/k;->m(LO6/k;ILjava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
