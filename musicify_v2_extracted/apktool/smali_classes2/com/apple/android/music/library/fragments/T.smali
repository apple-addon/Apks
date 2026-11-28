.class public final Lcom/apple/android/music/library/fragments/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Lcom/apple/android/music/ui/modal/O0;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/T;->a:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/ui/modal/O0;

    .line 2
    .line 3
    const-string v0, "submenuActions"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x1

    .line 10
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/T;->a:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 11
    .line 12
    invoke-static {p0, v0, v1, v0}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    sget v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 16
    .line 17
    invoke-virtual {p0, p1}, LYb/f;->showModalBottomSheet(Lcom/apple/android/music/ui/modal/O0;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method
