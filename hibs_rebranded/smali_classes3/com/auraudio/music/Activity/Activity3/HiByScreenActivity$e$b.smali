.class public Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->updataCurrentPlayingMusicMessage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;->c:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Integer;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;->c:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->B3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;)Landroid/widget/TextView;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;->c:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->C3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;)Landroid/widget/TextView;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;->b:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;->c:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->A3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;->c:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->A3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;->a(Ljava/lang/Integer;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;->c:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 10
    .line 11
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->y3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;Loa/c;)Loa/c;

    .line 12
    .line 13
    .line 14
    return-void
.end method
