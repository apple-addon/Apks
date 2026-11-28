.class public LP6/l0$q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/l0;->B(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/l0;


# direct methods
.method public constructor <init>(LP6/l0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/l0$q;->a:LP6/l0;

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
    .locals 1

    .line 1
    iget-object p1, p0, LP6/l0$q;->a:LP6/l0;

    .line 2
    .line 3
    invoke-static {p1}, LP6/l0;->p(LP6/l0;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LP6/l0$q;->a:LP6/l0;

    .line 11
    .line 12
    invoke-static {p1}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1, v0}, LP6/l0;->m(LP6/l0;Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, LP6/l0$q;->a:LP6/l0;

    .line 20
    .line 21
    invoke-static {p1}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {p1, v0}, LP6/l0;->r(LP6/l0;Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
