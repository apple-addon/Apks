.class public LP6/l0$n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/l0;->W(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/A;

.field public final synthetic b:LP6/l0;


# direct methods
.method public constructor <init>(LP6/l0;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/l0$n;->b:LP6/l0;

    .line 2
    .line 3
    iput-object p2, p0, LP6/l0$n;->a:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, LP6/l0$n;->b:LP6/l0;

    .line 2
    .line 3
    invoke-static {p1}, LP6/l0;->k(LP6/l0;)LP6/Q0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, LP6/l0$n;->b:LP6/l0;

    .line 10
    .line 11
    invoke-static {}, LP6/Q0;->a()LP6/Q0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, v0}, LP6/l0;->l(LP6/l0;LP6/Q0;)LP6/Q0;

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object p1, p0, LP6/l0$n;->b:LP6/l0;

    .line 19
    .line 20
    invoke-static {p1}, LP6/l0;->k(LP6/l0;)LP6/Q0;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, LP6/Q0;->b()LP6/Q0$a;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-interface {p1}, LP6/Q0$a;->resetMixerSettings()V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, LP6/l0$n;->a:LP6/A;

    .line 32
    .line 33
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 34
    .line 35
    .line 36
    return-void
.end method
