.class public final Lz0/x0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<N:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lz0/c<",
        "TN;>;"
    }
.end annotation


# instance fields
.field public final a:Lz0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/c<",
            "TN;>;"
        }
    .end annotation
.end field

.field public final b:I

.field public c:I


# direct methods
.method public constructor <init>(Lz0/c;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/c<",
            "TN;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/x0;->a:Lz0/c;

    .line 5
    .line 6
    iput p2, p0, Lz0/x0;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Loi/p;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/x0;->a:Lz0/c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lz0/c;->a(Ljava/lang/Object;Loi/p;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TN;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz0/x0;->a:Lz0/c;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/c;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final c(III)V
    .locals 1

    .line 1
    iget v0, p0, Lz0/x0;->c:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lz0/x0;->b:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    add-int/2addr p1, v0

    .line 10
    add-int/2addr p2, v0

    .line 11
    iget-object p0, p0, Lz0/x0;->a:Lz0/c;

    .line 12
    .line 13
    invoke-interface {p0, p1, p2, p3}, Lz0/c;->c(III)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final d(II)V
    .locals 1

    .line 1
    iget v0, p0, Lz0/x0;->c:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lz0/x0;->b:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    add-int/2addr p1, v0

    .line 10
    iget-object p0, p0, Lz0/x0;->a:Lz0/c;

    .line 11
    .line 12
    invoke-interface {p0, p1, p2}, Lz0/c;->d(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final e(ILjava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITN;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lz0/x0;->c:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lz0/x0;->b:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    add-int/2addr p1, v0

    .line 10
    iget-object p0, p0, Lz0/x0;->a:Lz0/c;

    .line 11
    .line 12
    invoke-interface {p0, p1, p2}, Lz0/c;->e(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final i(ILjava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITN;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lz0/x0;->c:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lz0/x0;->b:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    add-int/2addr p1, v0

    .line 10
    iget-object p0, p0, Lz0/x0;->a:Lz0/c;

    .line 11
    .line 12
    invoke-interface {p0, p1, p2}, Lz0/c;->i(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final j(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TN;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lz0/x0;->c:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lz0/x0;->c:I

    .line 6
    .line 7
    iget-object p0, p0, Lz0/x0;->a:Lz0/c;

    .line 8
    .line 9
    invoke-interface {p0, p1}, Lz0/c;->j(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final k()V
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/x0;->a:Lz0/c;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/c;->k()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final l()V
    .locals 1

    .line 1
    iget v0, p0, Lz0/x0;->c:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    if-nez v0, :cond_1

    .line 9
    .line 10
    const-string v0, "OffsetApplier up called with no corresponding down"

    .line 11
    .line 12
    invoke-static {v0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget v0, p0, Lz0/x0;->c:I

    .line 16
    .line 17
    add-int/lit8 v0, v0, -0x1

    .line 18
    .line 19
    iput v0, p0, Lz0/x0;->c:I

    .line 20
    .line 21
    iget-object p0, p0, Lz0/x0;->a:Lz0/c;

    .line 22
    .line 23
    invoke-interface {p0}, Lz0/c;->l()V

    .line 24
    .line 25
    .line 26
    return-void
.end method
