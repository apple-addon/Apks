.class public final synthetic LJ4/I0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LDh/f;
.implements Lcom/google/android/material/tabs/c$b;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/I0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/medialibrary/results/l;

    .line 4
    .line 5
    check-cast p3, Lcom/apple/android/medialibrary/results/l;

    .line 6
    .line 7
    check-cast p4, Lcom/apple/android/medialibrary/results/l;

    .line 8
    .line 9
    iget-object p0, p0, LJ4/I0;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, LO7/g;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, LO7/g;->b(Lcom/apple/android/medialibrary/results/l;)Ljava/util/LinkedList;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {p2}, LO7/g;->b(Lcom/apple/android/medialibrary/results/l;)Ljava/util/LinkedList;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p3}, LO7/g;->b(Lcom/apple/android/medialibrary/results/l;)Ljava/util/LinkedList;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-static {p4}, LO7/g;->b(Lcom/apple/android/medialibrary/results/l;)Ljava/util/LinkedList;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    new-instance p4, LO7/c;

    .line 33
    .line 34
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p0, p4, LO7/c;->a:Ljava/util/LinkedList;

    .line 38
    .line 39
    iput-object p1, p4, LO7/c;->b:Ljava/util/LinkedList;

    .line 40
    .line 41
    iput-object p2, p4, LO7/c;->c:Ljava/util/LinkedList;

    .line 42
    .line 43
    iput-object p3, p4, LO7/c;->d:Ljava/util/LinkedList;

    .line 44
    .line 45
    return-object p4
.end method

.method public b(Lcom/google/android/material/tabs/TabLayout$g;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/I0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 4
    .line 5
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->f(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/google/android/material/tabs/TabLayout$g;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/I0;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/m4;

    .line 6
    .line 7
    iget-boolean p0, p0, LJ4/m4;->i:Z

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz3/F$c;->onShuffleModeEnabledChanged(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
