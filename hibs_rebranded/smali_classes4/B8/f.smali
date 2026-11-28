.class public LB8/f;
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
.field public static final e:S = 0x10s


# instance fields
.field public final b:[B

.field public final c:LD8/d$b;

.field public final d:I


# direct methods
.method public constructor <init>([BLD8/d$b;I)V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LB8/f;->b:[B

    .line 7
    .line 8
    iput-object p2, p0, LB8/f;->c:LD8/d$b;

    .line 9
    .line 10
    iput p3, p0, LB8/f;->d:I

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
    iget-object v0, p0, LB8/f;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LB8/f;->c:LD8/d$b;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/e;->t(Le8/c;)Le8/c;

    .line 9
    .line 10
    .line 11
    sget-object v0, Le8/a;->d:Le8/a;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 14
    .line 15
    .line 16
    iget v0, p0, LB8/f;->d:I

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, LB8/f;->h()Lg8/d;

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
