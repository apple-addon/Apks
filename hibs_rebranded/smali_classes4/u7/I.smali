.class public Lu7/I;
.super Lu7/Y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lu7/Y<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public k:Landroid/os/Handler;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lu7/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :cond_0
    new-instance v1, Landroid/os/Handler;

    .line 15
    .line 16
    invoke-direct {v1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lu7/I;->k:Landroid/os/Handler;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public N0(Lu7/C;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/C<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lu7/I$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lu7/I$a;-><init>(Lu7/I;Lu7/C;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, v0}, Lu7/Y;->N0(Lu7/C;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
