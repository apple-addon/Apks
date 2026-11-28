.class public final LG7/c;
.super Landroid/webkit/WebChromeClient;
.source "MusicApp"


# instance fields
.field public final synthetic a:LG7/e;


# direct methods
.method public constructor <init>(LG7/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG7/c;->a:LG7/e;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/webkit/WebChromeClient;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onConsoleMessage(Landroid/webkit/ConsoleMessage;)Z
    .locals 1

    .line 1
    iget-object p0, p0, LG7/c;->a:LG7/e;

    .line 2
    .line 3
    iget-object v0, p0, LG7/e;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/webkit/ConsoleMessage;->message()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/webkit/ConsoleMessage;->lineNumber()I

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/webkit/ConsoleMessage;->sourceId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, LG7/e;->b:Landroid/webkit/WebChromeClient;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroid/webkit/WebChromeClient;->onConsoleMessage(Landroid/webkit/ConsoleMessage;)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 p0, 0x1

    .line 22
    return p0
.end method
