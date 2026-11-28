.class public LX2/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg3/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lg3/b<",
        "Landroid/os/ParcelFileDescriptor;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LM2/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/e<",
            "Ljava/io/File;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LX2/h;

.field public final c:LX2/c;

.field public final d:LM2/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/b<",
            "Landroid/os/ParcelFileDescriptor;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LP2/c;LM2/a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, La3/c;

    .line 5
    .line 6
    new-instance v1, LX2/p;

    .line 7
    .line 8
    invoke-direct {v1, p1, p2}, LX2/p;-><init>(LP2/c;LM2/a;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, v1}, La3/c;-><init>(LM2/e;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LX2/g;->a:LM2/e;

    .line 15
    .line 16
    new-instance v0, LX2/h;

    .line 17
    .line 18
    invoke-direct {v0, p1, p2}, LX2/h;-><init>(LP2/c;LM2/a;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LX2/g;->b:LX2/h;

    .line 22
    .line 23
    new-instance p1, LX2/c;

    .line 24
    .line 25
    invoke-direct {p1}, LX2/c;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, LX2/g;->c:LX2/c;

    .line 29
    .line 30
    invoke-static {}, LW2/b;->b()LM2/b;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, LX2/g;->d:LM2/b;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public a()LM2/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LM2/b<",
            "Landroid/os/ParcelFileDescriptor;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX2/g;->d:LM2/b;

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
    iget-object v0, p0, LX2/g;->c:LX2/c;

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
            "Landroid/os/ParcelFileDescriptor;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX2/g;->b:LX2/h;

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
    iget-object v0, p0, LX2/g;->a:LM2/e;

    .line 2
    .line 3
    return-object v0
.end method
