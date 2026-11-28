.class Lcom/apple/android/music/library/fragments/LibraryBaseFragment$9;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryBaseFragment;

.field final synthetic val$button:Lcom/apple/android/music/common/views/CustomTextButton;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;Lcom/apple/android/music/common/views/CustomTextButton;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$9;->this$0:Lcom/apple/android/music/library/fragments/LibraryBaseFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$9;->val$button:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$9;->onChanged(Ljava/lang/String;)V

    return-void
.end method

.method public onChanged(Ljava/lang/String;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$9;->val$button:Lcom/apple/android/music/common/views/CustomTextButton;

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method
