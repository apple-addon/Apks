.class public Lc3/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg3/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lg3/b<",
        "LT2/g;",
        "Lc3/a;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LM2/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/e<",
            "Ljava/io/File;",
            "Lc3/a;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LM2/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/e<",
            "LT2/g;",
            "Lc3/a;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LM2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/f<",
            "Lc3/a;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LM2/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/b<",
            "LT2/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lg3/b;Lg3/b;LP2/c;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg3/b<",
            "LT2/g;",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Lg3/b<",
            "Ljava/io/InputStream;",
            "Lb3/b;",
            ">;",
            "LP2/c;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lc3/c;

    .line 5
    .line 6
    invoke-interface {p1}, Lg3/b;->d()LM2/e;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {p2}, Lg3/b;->d()LM2/e;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v0, v1, v2, p3}, Lc3/c;-><init>(LM2/e;LM2/e;LP2/c;)V

    .line 15
    .line 16
    .line 17
    new-instance p3, La3/c;

    .line 18
    .line 19
    new-instance v1, Lc3/e;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Lc3/e;-><init>(LM2/e;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p3, v1}, La3/c;-><init>(LM2/e;)V

    .line 25
    .line 26
    .line 27
    iput-object p3, p0, Lc3/g;->a:LM2/e;

    .line 28
    .line 29
    iput-object v0, p0, Lc3/g;->b:LM2/e;

    .line 30
    .line 31
    new-instance p3, Lc3/d;

    .line 32
    .line 33
    invoke-interface {p1}, Lg3/b;->c()LM2/f;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {p2}, Lg3/b;->c()LM2/f;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-direct {p3, v0, p2}, Lc3/d;-><init>(LM2/f;LM2/f;)V

    .line 42
    .line 43
    .line 44
    iput-object p3, p0, Lc3/g;->c:LM2/f;

    .line 45
    .line 46
    invoke-interface {p1}, Lg3/b;->a()LM2/b;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, Lc3/g;->d:LM2/b;

    .line 51
    .line 52
    return-void
.end method


# virtual methods
.method public a()LM2/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LM2/b<",
            "LT2/g;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc3/g;->d:LM2/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()LM2/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LM2/f<",
            "Lc3/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc3/g;->c:LM2/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LM2/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LM2/e<",
            "LT2/g;",
            "Lc3/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc3/g;->b:LM2/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()LM2/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LM2/e<",
            "Ljava/io/File;",
            "Lc3/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc3/g;->a:LM2/e;

    .line 2
    .line 3
    return-object v0
.end method
