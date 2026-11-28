.class public LP6/R1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/R1;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/R1;


# direct methods
.method public constructor <init>(LP6/R1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/R1$a;->a:LP6/R1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/R1$a;->a:LP6/R1;

    .line 2
    .line 3
    invoke-static {p1}, LP6/R1;->a(LP6/R1;)Landroid/webkit/WebView;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/webkit/WebView;->canGoBack()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, LP6/R1$a;->a:LP6/R1;

    .line 14
    .line 15
    invoke-static {p1}, LP6/R1;->a(LP6/R1;)Landroid/webkit/WebView;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Landroid/webkit/WebView;->goBack()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p1, p0, LP6/R1$a;->a:LP6/R1;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LP6/R1$a;->a:LP6/R1;

    .line 29
    .line 30
    invoke-static {p1}, LP6/R1;->b(LP6/R1;)LP6/R1$b;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iget-object p1, p0, LP6/R1$a;->a:LP6/R1;

    .line 37
    .line 38
    invoke-static {p1}, LP6/R1;->b(LP6/R1;)LP6/R1$b;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {p1}, LP6/R1$b;->onCancel()V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    return-void
.end method
