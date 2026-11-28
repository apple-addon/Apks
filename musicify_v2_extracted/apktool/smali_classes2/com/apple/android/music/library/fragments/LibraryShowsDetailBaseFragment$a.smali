.class public final Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;
.super Landroidx/fragment/app/L;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final g:I

.field public final synthetic h:Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;Landroidx/fragment/app/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;->h:Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/fragment/app/L;-><init>(Landroidx/fragment/app/G;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x2

    .line 7
    iput p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;->g:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final c()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;->g:I

    .line 2
    .line 3
    return p0
.end method

.method public final e(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;->h:Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const p1, 0x7f140a0b

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    const p1, 0x7f140704

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
