.class public LZ6/e$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/e;->e(Landroid/hardware/usb/UsbDevice;LZ6/e$d;)Lja/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/r<",
        "LZ6/p;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LZ6/e;


# direct methods
.method public constructor <init>(LZ6/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/e$b;->a:LZ6/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LZ6/p;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    return p1
.end method

.method public bridge synthetic test(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, LZ6/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ6/e$b;->a(LZ6/p;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
