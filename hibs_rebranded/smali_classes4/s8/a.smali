.class public Ls8/a;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "Lg8/d;",
        ">;"
    }
.end annotation


# static fields
.field public static final c:S = 0x1s


# instance fields
.field public final b:[B


# direct methods
.method public constructor <init>([B)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Ls8/a;->b:[B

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
    iget-object v0, p0, Ls8/a;->b:[B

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
    invoke-virtual {p0}, Ls8/a;->h()Lg8/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lg8/d;
    .locals 1

    .line 1
    new-instance v0, Lg8/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lg8/d;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
