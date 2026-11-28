.class public final LM7/a;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"


# instance fields
.field public final T:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

.field public final U:Ljava/util/ArrayList;

.field public final V:Lcom/apple/android/music/model/CollectionItemView;

.field public final W:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;Ljava/util/ArrayList;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LM7/a;->T:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 10
    .line 11
    iput-object p2, p0, LM7/a;->U:Ljava/util/ArrayList;

    .line 12
    .line 13
    iput-object p3, p0, LM7/a;->V:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iput-object p4, p0, LM7/a;->W:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    return-void
.end method

.method public static w0(LJ4/x;I)I
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/B;->c()Lz3/w;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    goto :goto_2

    .line 9
    :cond_0
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    iget-object p0, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 p0, 0x0

    .line 17
    :goto_0
    if-eqz p0, :cond_2

    .line 18
    .line 19
    const-string v1, "com.apple.android.music.playback.metadata.RADIO_LIKE_STATE"

    .line 20
    .line 21
    invoke-virtual {p0, v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    move p0, v0

    .line 27
    :goto_1
    const/4 v1, 0x1

    .line 28
    if-eq p1, v1, :cond_4

    .line 29
    .line 30
    const/4 v1, 0x2

    .line 31
    if-eq p1, v1, :cond_3

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_3
    if-nez p0, :cond_5

    .line 35
    .line 36
    return v1

    .line 37
    :cond_4
    if-nez p0, :cond_5

    .line 38
    .line 39
    return v1

    .line 40
    :cond_5
    :goto_2
    return v0
.end method


# virtual methods
.method public final z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    iget-object p2, p0, LM7/a;->U:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/apple/android/music/common/actionsheet/A;

    .line 8
    .line 9
    sget-object p2, Lia/a;->f:LJ4/x;

    .line 10
    .line 11
    if-eqz p2, :cond_2

    .line 12
    .line 13
    new-instance p3, Landroid/os/Bundle;

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    invoke-direct {p3, v0}, Landroid/os/Bundle;-><init>(I)V

    .line 17
    .line 18
    .line 19
    sget-object v1, LM7/a$a;->a:[I

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    aget p1, v1, p1

    .line 26
    .line 27
    const-string v1, "com.apple.android.music.playback.command.COMMAND_SET_RADIO_LIKE_STATE"

    .line 28
    .line 29
    const-string v2, "com.apple.android.music.playback.command.COMMAND_ARGUMENT_RADIO_LIKE_STATE"

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    if-eq p1, v0, :cond_1

    .line 33
    .line 34
    if-eq p1, v3, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {p2, v0}, LM7/a;->w0(LJ4/x;I)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    invoke-virtual {p3, v2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 42
    .line 43
    .line 44
    new-instance p1, LJ4/r4;

    .line 45
    .line 46
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 47
    .line 48
    invoke-direct {p1, v1, v0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, p1, p3}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-static {p2, v3}, LM7/a;->w0(LJ4/x;I)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    invoke-virtual {p3, v2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 60
    .line 61
    .line 62
    new-instance p1, LJ4/r4;

    .line 63
    .line 64
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 65
    .line 66
    invoke-direct {p1, v1, v0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2, p1, p3}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 70
    .line 71
    .line 72
    :cond_2
    :goto_0
    iget-object p0, p0, LM7/a;->T:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 73
    .line 74
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method
