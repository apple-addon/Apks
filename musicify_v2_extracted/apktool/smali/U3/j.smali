.class public final synthetic LU3/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LU3/n$g$a;


# instance fields
.field public final synthetic a:LU3/n;

.field public final synthetic b:LU3/n$d;

.field public final synthetic c:Z

.field public final synthetic d:[I


# direct methods
.method public synthetic constructor <init>(LU3/n;LU3/n$d;Z[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU3/j;->a:LU3/n;

    .line 5
    .line 6
    iput-object p2, p0, LU3/j;->b:LU3/n$d;

    .line 7
    .line 8
    iput-boolean p3, p0, LU3/j;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, LU3/j;->d:[I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(ILz3/N;[I)LUf/l0;
    .locals 10

    .line 1
    iget-object v0, p0, LU3/j;->a:LU3/n;

    .line 2
    .line 3
    new-instance v8, LU3/e;

    .line 4
    .line 5
    iget-object v5, p0, LU3/j;->b:LU3/n$d;

    .line 6
    .line 7
    invoke-direct {v8, v0, v5}, LU3/e;-><init>(LU3/n;LU3/n$d;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LU3/j;->d:[I

    .line 11
    .line 12
    aget v9, v0, p1

    .line 13
    .line 14
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 15
    .line 16
    new-instance v0, LUf/E$a;

    .line 17
    .line 18
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    move v4, v1

    .line 23
    :goto_0
    iget v1, p2, Lz3/N;->a:I

    .line 24
    .line 25
    if-ge v4, v1, :cond_0

    .line 26
    .line 27
    new-instance v1, LU3/n$a;

    .line 28
    .line 29
    aget v6, p3, v4

    .line 30
    .line 31
    iget-boolean v7, p0, LU3/j;->c:Z

    .line 32
    .line 33
    move v2, p1

    .line 34
    move-object v3, p2

    .line 35
    invoke-direct/range {v1 .. v9}, LU3/n$a;-><init>(ILz3/N;ILU3/n$d;IZLU3/e;I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    add-int/lit8 v4, v4, 0x1

    .line 42
    .line 43
    move p1, v2

    .line 44
    move-object p2, v3

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method
