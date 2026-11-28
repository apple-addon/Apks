.class public Lcom/auraudio/xqrcode/ui/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll7/b$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/xqrcode/ui/a;->onActivityResult(IILandroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/xqrcode/ui/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/xqrcode/ui/a;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/xqrcode/ui/a$b;->b:Lcom/auraudio/xqrcode/ui/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/xqrcode/ui/a$b;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onAnalyzeFailed()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/xqrcode/a;->p()Lcom/auraudio/xqrcode/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/xqrcode/a;->p()Lcom/auraudio/xqrcode/a$a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/xqrcode/ui/a$b;->a:Ljava/lang/String;

    .line 12
    .line 13
    new-instance v2, Ljava/lang/Exception;

    .line 14
    .line 15
    const-string v3, "failed"

    .line 16
    .line 17
    invoke-direct {v2, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v0, v1, v2}, Lcom/auraudio/xqrcode/a$a;->onDecodeFailed(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public onAnalyzeSuccess(Landroid/graphics/Bitmap;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/xqrcode/a;->p()Lcom/auraudio/xqrcode/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/xqrcode/a;->p()Lcom/auraudio/xqrcode/a$a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a$b;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-interface {p1, v0, p2}, Lcom/auraudio/xqrcode/a$a;->onDecoded(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
