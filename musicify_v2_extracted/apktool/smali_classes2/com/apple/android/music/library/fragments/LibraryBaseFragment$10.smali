.class Lcom/apple/android/music/library/fragments/LibraryBaseFragment$10;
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
        "Ljava/lang/Integer;",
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
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryBaseFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$10;->val$button:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Integer;)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$10;->val$button:Lcom/apple/android/music/common/views/CustomTextButton;

    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$b;

    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$10;->this$0:Lcom/apple/android/music/library/fragments/LibraryBaseFragment;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v1, p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$b;-><init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$10;->onChanged(Ljava/lang/Integer;)V

    return-void
.end method
