.class Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$14;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

.field final synthetic val$errorPageButton:Lcom/apple/android/music/common/views/CustomTextButton;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;Lcom/apple/android/music/common/views/CustomTextButton;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$14;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$14;->val$errorPageButton:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Boolean;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$14;->val$errorPageButton:Lcom/apple/android/music/common/views/CustomTextButton;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const/16 p1, 0x8

    :goto_0
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$14;->onChanged(Ljava/lang/Boolean;)V

    return-void
.end method
