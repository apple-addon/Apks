.class public final Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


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
        "Loi/p<",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$j;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    sub-int/2addr p2, p1

    .line 14
    if-lez p2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    if-gez p2, :cond_2

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$j;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 20
    .line 21
    iget-boolean p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->q0:Z

    .line 22
    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    iget-boolean p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->r0:Z

    .line 26
    .line 27
    if-nez p1, :cond_2

    .line 28
    .line 29
    sget p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->w0:I

    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_1

    .line 38
    .line 39
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isComposerDetailPage()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->j:Landroid/widget/RelativeLayout;

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->j:Landroid/widget/RelativeLayout;

    .line 56
    .line 57
    const/4 p1, 0x0

    .line 58
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 59
    .line 60
    .line 61
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 62
    return-object p0
.end method
