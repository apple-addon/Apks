.class public final Lcom/apple/android/music/library/LibraryDetailsViewModel$n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleAlbumSubsectionQueryResult(Lzh/m;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/e;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

.field public final synthetic b:Lcom/apple/android/music/library/LibraryDetailsViewModel$a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$n;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$n;->b:Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$n;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$n;->b:Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 6
    .line 7
    invoke-static {v0, p1, p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$onAlbumSubSectionQueryResult(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
