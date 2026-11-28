.class public LP6/N0$b$a;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/N0$b;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/webkit/WebView;

.field public final synthetic b:LP6/N0$b;


# direct methods
.method public constructor <init>(LP6/N0$b;Landroid/webkit/WebView;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/N0$b$a;->b:LP6/N0$b;

    .line 2
    .line 3
    iput-object p2, p0, LP6/N0$b$a;->a:Landroid/webkit/WebView;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/N0$b$a;->a:Landroid/webkit/WebView;

    .line 2
    .line 3
    new-instance v1, LP6/N0$b$a$a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LP6/N0$b$a$a;-><init>(LP6/N0$b$a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP6/N0$b$a;->b:LP6/N0$b;

    .line 12
    .line 13
    iget-object v0, v0, LP6/N0$b;->a:LP6/N0;

    .line 14
    .line 15
    invoke-static {v0}, LP6/N0;->j(LP6/N0;)Ljava/util/Timer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, LP6/N0$b$a;->b:LP6/N0$b;

    .line 23
    .line 24
    iget-object v0, v0, LP6/N0$b;->a:LP6/N0;

    .line 25
    .line 26
    invoke-static {v0}, LP6/N0;->j(LP6/N0;)Ljava/util/Timer;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Ljava/util/Timer;->purge()I

    .line 31
    .line 32
    .line 33
    return-void
.end method
