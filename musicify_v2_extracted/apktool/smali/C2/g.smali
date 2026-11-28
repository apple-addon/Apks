.class public final synthetic LC2/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/g;
.implements LDh/e;
.implements LDh/g;
.implements LVe/b;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC2/g;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object p0, p0, LC2/g;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->a()V

    .line 8
    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v1, "RemoveOfflineAvailableMLAction getPid threw for type "

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget v1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->j:I

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, ": "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 39
    .line 40
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->q(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LC2/g;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/music/search/f$a;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->r1(Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;Lcom/apple/android/music/search/f$a;)LKh/i;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public c(LVe/k;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LC2/g;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Ljava/util/concurrent/CountDownLatch;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget v0, Landroidx/credentials/playservices/HiddenActivity;->c:I

    .line 2
    .line 3
    iget-object p0, p0, LC2/g;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LC2/i;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LC2/i;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method
