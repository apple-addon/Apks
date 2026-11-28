.class public final Lcom/apple/android/music/library/LibraryPrimaryViewModel$a;
.super Lcom/apple/android/music/model/CommonHeaderCollectionItem;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getLibrarySectionItem(Lcom/apple/android/music/library/model/LibrarySections;)Lcom/apple/android/music/model/CommonHeaderCollectionItem;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/model/LibrarySections;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lcom/apple/android/music/library/model/LibrarySections;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$a;->a:Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->setInLibrary(Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final getPosition()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$a;->a:Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
