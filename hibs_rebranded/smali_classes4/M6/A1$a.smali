.class public LM6/A1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/A1;->initUI(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/A1;


# direct methods
.method public constructor <init>(LM6/A1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/A1$a;->a:LM6/A1;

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
    iget-object p1, p0, LM6/A1$a;->a:LM6/A1;

    .line 2
    .line 3
    invoke-static {p1}, LM6/A1;->t1(LM6/A1;)Lt5/I;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object v0, Lt5/I$a;->b:Lt5/I$a;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lt5/I;->A1(Lt5/I$a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
