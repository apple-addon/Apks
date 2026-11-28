.class public LX2/o;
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
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LX2/p;

.field public final b:LX2/c;

.field public final c:LT2/o;

.field public final d:La3/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La3/c<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LP2/c;LM2/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LT2/o;

    .line 5
    .line 6
    invoke-direct {v0}, LT2/o;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LX2/o;->c:LT2/o;

    .line 10
    .line 11
    new-instance v0, LX2/p;

    .line 12
    .line 13
    invoke-direct {v0, p1, p2}, LX2/p;-><init>(LP2/c;LM2/a;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LX2/o;->a:LX2/p;

    .line 17
    .line 18
    new-instance p1, LX2/c;

    .line 19
    .line 20
    invoke-direct {p1}, LX2/c;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LX2/o;->b:LX2/c;

    .line 24
    .line 25
    new-instance p1, La3/c;

    .line 26
    .line 27
    invoke-direct {p1, v0}, La3/c;-><init>(LM2/e;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LX2/o;->d:La3/c;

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
    iget-object v0, p0, LX2/o;->c:LT2/o;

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
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX2/o;->b:LX2/c;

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
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX2/o;->a:LX2/p;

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
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX2/o;->d:La3/c;

    .line 2
    .line 3
    return-object v0
.end method
