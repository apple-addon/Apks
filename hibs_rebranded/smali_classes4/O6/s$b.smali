.class public LO6/s$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO6/s;->u(Landroid/view/View;Landroid/graphics/Bitmap;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/ImageView;

.field public final synthetic b:LO6/s;


# direct methods
.method public constructor <init>(LO6/s;Landroid/widget/ImageView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO6/s$b;->b:LO6/s;

    .line 2
    .line 3
    iput-object p2, p0, LO6/s$b;->a:Landroid/widget/ImageView;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;->getPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/nostra13/universalimageloader/core/download/b$a;->e:Lcom/nostra13/universalimageloader/core/download/b$a;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Lcom/nostra13/universalimageloader/core/download/b$a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v1, p0, LO6/s$b;->a:Landroid/widget/ImageView;

    .line 16
    .line 17
    invoke-static {}, LO6/s;->f()LS7/c;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, p1, v1, v2}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, LO6/s$b;->a:Landroid/widget/ImageView;

    .line 2
    .line 3
    const v0, 0x7f080304

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LO6/s$b;->a(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
