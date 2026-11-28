.class public final Lcom/apple/android/music/library/fragments/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ljava/lang/Boolean;",
        "Lkotlin/Unit;",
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
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/y;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    sget p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->w0:I

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/y;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->v1()V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
