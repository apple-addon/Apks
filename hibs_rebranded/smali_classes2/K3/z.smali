.class public LK3/z;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK3/z$a;
    }
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public final b:Lv3/L$a;

.field public c:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "LK3/z$a;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lv3/N;


# direct methods
.method public constructor <init>(Lv3/L$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/z;->b:Lv3/L$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LK3/z$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LK3/z;->c:Ljava/util/LinkedList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/LinkedList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LK3/z;->c:Ljava/util/LinkedList;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LK3/z;->c:Ljava/util/LinkedList;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public b(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/z;->d:Lv3/N;

    .line 2
    .line 3
    iget-object v1, p0, LK3/z;->b:Lv3/L$a;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lv3/N;->b(Lv3/L$a;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, LK3/z;->a:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v0, p0, LK3/z;->b:Lv3/L$a;

    .line 11
    .line 12
    iget-object v0, v0, Lv3/L$a;->c:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object v1, p0, LK3/z;->c:Ljava/util/LinkedList;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x0

    .line 23
    iput-object v2, p0, LK3/z;->c:Ljava/util/LinkedList;

    .line 24
    .line 25
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, LK3/z$a;

    .line 36
    .line 37
    invoke-virtual {v2, v0, p1}, LK3/z$a;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
.end method

.method public c()Lv3/L$a;
    .locals 1

    .line 1
    iget-object v0, p0, LK3/z;->b:Lv3/L$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Lv3/N;
    .locals 1

    .line 1
    iget-object v0, p0, LK3/z;->d:Lv3/N;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Z
    .locals 1

    .line 1
    iget-object v0, p0, LK3/z;->c:Ljava/util/LinkedList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public f()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "LK3/z$a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/z;->c:Ljava/util/LinkedList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public g()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LK3/z;->d:Lv3/N;

    .line 2
    .line 3
    iget-object v1, p0, LK3/z;->b:Lv3/L$a;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lv3/N;->a(Lv3/L$a;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, LK3/z;->a:Ljava/lang/Object;

    .line 10
    .line 11
    return-object v0
.end method

.method public h(Lv3/N;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK3/z;->d:Lv3/N;

    .line 2
    .line 3
    return-void
.end method

.method public i(LG3/g;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LK3/z;->b:Lv3/L$a;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
