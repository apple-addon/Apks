.class public LE6/c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE6/c;->m(Ljava/lang/String;Landroid/graphics/Bitmap;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LE6/c;


# direct methods
.method public constructor <init>(LE6/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE6/c$a;->a:LE6/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, LE6/c$a;->a:LE6/c;

    .line 2
    .line 3
    invoke-static {v0}, LE6/c;->a(LE6/c;)Landroid/graphics/Bitmap;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Lcom/auraudio/music/tools/BitmapTool;->createBitmapThumbnail(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, LE6/c;->b(LE6/c;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LE6/c$a;->a:LE6/c;

    .line 15
    .line 16
    new-instance v1, Lcom/umeng/socialize/media/UMImage;

    .line 17
    .line 18
    iget-object v2, p0, LE6/c$a;->a:LE6/c;

    .line 19
    .line 20
    invoke-static {v2}, LE6/c;->d(LE6/c;)Landroid/app/Activity;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-object v3, p0, LE6/c$a;->a:LE6/c;

    .line 25
    .line 26
    invoke-static {v3}, LE6/c;->a(LE6/c;)Landroid/graphics/Bitmap;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-direct {v1, v2, v3}, Lcom/umeng/socialize/media/UMImage;-><init>(Landroid/content/Context;Landroid/graphics/Bitmap;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1}, LE6/c;->c(LE6/c;Lcom/umeng/socialize/media/UMImage;)Lcom/umeng/socialize/media/UMImage;

    .line 34
    .line 35
    .line 36
    return-void
.end method
