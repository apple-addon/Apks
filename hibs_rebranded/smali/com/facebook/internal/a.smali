.class public final synthetic Lcom/facebook/internal/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/activity/result/a;


# instance fields
.field public final synthetic a:Lcom/facebook/CallbackManager;

.field public final synthetic b:I

.field public final synthetic c:Lzc/l0$h;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/CallbackManager;ILzc/l0$h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/facebook/internal/a;->a:Lcom/facebook/CallbackManager;

    .line 5
    .line 6
    iput p2, p0, Lcom/facebook/internal/a;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/facebook/internal/a;->c:Lzc/l0$h;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/internal/a;->a:Lcom/facebook/CallbackManager;

    iget v1, p0, Lcom/facebook/internal/a;->b:I

    iget-object v2, p0, Lcom/facebook/internal/a;->c:Lzc/l0$h;

    check-cast p1, Landroid/util/Pair;

    invoke-static {v0, v1, v2, p1}, Lcom/facebook/internal/DialogPresenter;->a(Lcom/facebook/CallbackManager;ILzc/l0$h;Landroid/util/Pair;)V

    return-void
.end method
