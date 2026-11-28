.class public final synthetic LI9/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;


# instance fields
.field public final synthetic a:LI9/d;

.field public final synthetic b:Lkotlin/jvm/internal/B;

.field public final synthetic c:Lkotlin/Pair;

.field public final synthetic d:I

.field public final synthetic e:Ljava/util/concurrent/Semaphore;


# direct methods
.method public synthetic constructor <init>(LI9/d;Lkotlin/jvm/internal/B;Lkotlin/Pair;ILjava/util/concurrent/Semaphore;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI9/a;->a:LI9/d;

    .line 5
    .line 6
    iput-object p2, p0, LI9/a;->b:Lkotlin/jvm/internal/B;

    .line 7
    .line 8
    iput-object p3, p0, LI9/a;->c:Lkotlin/Pair;

    .line 9
    .line 10
    iput p4, p0, LI9/a;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LI9/a;->e:Ljava/util/concurrent/Semaphore;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, LI9/a;->a:LI9/d;

    .line 2
    .line 3
    iget-object v1, v0, LI9/d;->g:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, LI9/a;->b:Lkotlin/jvm/internal/B;

    .line 13
    .line 14
    iput-boolean p1, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, LI9/a;->c:Lkotlin/Pair;

    .line 26
    .line 27
    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Ljava/util/List;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Ljava/lang/String;

    .line 39
    .line 40
    new-instance v1, Lcom/apple/android/medialibrary/playlist/events/a;

    .line 41
    .line 42
    iget v2, p0, LI9/a;->d:I

    .line 43
    .line 44
    invoke-direct {v1, p1, v2}, Lcom/apple/android/medialibrary/playlist/events/a;-><init>(Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    iget-object p1, v0, LI9/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    iget-object p0, p0, LI9/a;->e:Ljava/util/concurrent/Semaphore;

    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/util/concurrent/Semaphore;->release()V

    .line 55
    .line 56
    .line 57
    return-void
.end method
