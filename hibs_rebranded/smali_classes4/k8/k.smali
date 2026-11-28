.class public abstract Lk8/k;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk8/k$a;,
        Lk8/k$c;,
        Lk8/k$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Le8/d;",
        ">",
        "Lg8/f<",
        "Lk8/l<",
        "TT;>;>;"
    }
.end annotation


# static fields
.field public static final c:S = 0x7s


# instance fields
.field public final b:[B


# direct methods
.method public constructor <init>([B)V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lk8/k;->b:[B

    .line 6
    .line 7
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
    iget-object v0, p0, Lk8/k;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lk8/k;->i()Ll8/n;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ll8/n;->a()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public h()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lk8/k;->b:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract i()Ll8/n;
.end method
