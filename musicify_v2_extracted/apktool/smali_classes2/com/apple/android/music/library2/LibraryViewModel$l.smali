.class public final Lcom/apple/android/music/library2/LibraryViewModel$l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library2/LibraryViewModel;->recreateMediaLibraryInstance$app_fuseRelease(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/g;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/LibraryViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/LibraryViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel$l;->a:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 2
    .line 3
    const-string v0, "svMediaError"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {}, Lja/J;->h()Z

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel$l;->a:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 22
    .line 23
    invoke-static {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->access$createInstance(Lcom/apple/android/music/library2/LibraryViewModel;)Lzh/m;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method
