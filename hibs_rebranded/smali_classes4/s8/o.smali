.class public Ls8/o;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "Ls8/p;",
        ">;"
    }
.end annotation


# static fields
.field public static final c:S = 0x27s


# instance fields
.field public final b:[B


# direct methods
.method public constructor <init>([B)V
    .locals 1

    .line 1
    const/16 v0, 0x27

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ls8/o;->b:[B

    .line 7
    .line 8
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
    iget-object v0, p0, Ls8/o;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls8/o;->h()Ls8/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Ls8/p;
    .locals 1

    .line 1
    new-instance v0, Ls8/p;

    .line 2
    .line 3
    invoke-direct {v0}, Ls8/p;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
