.class public Lb3/f$b;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb3/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/bumptech/glide/request/target/j<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/os/Handler;

.field public final b:I

.field public final c:J

.field public d:Landroid/graphics/Bitmap;


# direct methods
.method public constructor <init>(Landroid/os/Handler;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb3/f$b;->a:Landroid/os/Handler;

    .line 5
    .line 6
    iput p2, p0, Lb3/f$b;->b:I

    .line 7
    .line 8
    iput-wide p3, p0, Lb3/f$b;->c:J

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lb3/f$b;)I
    .locals 0

    .line 1
    iget p0, p0, Lb3/f$b;->b:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public b()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lb3/f$b;->d:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "Li3/c<",
            "-",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 2
    iput-object p1, p0, Lb3/f$b;->d:Landroid/graphics/Bitmap;

    .line 3
    iget-object p1, p0, Lb3/f$b;->a:Landroid/os/Handler;

    const/4 p2, 0x1

    invoke-virtual {p1, p2, p0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    .line 4
    iget-object p2, p0, Lb3/f$b;->a:Landroid/os/Handler;

    iget-wide v0, p0, Lb3/f$b;->c:J

    invoke-virtual {p2, p1, v0, v1}, Landroid/os/Handler;->sendMessageAtTime(Landroid/os/Message;J)Z

    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lb3/f$b;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
