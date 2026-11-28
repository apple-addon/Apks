.class public LB8/d;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "LB8/j;",
        ">;"
    }
.end annotation


# static fields
.field public static final d:S = 0x1s


# instance fields
.field public final b:[B

.field public final c:I


# direct methods
.method public constructor <init>([BI)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, LB8/d;->b:[B

    .line 6
    .line 7
    iput p2, p0, LB8/d;->c:I

    .line 8
    .line 9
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
    iget-object v0, p0, LB8/d;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LB8/d;->c:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, LB8/d;->h()LB8/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()LB8/j;
    .locals 1

    .line 1
    new-instance v0, LB8/j;

    .line 2
    .line 3
    invoke-direct {v0}, LB8/j;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
