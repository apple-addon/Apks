.class public LP6/N0$b$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/N0$b$a;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/N0$b$a;


# direct methods
.method public constructor <init>(LP6/N0$b$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/N0$b$a$a;->a:LP6/N0$b$a;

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
    .locals 2

    .line 1
    iget-object v0, p0, LP6/N0$b$a$a;->a:LP6/N0$b$a;

    .line 2
    .line 3
    iget-object v0, v0, LP6/N0$b$a;->b:LP6/N0$b;

    .line 4
    .line 5
    iget-object v0, v0, LP6/N0$b;->a:LP6/N0;

    .line 6
    .line 7
    invoke-static {v0}, LP6/N0;->l(LP6/N0;)Landroid/webkit/WebView;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/webkit/WebView;->getProgress()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/16 v1, 0x64

    .line 16
    .line 17
    if-ge v0, v1, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, LP6/N0$b$a$a;->a:LP6/N0$b$a;

    .line 20
    .line 21
    iget-object v0, v0, LP6/N0$b$a;->b:LP6/N0$b;

    .line 22
    .line 23
    iget-object v0, v0, LP6/N0$b;->a:LP6/N0;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-static {v0, v1}, LP6/N0;->g(LP6/N0;Z)Z

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LP6/N0$b$a$a;->a:LP6/N0$b$a;

    .line 30
    .line 31
    iget-object v0, v0, LP6/N0$b$a;->b:LP6/N0$b;

    .line 32
    .line 33
    iget-object v0, v0, LP6/N0$b;->a:LP6/N0;

    .line 34
    .line 35
    invoke-static {v0}, LP6/N0;->m(LP6/N0;)Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const v1, 0x7f13035e

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, LP6/N0$b$a$a;->a:LP6/N0$b$a;

    .line 51
    .line 52
    iget-object v1, v1, LP6/N0$b$a;->b:LP6/N0$b;

    .line 53
    .line 54
    iget-object v1, v1, LP6/N0$b;->a:LP6/N0;

    .line 55
    .line 56
    invoke-static {v1}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-eqz v1, :cond_0

    .line 61
    .line 62
    iget-object v1, p0, LP6/N0$b$a$a;->a:LP6/N0$b$a;

    .line 63
    .line 64
    iget-object v1, v1, LP6/N0$b$a;->b:LP6/N0$b;

    .line 65
    .line 66
    iget-object v1, v1, LP6/N0$b;->a:LP6/N0;

    .line 67
    .line 68
    invoke-virtual {v1}, Landroid/app/Dialog;->isShowing()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_0

    .line 73
    .line 74
    iget-object v1, p0, LP6/N0$b$a$a;->a:LP6/N0$b$a;

    .line 75
    .line 76
    iget-object v1, v1, LP6/N0$b$a;->b:LP6/N0$b;

    .line 77
    .line 78
    iget-object v1, v1, LP6/N0$b;->a:LP6/N0;

    .line 79
    .line 80
    invoke-static {v1}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {v1, v0}, LP6/N0$a;->onException(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, LP6/N0$b$a$a;->a:LP6/N0$b$a;

    .line 88
    .line 89
    iget-object v0, v0, LP6/N0$b$a;->b:LP6/N0$b;

    .line 90
    .line 91
    iget-object v0, v0, LP6/N0$b;->a:LP6/N0;

    .line 92
    .line 93
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 94
    .line 95
    .line 96
    :cond_0
    return-void
.end method
