.class public LM6/K0$n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/K0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "n"
.end annotation


# instance fields
.field public final synthetic a:LM6/K0;


# direct methods
.method public constructor <init>(LM6/K0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/K0$n;->a:LM6/K0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/K0$n;->a:LM6/K0;

    .line 2
    .line 3
    invoke-static {p1}, LM6/K0;->O1(LM6/K0;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, LM6/K0$n;->a:LM6/K0;

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-static {p1, p2}, LM6/K0;->P1(LM6/K0;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
