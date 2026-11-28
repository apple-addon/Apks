.class public Lt8/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le8/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt8/w$b;
    }
.end annotation


# instance fields
.field public a:Lt8/w$b;


# direct methods
.method public varargs constructor <init>([LD8/a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lt8/w$b;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p1, v1}, Lt8/w$b;-><init>([LD8/a;Lt8/w$a;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lt8/w;->a:Lt8/w$b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public b(Ld8/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Le8/a;->d:Le8/a;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lt8/w;->a:Lt8/w$b;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ld8/e;->u()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v0}, Lf8/a;->h()[Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, [LD8/a;

    .line 23
    .line 24
    array-length v0, v0

    .line 25
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ld8/e;->v()V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method

.method public d(Ld8/e;)V
    .locals 0

    .line 1
    return-void
.end method

.method public f(Ld8/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt8/w;->a:Lt8/w$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ld8/e;->t(Le8/c;)Le8/c;

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public g()[LD8/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lt8/w;->a:Lt8/w$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lf8/a;->h()[Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, [LD8/a;

    .line 12
    .line 13
    :goto_0
    return-object v0
.end method
