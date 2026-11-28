.class public final Lcom/apple/android/music/search/a;
.super LA5/b;
.source "MusicApp"


# instance fields
.field public final l:Landroidx/fragment/app/o;

.field public final m:Z

.field public final n:I

.field public final o:I

.field public final p:I


# direct methods
.method public constructor <init>(Landroidx/fragment/app/o;ZIII)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LA5/b;-><init>(Landroidx/fragment/app/o;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/a;->l:Landroidx/fragment/app/o;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/search/a;->m:Z

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/search/a;->n:I

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/search/a;->o:I

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/search/a;->p:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 0

    .line 1
    const/4 p0, 0x2

    .line 2
    return p0
.end method

.method public final e(I)J
    .locals 0

    .line 1
    int-to-long p0, p1

    .line 2
    return-wide p0
.end method

.method public final y(I)Landroidx/fragment/app/o;
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "intent_key_library_add_music"

    .line 7
    .line 8
    iget-boolean v2, p0, Lcom/apple/android/music/search/a;->m:Z

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 11
    .line 12
    .line 13
    const-string v1, "intent_key_playlist_edit_ongoing"

    .line 14
    .line 15
    iget v2, p0, Lcom/apple/android/music/search/a;->n:I

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 18
    .line 19
    .line 20
    const-string v1, "intent_key_playlist_track_count"

    .line 21
    .line 22
    iget v2, p0, Lcom/apple/android/music/search/a;->o:I

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    const-string v1, "intent_key_fragments_to_pop"

    .line 28
    .line 29
    iget v2, p0, Lcom/apple/android/music/search/a;->p:I

    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/search/a;->l:Landroidx/fragment/app/o;

    .line 35
    .line 36
    invoke-static {p0, v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->f(Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    .line 37
    .line 38
    .line 39
    if-nez p1, :cond_0

    .line 40
    .line 41
    new-instance p0, Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 42
    .line 43
    invoke-direct {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;-><init>()V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    new-instance p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 48
    .line 49
    invoke-direct {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;-><init>()V

    .line 50
    .line 51
    .line 52
    :goto_0
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 53
    .line 54
    .line 55
    return-object p0
.end method
