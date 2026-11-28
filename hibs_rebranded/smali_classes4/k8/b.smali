.class public Lk8/b;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "Lk8/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final d:S = 0x24s


# instance fields
.field public final b:[B

.field public final c:LD8/a;


# direct methods
.method public constructor <init>([BLD8/a;)V
    .locals 1

    .line 1
    const/16 v0, 0x24

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lk8/b;->b:[B

    .line 7
    .line 8
    iput-object p2, p0, Lk8/b;->c:LD8/a;

    .line 9
    .line 10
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
    iget-object v0, p0, Lk8/b;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lk8/b;->c:LD8/a;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/e;->t(Le8/c;)Le8/c;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk8/b;->h()Lk8/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lk8/c;
    .locals 1

    .line 1
    new-instance v0, Lk8/c;

    .line 2
    .line 3
    invoke-direct {v0}, Lk8/c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
