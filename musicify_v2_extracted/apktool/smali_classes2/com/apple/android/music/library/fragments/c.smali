.class public final Lcom/apple/android/music/library/fragments/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/g<",
        "Ljava/lang/Boolean;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryActivityFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/c;->a:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->q:LXh/c;

    .line 16
    .line 17
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    sget v0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->j:I

    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/c;->a:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    .line 28
    .line 29
    new-instance v0, Lcom/apple/android/music/library/fragments/d;

    .line 30
    .line 31
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/d;-><init>(Lcom/apple/android/music/library/fragments/LibraryActivityFragment;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->g:Lcom/apple/android/music/library/fragments/d;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lzh/i;->d(Lzh/k;)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 43
    .line 44
    return-object p0
.end method
