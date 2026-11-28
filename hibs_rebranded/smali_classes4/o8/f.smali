.class public Lo8/f;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "Lo8/g;",
        ">;"
    }
.end annotation


# static fields
.field public static e:S = 0xcs


# instance fields
.field public final b:[B

.field public final c:I

.field public final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>([BII)V
    .locals 1

    .line 1
    sget-short v0, Lo8/f;->e:S

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lo8/f;->b:[B

    .line 7
    .line 8
    iput p2, p0, Lo8/f;->c:I

    .line 9
    .line 10
    iput p3, p0, Lo8/f;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public b(Ld8/e;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lo8/f;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lo8/f;->c:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lp8/a;

    .line 12
    .line 13
    invoke-direct {v0}, Lp8/a;-><init>()V

    .line 14
    .line 15
    .line 16
    iget v1, p0, Lo8/f;->d:I

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lp8/a;->h(I)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    new-array v1, v1, [B

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lp8/a;->i([B)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ld8/e;->t(Le8/c;)Le8/c;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo8/f;->h()Lo8/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lo8/g;
    .locals 1

    .line 1
    new-instance v0, Lo8/g;

    .line 2
    .line 3
    invoke-direct {v0}, Lo8/g;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
