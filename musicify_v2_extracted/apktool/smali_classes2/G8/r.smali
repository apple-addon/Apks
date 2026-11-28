.class public final synthetic LG8/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LC3/w$a;
.implements LJ4/a3$g;
.implements LC3/o;
.implements Lh/b;
.implements LPg/a$a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LJ3/b$a;LI3/e;)V
    .locals 0

    .line 1
    const/4 p1, 0x2

    iput p1, p0, LG8/r;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LG8/r;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LG8/r;->a:I

    iput-object p1, p0, LG8/r;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget v0, p0, LG8/r;->a:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LG8/r;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 9
    .line 10
    check-cast p1, Ljava/lang/Throwable;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->j(Lcom/apple/android/music/library/LibraryBaseViewModel;Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :sswitch_0
    check-cast p1, LJ4/n4;

    .line 17
    .line 18
    iget-object p0, p0, LG8/r;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lz3/E;

    .line 21
    .line 22
    invoke-virtual {p1, p0}, LJ4/n4;->b(Lz3/E;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :sswitch_1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 27
    .line 28
    const-string v0, "it"

    .line 29
    .line 30
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, LG8/r;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, LG8/x;

    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 48
    .line 49
    .line 50
    instance-of v0, p1, Lcom/apple/android/medialibrary/results/d;

    .line 51
    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    check-cast p1, Lcom/apple/android/medialibrary/results/d;

    .line 55
    .line 56
    iget-object v0, p1, Lcom/apple/android/medialibrary/results/d;->f:Lcom/apple/android/music/model/CollectionItemView;

    .line 57
    .line 58
    instance-of v1, v0, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 59
    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    iget-object v1, p1, Lcom/apple/android/medialibrary/results/d;->g:Lcom/apple/android/medialibrary/results/l;

    .line 63
    .line 64
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    const/4 v3, 0x0

    .line 69
    :goto_0
    if-ge v3, v2, :cond_1

    .line 70
    .line 71
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    if-eqz v4, :cond_0

    .line 76
    .line 77
    check-cast v4, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 78
    .line 79
    invoke-virtual {p0, v4}, LG8/x;->w(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 80
    .line 81
    .line 82
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    check-cast v0, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/d;->release()V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    const-string v1, "removeDownloadableArtist ERROR invalid collection EntityType "

    .line 103
    .line 104
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p0, p1}, LG8/x;->k(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_3
    const-string p1, "removeDownloadableArtist ERROR invalid collection results type"

    .line 119
    .line 120
    invoke-virtual {p0, p1}, LG8/x;->k(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_4
    const-string p1, "removeDownloadableArtist ERROR writeDatabase is not open"

    .line 125
    .line 126
    invoke-virtual {p0, p1}, LG8/x;->k(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    :goto_1
    return-void

    .line 130
    nop

    .line 131
    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_1
        0x5 -> :sswitch_0
    .end sparse-switch
.end method

.method public c(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    const-string v0, "granted"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LG8/r;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->updateUserPrivacyPreference(ZZ)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public d(LPg/b;)V
    .locals 4

    .line 1
    iget-object p0, p0, LG8/r;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lrg/a;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const-string v0, "FirebaseCrashlytics"

    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, LPg/b;->get()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lmg/a;

    .line 19
    .line 20
    new-instance v0, LB5/c;

    .line 21
    .line 22
    const/4 v2, 0x5

    .line 23
    invoke-direct {v0, p1, v2}, LB5/c;-><init>(Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    new-instance v2, LB1/e;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v3, "clx"

    .line 32
    .line 33
    invoke-interface {p1, v3, v2}, Lmg/a;->b(Ljava/lang/String;LB1/e;)LG4/L;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    if-nez v3, :cond_0

    .line 38
    .line 39
    const-string v3, "FirebaseCrashlytics"

    .line 40
    .line 41
    invoke-static {v3, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 42
    .line 43
    .line 44
    const-string v3, "crash"

    .line 45
    .line 46
    invoke-interface {p1, v3, v2}, Lmg/a;->b(Ljava/lang/String;LB1/e;)LG4/L;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    :cond_0
    if-eqz v3, :cond_2

    .line 51
    .line 52
    const-string p1, "FirebaseCrashlytics"

    .line 53
    .line 54
    invoke-static {p1, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 55
    .line 56
    .line 57
    new-instance p1, Ltg/d;

    .line 58
    .line 59
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 60
    .line 61
    .line 62
    new-instance v1, Ltg/c;

    .line 63
    .line 64
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 65
    .line 66
    invoke-direct {v1, v0}, Ltg/c;-><init>(LB5/c;)V

    .line 67
    .line 68
    .line 69
    monitor-enter p0

    .line 70
    :try_start_0
    iget-object v0, p0, Lrg/a;->c:Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-eqz v3, :cond_1

    .line 81
    .line 82
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    check-cast v3, Lug/a;

    .line 87
    .line 88
    invoke-virtual {p1, v3}, Ltg/d;->a(Lug/a;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :catchall_0
    move-exception p1

    .line 93
    goto :goto_1

    .line 94
    :cond_1
    iput-object p1, v2, LB1/e;->b:Ljava/lang/Object;

    .line 95
    .line 96
    iput-object v1, v2, LB1/e;->a:Ljava/lang/Object;

    .line 97
    .line 98
    iput-object p1, p0, Lrg/a;->b:Lug/b;

    .line 99
    .line 100
    iput-object v1, p0, Lrg/a;->a:Ltg/a;

    .line 101
    .line 102
    monitor-exit p0

    .line 103
    return-void

    .line 104
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    throw p1

    .line 106
    :cond_2
    return-void
.end method

.method public f(LJ4/q2$e;)V
    .locals 0

    .line 1
    iget-object p0, p0, LG8/r;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/a3;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    iget-object p1, p0, LJ4/G2;->t:LJ4/n4;

    .line 8
    .line 9
    iget-boolean p0, p0, LJ4/G2;->p:Z

    .line 10
    .line 11
    invoke-static {p1, p0}, LC3/d0;->X(Lz3/F;Z)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, LC3/d0;->E(Lz3/F;)Z

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    invoke-virtual {p1, p0}, LJ4/n4;->h(I)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1}, LJ4/n4;->pause()V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LG8/r;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz3/F$c;

    .line 7
    .line 8
    iget-object p0, p0, LG8/r;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/m4;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/m4;->F:Lz3/Q;

    .line 13
    .line 14
    invoke-interface {p1, p0}, Lz3/F$c;->onTracksChanged(Lz3/Q;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    check-cast p1, LJ3/b;

    .line 19
    .line 20
    iget-object p0, p0, LG8/r;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, LI3/e;

    .line 23
    .line 24
    invoke-interface {p1, p0}, LJ3/b;->a(LI3/e;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_1
    check-cast p1, Lz3/F$c;

    .line 29
    .line 30
    iget-object p0, p0, LG8/r;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Lz3/y;

    .line 33
    .line 34
    invoke-interface {p1, p0}, Lz3/F$c;->onMediaMetadataChanged(Lz3/y;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
