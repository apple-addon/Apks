.class public LX2/m;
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
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LX2/l;

.field public final b:LM2/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/e<",
            "Ljava/io/File;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LM2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/f<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LT2/h;


# direct methods
.method public constructor <init>(Lg3/b;Lg3/b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg3/b<",
            "Ljava/io/InputStream;",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Lg3/b<",
            "Landroid/os/ParcelFileDescriptor;",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Lg3/b;->c()LM2/f;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LX2/m;->c:LM2/f;

    .line 9
    .line 10
    new-instance v0, LT2/h;

    .line 11
    .line 12
    invoke-interface {p1}, Lg3/b;->a()LM2/b;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {p2}, Lg3/b;->a()LM2/b;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-direct {v0, v1, v2}, LT2/h;-><init>(LM2/b;LM2/b;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LX2/m;->d:LT2/h;

    .line 24
    .line 25
    invoke-interface {p1}, Lg3/b;->e()LM2/e;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, LX2/m;->b:LM2/e;

    .line 30
    .line 31
    new-instance v0, LX2/l;

    .line 32
    .line 33
    invoke-interface {p1}, Lg3/b;->d()LM2/e;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {p2}, Lg3/b;->d()LM2/e;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-direct {v0, p1, p2}, LX2/l;-><init>(LM2/e;LM2/e;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, LX2/m;->a:LX2/l;

    .line 45
    .line 46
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
    iget-object v0, p0, LX2/m;->d:LT2/h;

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
    iget-object v0, p0, LX2/m;->c:LM2/f;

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
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX2/m;->a:LX2/l;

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
    iget-object v0, p0, LX2/m;->b:LM2/e;

    .line 2
    .line 3
    return-object v0
.end method
