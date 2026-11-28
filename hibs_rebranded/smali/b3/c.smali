.class public Lb3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg3/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lg3/b<",
        "Ljava/io/InputStream;",
        "Lb3/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lb3/i;

.field public final b:Lb3/j;

.field public final c:LT2/o;

.field public final d:La3/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La3/c<",
            "Lb3/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;LP2/c;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lb3/i;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, Lb3/i;-><init>(Landroid/content/Context;LP2/c;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lb3/c;->a:Lb3/i;

    .line 10
    .line 11
    new-instance p1, La3/c;

    .line 12
    .line 13
    invoke-direct {p1, v0}, La3/c;-><init>(LM2/e;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lb3/c;->d:La3/c;

    .line 17
    .line 18
    new-instance p1, Lb3/j;

    .line 19
    .line 20
    invoke-direct {p1, p2}, Lb3/j;-><init>(LP2/c;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lb3/c;->b:Lb3/j;

    .line 24
    .line 25
    new-instance p1, LT2/o;

    .line 26
    .line 27
    invoke-direct {p1}, LT2/o;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lb3/c;->c:LT2/o;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public a()LM2/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LM2/b<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb3/c;->c:LT2/o;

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
            "Lb3/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb3/c;->b:Lb3/j;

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
            "Ljava/io/InputStream;",
            "Lb3/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb3/c;->a:Lb3/i;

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
            "Lb3/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb3/c;->d:La3/c;

    .line 2
    .line 3
    return-object v0
.end method
