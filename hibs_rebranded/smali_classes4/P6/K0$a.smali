.class public LP6/K0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/K0;->A()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/K0;


# direct methods
.method public constructor <init>(LP6/K0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/K0$a;->a:LP6/K0;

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
    iget-object p1, p0, LP6/K0$a;->a:LP6/K0;

    .line 2
    .line 3
    invoke-static {p1}, LP6/K0;->l(LP6/K0;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    invoke-static {p1, v0}, LP6/K0;->m(LP6/K0;Z)Z

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LP6/K0$a;->a:LP6/K0;

    .line 13
    .line 14
    invoke-static {p1}, LP6/K0;->l(LP6/K0;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p1, v0}, LP6/K0;->X(Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
