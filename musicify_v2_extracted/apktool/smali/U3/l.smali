.class public final synthetic LU3/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LU3/n$g$a;


# instance fields
.field public final synthetic a:LU3/n$d;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LU3/n$d;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU3/l;->a:LU3/n$d;

    .line 5
    .line 6
    iput-object p2, p0, LU3/l;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LU3/l;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(ILz3/N;[I)LUf/l0;
    .locals 10

    .line 1
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 2
    .line 3
    new-instance v0, LUf/E$a;

    .line 4
    .line 5
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    move v5, v1

    .line 10
    :goto_0
    iget v1, p2, Lz3/N;->a:I

    .line 11
    .line 12
    if-ge v5, v1, :cond_0

    .line 13
    .line 14
    new-instance v2, LU3/n$f;

    .line 15
    .line 16
    aget v7, p3, v5

    .line 17
    .line 18
    iget-object v8, p0, LU3/l;->b:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v9, p0, LU3/l;->c:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v6, p0, LU3/l;->a:LU3/n$d;

    .line 23
    .line 24
    move v3, p1

    .line 25
    move-object v4, p2

    .line 26
    invoke-direct/range {v2 .. v9}, LU3/n$f;-><init>(ILz3/N;ILU3/n$d;ILjava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    add-int/lit8 v5, v5, 0x1

    .line 33
    .line 34
    move p1, v3

    .line 35
    move-object p2, v4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method
