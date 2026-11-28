.class public final LI2/q$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LT2/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/l<",
            "TT;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LI2/q;


# direct methods
.method public constructor <init>(LI2/q;LT2/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/l<",
            "TT;",
            "Ljava/io/InputStream;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/q$d;->b:LI2/q;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LI2/q$d;->a:LT2/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Class;)LI2/g;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "LI2/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/q$d;->b:LI2/q;

    .line 2
    .line 3
    invoke-static {v0}, LI2/q;->f(LI2/q;)LI2/q$e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v10, LI2/g;

    .line 8
    .line 9
    iget-object v3, p0, LI2/q$d;->a:LT2/l;

    .line 10
    .line 11
    iget-object v1, p0, LI2/q$d;->b:LI2/q;

    .line 12
    .line 13
    invoke-static {v1}, LI2/q;->b(LI2/q;)Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    iget-object v1, p0, LI2/q$d;->b:LI2/q;

    .line 18
    .line 19
    invoke-static {v1}, LI2/q;->c(LI2/q;)LI2/l;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    iget-object v1, p0, LI2/q$d;->b:LI2/q;

    .line 24
    .line 25
    invoke-static {v1}, LI2/q;->d(LI2/q;)Le3/m;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    iget-object v1, p0, LI2/q$d;->b:LI2/q;

    .line 30
    .line 31
    invoke-static {v1}, LI2/q;->e(LI2/q;)Le3/g;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    iget-object v1, p0, LI2/q$d;->b:LI2/q;

    .line 36
    .line 37
    invoke-static {v1}, LI2/q;->f(LI2/q;)LI2/q$e;

    .line 38
    .line 39
    .line 40
    move-result-object v9

    .line 41
    const/4 v4, 0x0

    .line 42
    move-object v1, v10

    .line 43
    move-object v2, p1

    .line 44
    invoke-direct/range {v1 .. v9}, LI2/g;-><init>(Ljava/lang/Class;LT2/l;LT2/l;Landroid/content/Context;LI2/l;Le3/m;Le3/g;LI2/q$e;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v10}, LI2/q$e;->a(LI2/h;)LI2/h;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, LI2/g;

    .line 52
    .line 53
    return-object p1
.end method

.method public b(Ljava/lang/Object;)LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "LI2/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LI2/q;->a(Ljava/lang/Object;)Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LI2/q$d;->a(Ljava/lang/Class;)LI2/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, LI2/g;

    .line 14
    .line 15
    return-object p1
.end method
