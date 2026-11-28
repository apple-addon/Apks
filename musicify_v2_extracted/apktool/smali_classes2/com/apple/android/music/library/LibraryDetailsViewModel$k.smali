.class public final Lcom/apple/android/music/library/LibraryDetailsViewModel$k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryDetailsViewModel;->showCombinedResultForArtist(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/medialibrary/results/l;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

.field public final synthetic d:Lcom/apple/android/medialibrary/results/l;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;ZLcom/apple/android/music/library/LibraryDetailsViewModel$a;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$k;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$k;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$k;->c:Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$k;->d:Lcom/apple/android/medialibrary/results/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 8

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const-string v0, "artistVideosQueryResult"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$k;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$k;->d:Lcom/apple/android/medialibrary/results/l;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$k;->c:Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 33
    .line 34
    .line 35
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$k;->b:Z

    .line 36
    .line 37
    if-eqz p0, :cond_0

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getArtistWithNoContentLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    move-object p0, v2

    .line 50
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    move-object v0, v3

    .line 55
    iget-wide v3, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 56
    .line 57
    iget-object v5, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    .line 58
    .line 59
    iget v6, v1, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    .line 60
    .line 61
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    filled-new-array {p0}, [Lcom/apple/android/medialibrary/results/l;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$createDataSourceWithMultipleSubsections(Lcom/apple/android/music/library/LibraryDetailsViewModel;Ljava/lang/String;JLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_1
    move-object p0, v2

    .line 73
    move-object v0, v3

    .line 74
    invoke-static {}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    iget-wide v3, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 88
    .line 89
    iget-object v5, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    .line 90
    .line 91
    iget v6, v1, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    .line 92
    .line 93
    filled-new-array {p0, p1}, [Lcom/apple/android/medialibrary/results/l;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$createDataSourceWithMultipleSubsections(Lcom/apple/android/music/library/LibraryDetailsViewModel;Ljava/lang/String;JLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method
