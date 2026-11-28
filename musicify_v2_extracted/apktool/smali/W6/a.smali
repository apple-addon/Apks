.class public final LW6/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, LXh/a;

    invoke-direct {v0}, LXh/a;-><init>()V

    .line 4
    iput-object v0, p0, LW6/a;->a:Ljava/lang/Object;

    .line 5
    sget-object p0, LWh/a;->c:LOh/f;

    .line 6
    invoke-virtual {v0, p0}, Lzh/i;->l(LOh/f;)LKh/u;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LW6/a;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)I
    .locals 7

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const-string v0, " : "

    .line 6
    .line 7
    invoke-static {p3, v0}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    invoke-static {p4}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    :cond_0
    if-eqz p4, :cond_1

    .line 23
    .line 24
    if-nez p3, :cond_1

    .line 25
    .line 26
    invoke-static {p4}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    :cond_1
    if-eqz p3, :cond_3

    .line 31
    .line 32
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result p4

    .line 36
    if-nez p4, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    :goto_0
    move-object v5, p3

    .line 40
    goto :goto_2

    .line 41
    :cond_3
    :goto_1
    const-string p3, ""

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :goto_2
    new-instance v0, LV6/a;

    .line 45
    .line 46
    invoke-static {}, Landroid/os/Process;->myTid()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    move v1, p1

    .line 55
    move-object v4, p2

    .line 56
    move v6, p5

    .line 57
    invoke-direct/range {v0 .. v6}, LV6/a;-><init>(IIILjava/lang/String;Ljava/lang/String;Z)V

    .line 58
    .line 59
    .line 60
    iget-object p0, p0, LW6/a;->a:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, LXh/a;

    .line 63
    .line 64
    invoke-virtual {p0, v0}, LXh/a;->c(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v5}, Ljava/lang/String;->getBytes()[B

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    array-length p0, p0

    .line 72
    return p0
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    sget v0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->o0:I

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p0, p0, LW6/a;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 18
    .line 19
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/c;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/c;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->g0:Lcom/apple/android/music/search/fragments/viewpager/c;

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 29
    .line 30
    iget-object p0, p1, Lcom/apple/android/medialibrary/library/a;->q:LXh/c;

    .line 31
    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p0, p1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0, v0}, Lzh/i;->d(Lzh/k;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    const/4 p0, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 p0, 0x0

    .line 48
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method
