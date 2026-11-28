.class public final synthetic LI6/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LG6/k;
.implements Lr2/d$a;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI6/O;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LI6/O;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public b(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 3

    .line 1
    iget-object v0, p0, LI6/O;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LI6/Q;

    .line 4
    .line 5
    iget-object v1, v0, LI6/Q;->i:LXh/c;

    .line 6
    .line 7
    invoke-virtual {v1}, LXh/c;->q()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1, p1}, LXh/c;->c(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget-object p1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->b:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    iget-object v1, v0, LI6/Q;->f:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {v1}, LQ6/c$a;->a(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, LI6/V;->o()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget-object v0, v0, LI6/V;->d:LAh/b;

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-interface {v0}, LAh/b;->e()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    iget-object p0, p0, LI6/O;->b:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p0, Lzh/o;

    .line 55
    .line 56
    invoke-interface {p0, p1}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    return-void
.end method

.method public onCancel()V
    .locals 1

    .line 1
    iget-object v0, p0, LI6/O;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lv5/p;

    .line 4
    .line 5
    invoke-virtual {v0}, Lv5/p;->cancel()V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LI6/O;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LC3/e;

    .line 11
    .line 12
    invoke-virtual {p0}, LC3/e;->run()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
