.class public LI2/c;
.super LI2/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<ModelType:",
        "Ljava/lang/Object;",
        ">",
        "LI2/b<",
        "TModelType;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final O:LT2/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/l<",
            "TModelType;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field

.field public final Q:LT2/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/l<",
            "TModelType;",
            "Landroid/os/ParcelFileDescriptor;",
            ">;"
        }
    .end annotation
.end field

.field public final T:LI2/l;

.field public final X:LI2/q$e;


# direct methods
.method public constructor <init>(LI2/h;LT2/l;LT2/l;LI2/q$e;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/h<",
            "TModelType;***>;",
            "LT2/l<",
            "TModelType;",
            "Ljava/io/InputStream;",
            ">;",
            "LT2/l<",
            "TModelType;",
            "Landroid/os/ParcelFileDescriptor;",
            ">;",
            "LI2/q$e;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p1, LI2/h;->c:LI2/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-class v2, Landroid/graphics/Bitmap;

    .line 5
    .line 6
    invoke-static {v0, p2, p3, v2, v1}, LI2/c;->M0(LI2/l;LT2/l;LT2/l;Ljava/lang/Class;Ld3/f;)Lg3/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0, v0, v2, p1}, LI2/b;-><init>(Lg3/f;Ljava/lang/Class;LI2/h;)V

    .line 11
    .line 12
    .line 13
    iput-object p2, p0, LI2/c;->O:LT2/l;

    .line 14
    .line 15
    iput-object p3, p0, LI2/c;->Q:LT2/l;

    .line 16
    .line 17
    iget-object p1, p1, LI2/h;->c:LI2/l;

    .line 18
    .line 19
    iput-object p1, p0, LI2/c;->T:LI2/l;

    .line 20
    .line 21
    iput-object p4, p0, LI2/c;->X:LI2/q$e;

    .line 22
    .line 23
    return-void
.end method

.method public static M0(LI2/l;LT2/l;LT2/l;Ljava/lang/Class;Ld3/f;)Lg3/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "LI2/l;",
            "LT2/l<",
            "TA;",
            "Ljava/io/InputStream;",
            ">;",
            "LT2/l<",
            "TA;",
            "Landroid/os/ParcelFileDescriptor;",
            ">;",
            "Ljava/lang/Class<",
            "TR;>;",
            "Ld3/f<",
            "Landroid/graphics/Bitmap;",
            "TR;>;)",
            "Lg3/e<",
            "TA;",
            "LT2/g;",
            "Landroid/graphics/Bitmap;",
            "TR;>;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    const-class v0, Landroid/graphics/Bitmap;

    .line 8
    .line 9
    if-nez p4, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0, v0, p3}, LI2/l;->i(Ljava/lang/Class;Ljava/lang/Class;)Ld3/f;

    .line 12
    .line 13
    .line 14
    move-result-object p4

    .line 15
    :cond_1
    const-class p3, LT2/g;

    .line 16
    .line 17
    invoke-virtual {p0, p3, v0}, LI2/l;->a(Ljava/lang/Class;Ljava/lang/Class;)Lg3/b;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    new-instance p3, LT2/f;

    .line 22
    .line 23
    invoke-direct {p3, p1, p2}, LT2/f;-><init>(LT2/l;LT2/l;)V

    .line 24
    .line 25
    .line 26
    new-instance p1, Lg3/e;

    .line 27
    .line 28
    invoke-direct {p1, p3, p4, p0}, Lg3/e;-><init>(LT2/l;Ld3/f;Lg3/b;)V

    .line 29
    .line 30
    .line 31
    return-object p1
.end method


# virtual methods
.method public N0()LI2/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/b<",
            "TModelType;[B>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ld3/a;

    .line 2
    .line 3
    invoke-direct {v0}, Ld3/a;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, [B

    .line 7
    .line 8
    invoke-virtual {p0, v0, v1}, LI2/c;->P0(Ld3/f;Ljava/lang/Class;)LI2/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public O0(Landroid/graphics/Bitmap$CompressFormat;I)LI2/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap$CompressFormat;",
            "I)",
            "LI2/b<",
            "TModelType;[B>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ld3/a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Ld3/a;-><init>(Landroid/graphics/Bitmap$CompressFormat;I)V

    .line 4
    .line 5
    .line 6
    const-class p1, [B

    .line 7
    .line 8
    invoke-virtual {p0, v0, p1}, LI2/c;->P0(Ld3/f;Ljava/lang/Class;)LI2/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public P0(Ld3/f;Ljava/lang/Class;)LI2/b;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ld3/f<",
            "Landroid/graphics/Bitmap;",
            "TR;>;",
            "Ljava/lang/Class<",
            "TR;>;)",
            "LI2/b<",
            "TModelType;TR;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/c;->X:LI2/q$e;

    .line 2
    .line 3
    new-instance v1, LI2/b;

    .line 4
    .line 5
    iget-object v2, p0, LI2/c;->T:LI2/l;

    .line 6
    .line 7
    iget-object v3, p0, LI2/c;->O:LT2/l;

    .line 8
    .line 9
    iget-object v4, p0, LI2/c;->Q:LT2/l;

    .line 10
    .line 11
    invoke-static {v2, v3, v4, p2, p1}, LI2/c;->M0(LI2/l;LT2/l;LT2/l;Ljava/lang/Class;Ld3/f;)Lg3/e;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {v1, p1, p2, p0}, LI2/b;-><init>(Lg3/f;Ljava/lang/Class;LI2/h;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, LI2/q$e;->a(LI2/h;)LI2/h;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, LI2/b;

    .line 23
    .line 24
    return-object p1
.end method
