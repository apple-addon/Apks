.class public Ld3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ld3/f<",
        "Landroid/graphics/Bitmap;",
        "LZ2/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ld3/e;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    new-instance v0, Ld3/e;

    invoke-direct {v0, p1}, Ld3/e;-><init>(Landroid/content/Context;)V

    invoke-direct {p0, v0}, Ld3/b;-><init>(Ld3/e;)V

    return-void
.end method

.method public constructor <init>(Ld3/e;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Ld3/b;->a:Ld3/e;

    return-void
.end method


# virtual methods
.method public a(LO2/l;)LO2/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/l<",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "LO2/l<",
            "LZ2/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld3/b;->a:Ld3/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ld3/e;->a(LO2/l;)LO2/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ld3/b;->a:Ld3/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld3/e;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
