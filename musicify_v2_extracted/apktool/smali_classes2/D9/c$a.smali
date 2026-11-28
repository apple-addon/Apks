.class public final LD9/c$a;
.super Lcom/google/android/material/snackbar/Snackbar$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LD9/c;->o()Lcom/google/android/material/snackbar/Snackbar$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LD9/c;


# direct methods
.method public constructor <init>(LD9/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD9/c$a;->a:LD9/c;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/android/material/snackbar/Snackbar$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Lcom/google/android/material/snackbar/BaseTransientBottomBar;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/material/snackbar/Snackbar;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LD9/c$a;->c(Lcom/google/android/material/snackbar/Snackbar;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic b(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/material/snackbar/Snackbar;

    .line 2
    .line 3
    return-void
.end method

.method public final c(Lcom/google/android/material/snackbar/Snackbar;I)V
    .locals 2

    .line 1
    iget-object p0, p0, LD9/c$a;->a:LD9/c;

    .line 2
    .line 3
    iget-boolean p1, p0, LD9/q;->d:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->h:Lcom/apple/android/music/model/BaseContentItem;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance p2, Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->g:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-direct {p2, p1, v0, v1, p0}, LE9/b;-><init>(IJLjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance p0, LP9/d;

    .line 27
    .line 28
    const/16 p1, 0x4c

    .line 29
    .line 30
    invoke-direct {p0, p1, p2}, LP9/d;-><init>(ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final d(Lcom/google/android/material/snackbar/Snackbar;)V
    .locals 0

    .line 1
    return-void
.end method
