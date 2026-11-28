.class public final synthetic LD9/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LJ4/e1$c;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD9/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LD9/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/mediaservices/utils/b;

    .line 2
    .line 3
    iget-object v0, p0, LD9/j;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    iget-object p0, p0, LD9/j;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p0, LM6/d;

    .line 38
    .line 39
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->p(LM6/d;Z)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LD9/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJ4/e1;

    .line 4
    .line 5
    iget-object v0, v0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    iget-object p0, p0, LD9/j;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lz3/P;

    .line 10
    .line 11
    invoke-virtual {p0}, Lz3/P;->c()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p1, v0, p2, p0}, LJ4/r;->p0(LJ4/q;ILandroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
