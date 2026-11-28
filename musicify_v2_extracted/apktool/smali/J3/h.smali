.class public final synthetic LJ3/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LZ3/r;
.implements Lcom/airbnb/epoxy/g0;
.implements LTf/e;


# direct methods
.method public static b(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lz3/Q$a;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance p0, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p1, Lz3/Q$a;->b:Lz3/N;

    .line 12
    .line 13
    invoke-virtual {v0}, Lz3/N;->d()Landroid/os/Bundle;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lz3/Q$a;->f:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p0, v1, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    sget-object v0, Lz3/Q$a;->g:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v1, p1, Lz3/Q$a;->d:[I

    .line 25
    .line 26
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Lz3/Q$a;->h:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v1, p1, Lz3/Q$a;->e:[Z

    .line 32
    .line 33
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putBooleanArray(Ljava/lang/String;[Z)V

    .line 34
    .line 35
    .line 36
    sget-object v0, Lz3/Q$a;->i:Ljava/lang/String;

    .line 37
    .line 38
    iget-boolean p1, p1, Lz3/Q$a;->c:Z

    .line 39
    .line 40
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    return-object p0
.end method

.method public createExtractors()[LZ3/n;
    .locals 2

    .line 1
    new-instance p0, La4/a;

    .line 2
    .line 3
    invoke-direct {p0}, La4/a;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    new-array v0, v0, [LZ3/n;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p0, v0, v1

    .line 11
    .line 12
    return-object v0
.end method

.method public d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc8/a;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 4
    .line 5
    invoke-static {p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->s(Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method
