.class public final Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->e(LDh/e;)V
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
.field public final synthetic a:Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LD9/d;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;Ljava/lang/String;LD9/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$b;->a:Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$b;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$b;->c:LD9/d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/util/Map;

    .line 2
    .line 3
    const-string v0, "response"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$b;->b:Ljava/lang/String;

    .line 9
    .line 10
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    instance-of v0, p1, Lcom/apple/android/music/model/Playlist;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    check-cast p1, Lcom/apple/android/music/model/Playlist;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$b;->a:Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;

    .line 23
    .line 24
    iput-object p1, v0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$b;->c:LD9/d;

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->p(LD9/d;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
