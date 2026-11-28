.class public Lu7/I$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/C;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu7/I;->N0(Lu7/C;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu7/C<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lu7/C;

.field public final synthetic b:Lu7/I;


# direct methods
.method public constructor <init>(Lu7/I;Lu7/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu7/I$a;->b:Lu7/I;

    .line 2
    .line 3
    iput-object p2, p0, Lu7/I$a;->a:Lu7/C;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Exception;",
            "TT;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lu7/I$a;->b:Lu7/I;

    .line 6
    .line 7
    iget-object v1, v1, Lu7/I;->k:Landroid/os/Handler;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lu7/I$a;->a:Lu7/C;

    .line 16
    .line 17
    invoke-interface {v0, p1, p2}, Lu7/C;->c(Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Lu7/I$a;->b:Lu7/I;

    .line 22
    .line 23
    iget-object v0, v0, Lu7/I;->k:Landroid/os/Handler;

    .line 24
    .line 25
    new-instance v1, Lu7/I$a$a;

    .line 26
    .line 27
    invoke-direct {v1, p0, p1, p2}, Lu7/I$a$a;-><init>(Lu7/I$a;Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 31
    .line 32
    .line 33
    return-void
.end method
