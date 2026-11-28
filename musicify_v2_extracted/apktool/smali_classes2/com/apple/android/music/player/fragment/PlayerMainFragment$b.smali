.class public final Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ9/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerMainFragment;->v1(Ljava/lang/String;Ljava/lang/Boolean;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

.field public final synthetic b:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;->b:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;->a:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    return-void
.end method

.method public final b([Lwc/a;[Lwc/a;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;->b:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    array-length v0, p2

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_1

    .line 12
    .line 13
    aget-object v2, p2, v1

    .line 14
    .line 15
    iget-boolean v3, v2, Lwc/a;->e:Z

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    iget-object v0, v2, Lwc/a;->d:Ljava/lang/String;

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const-string v0, ""

    .line 26
    .line 27
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;->a:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {p0, v1}, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->getRouteTypeString(Landroid/content/Context;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    array-length v1, p2

    .line 44
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    filled-new-array {v1, v0, p0}, [Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const v0, 0x7f1409c3

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0, p0}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    array-length p0, p2

    .line 61
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    filled-new-array {p0, v0}, [Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    const v0, 0x7f1409c4

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0, p0}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    :goto_2
    iget-object v0, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 77
    .line 78
    iget-object v0, v0, Lq8/Z4;->a0:Lq8/V9;

    .line 79
    .line 80
    invoke-virtual {v0, p0}, Lq8/V9;->s0(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-object p0, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 84
    .line 85
    iget-object p0, p0, Lq8/Z4;->a0:Lq8/V9;

    .line 86
    .line 87
    array-length p2, p2

    .line 88
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    const v0, 0x7f14079f

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v0, p2}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p0, p1}, Lq8/V9;->t0(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :cond_3
    return-void
.end method
