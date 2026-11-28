.class public abstract Landroidx/paging/h;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/h$a;,
        Landroidx/paging/h$b;,
        Landroidx/paging/h$c;,
        Landroidx/paging/h$d;,
        Landroidx/paging/h$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Landroidx/paging/h$d;

.field public final b:LT4/A;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT4/A<",
            "Landroidx/paging/h$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/h$d;)V
    .locals 2

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Landroidx/paging/h;->a:Landroidx/paging/h$d;

    .line 10
    .line 11
    new-instance p1, LT4/A;

    .line 12
    .line 13
    new-instance v0, Landroidx/paging/h$g;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Landroidx/paging/h$g;-><init>(Landroidx/paging/h;)V

    .line 16
    .line 17
    .line 18
    sget-object v1, Landroidx/paging/h$f;->a:Landroidx/paging/h$f;

    .line 19
    .line 20
    invoke-direct {p1, v1, v0}, LT4/A;-><init>(Loi/l;Landroidx/paging/h$g;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Landroidx/paging/h;->b:LT4/A;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public a(Landroidx/paging/u$a;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/paging/h;->b:LT4/A;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LT4/A;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public abstract b(Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TValue;)TKey;"
        }
    .end annotation
.end method

.method public c()V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/paging/h;->b:LT4/A;

    .line 2
    .line 3
    invoke-virtual {p0}, LT4/A;->a()Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d()Z
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/paging/h;->b:LT4/A;

    .line 2
    .line 3
    iget-boolean p0, p0, LT4/A;->e:Z

    .line 4
    .line 5
    return p0
.end method

.method public abstract e(Landroidx/paging/h$e;Lgi/c;)Ljava/lang/Object;
.end method

.method public f(Landroidx/paging/v;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/paging/h;->b:LT4/A;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LT4/A;->c(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
