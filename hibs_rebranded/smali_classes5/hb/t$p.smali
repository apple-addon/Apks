.class public Lhb/t$p;
.super Lib/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "p"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:I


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
    .locals 1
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
    invoke-virtual {p1}, Lib/a;->f()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, Lhb/t$p;->a:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lib/a;->e()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lhb/t$p;->b:I

    .line 16
    .line 17
    invoke-virtual {p1}, Lib/a;->e()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput p1, p0, Lhb/t$p;->c:I

    .line 22
    .line 23
    return-void
.end method

.method public m(Lib/a;)V
    .locals 1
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
    iget v0, p0, Lhb/t$p;->a:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lhb/t$p;->b:I

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 13
    .line 14
    .line 15
    iget v0, p0, Lhb/t$p;->c:I

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
