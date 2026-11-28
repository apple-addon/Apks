.class public Lt8/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le8/d;


# instance fields
.field public a:I

.field public b:LD8/c$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt8/x;->b:LD8/c$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LD8/c;->a(Ld8/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Ld8/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public e(Ld8/d;)V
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
    invoke-virtual {p1, v0}, Ld8/d;->a(Le8/a;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lt8/x;->a:I

    .line 11
    .line 12
    new-instance v0, LD8/c$a;

    .line 13
    .line 14
    invoke-direct {v0}, LD8/c$a;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lt8/x;->b:LD8/c$a;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, LD8/c;->e(Ld8/d;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public g()LD8/c$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lt8/x;->b:LD8/c$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()I
    .locals 1

    .line 1
    iget v0, p0, Lt8/x;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public i(LD8/c$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt8/x;->b:LD8/c$a;

    .line 2
    .line 3
    return-void
.end method

.method public j(I)V
    .locals 0

    .line 1
    iput p1, p0, Lt8/x;->a:I

    .line 2
    .line 3
    return-void
.end method
