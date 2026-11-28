.class public Lcom/auraudio/xqrcode/ui/CaptureActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll7/b$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/xqrcode/ui/CaptureActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/xqrcode/ui/CaptureActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/xqrcode/ui/CaptureActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/xqrcode/ui/CaptureActivity$c;->a:Lcom/auraudio/xqrcode/ui/CaptureActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAnalyzeFailed()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/CaptureActivity$c;->a:Lcom/auraudio/xqrcode/ui/CaptureActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/xqrcode/ui/CaptureActivity;->H2()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAnalyzeSuccess(Landroid/graphics/Bitmap;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/CaptureActivity$c;->a:Lcom/auraudio/xqrcode/ui/CaptureActivity;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/xqrcode/ui/CaptureActivity;->I2(Landroid/graphics/Bitmap;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
