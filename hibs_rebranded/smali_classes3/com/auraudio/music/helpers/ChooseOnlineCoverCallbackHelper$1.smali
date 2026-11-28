.class Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->updateDatasImpl()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh3/f<",
        "Ljava/io/InputStream;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$1;->this$0:Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onException(Ljava/lang/Exception;Ljava/io/InputStream;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Exception;",
            "Ljava/io/InputStream;",
            "Lcom/bumptech/glide/request/target/m<",
            "Landroid/graphics/Bitmap;",
            ">;Z)Z"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public bridge synthetic onException(Ljava/lang/Exception;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0

    .line 2
    check-cast p2, Ljava/io/InputStream;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$1;->onException(Ljava/lang/Exception;Ljava/io/InputStream;Lcom/bumptech/glide/request/target/m;Z)Z

    move-result p1

    return p1
.end method

.method public onResourceReady(Landroid/graphics/Bitmap;Ljava/io/InputStream;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "Ljava/io/InputStream;",
            "Lcom/bumptech/glide/request/target/m<",
            "Landroid/graphics/Bitmap;",
            ">;ZZ)Z"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0

    .line 2
    check-cast p1, Landroid/graphics/Bitmap;

    check-cast p2, Ljava/io/InputStream;

    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$1;->onResourceReady(Landroid/graphics/Bitmap;Ljava/io/InputStream;Lcom/bumptech/glide/request/target/m;ZZ)Z

    move-result p1

    return p1
.end method
