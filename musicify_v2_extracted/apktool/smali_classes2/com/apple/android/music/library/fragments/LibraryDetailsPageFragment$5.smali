.class Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;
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


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$5;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Boolean;)V
    .locals 0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$5;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    invoke-virtual {p1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->N1()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$5;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->N1()Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->j0:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result p1

    if-eqz p1, :cond_2

    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->j0:Landroid/view/View;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    return-void

    .line 7
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$5;->this$0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    sget p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->w0:I

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->j0:Landroid/view/View;

    if-eqz p0, :cond_2

    const/16 p1, 0x8

    .line 9
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    :cond_2
    :goto_0
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$5;->onChanged(Ljava/lang/Boolean;)V

    return-void
.end method
