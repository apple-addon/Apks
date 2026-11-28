.class public LM6/l2$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/l2;->X1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/l2;


# direct methods
.method public constructor <init>(LM6/l2;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/l2$b;->a:LM6/l2;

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
    iget-object p1, p0, LM6/l2$b;->a:LM6/l2;

    .line 2
    .line 3
    invoke-static {p1}, LM6/l2;->H1(LM6/l2;)Lt5/W;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lt5/W;->onClickPlayRandomButton()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
