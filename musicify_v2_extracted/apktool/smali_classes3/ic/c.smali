.class public final Lic/c;
.super Lic/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroidx/lifecycle/b0;",
        ">",
        "Lic/a<",
        "Lcom/apple/android/music/common/BaseViewModel;",
        ">;"
    }
.end annotation


# instance fields
.field public final f:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/t;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lic/a;-><init>(Landroidx/fragment/app/t;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, Lic/c;->f:Landroid/os/Bundle;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Landroidx/lifecycle/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/lifecycle/b0;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lic/c;->f:Landroid/os/Bundle;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const-string v0, "intent_key_content_type"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    if-nez p1, :cond_1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/16 v1, 0x2d

    .line 25
    .line 26
    if-ne v0, v1, :cond_2

    .line 27
    .line 28
    const-class p1, Lcom/apple/android/music/profiles/RecordLabelViewModel;

    .line 29
    .line 30
    goto :goto_5

    .line 31
    :cond_2
    :goto_1
    if-nez p1, :cond_3

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v1, 0x6

    .line 39
    if-ne v0, v1, :cond_4

    .line 40
    .line 41
    const-class p1, Lcom/apple/android/music/profiles/ArtistViewModel;

    .line 42
    .line 43
    goto :goto_5

    .line 44
    :cond_4
    :goto_2
    if-nez p1, :cond_5

    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    const/16 v1, 0xb

    .line 52
    .line 53
    if-ne v0, v1, :cond_6

    .line 54
    .line 55
    const-class p1, Lcom/apple/android/music/profiles/CuratorViewModel;

    .line 56
    .line 57
    goto :goto_5

    .line 58
    :cond_6
    :goto_3
    if-nez p1, :cond_7

    .line 59
    .line 60
    goto :goto_4

    .line 61
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    const/16 v0, 0xc

    .line 66
    .line 67
    if-ne p1, v0, :cond_8

    .line 68
    .line 69
    const-class p1, Lcom/apple/android/music/profiles/AppleCuratorViewModel;

    .line 70
    .line 71
    goto :goto_5

    .line 72
    :cond_8
    :goto_4
    const-class p1, Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 73
    .line 74
    :goto_5
    invoke-super {p0, p1}, Lic/a;->a(Ljava/lang/Class;)Landroidx/lifecycle/b0;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    const-string p1, "null cannot be cast to non-null type T of com.apple.android.music.viewmodel.factory.ProfileViewModelFactory.create"

    .line 79
    .line 80
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    return-object p0
.end method
