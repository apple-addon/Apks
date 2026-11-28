.class public final synthetic Lׅ/j4;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic В:Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/j4;->В:Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .locals 0

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/j4;->В:Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->D:Lcom/maxmpz/widget/base/EditText;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/widget/EditText;->selectAll()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    sget-object p1, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->L:Lׅ/у;

    .line 14
    .line 15
    return-void
.end method
