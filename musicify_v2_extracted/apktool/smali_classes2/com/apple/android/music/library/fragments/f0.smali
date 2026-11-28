.class public final synthetic Lcom/apple/android/music/library/fragments/f0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements La8/d$a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/g0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library/fragments/g0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/f0;->a:Lcom/apple/android/music/library/fragments/g0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(La8/a;Landroid/widget/PopupWindow;)V
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/library/fragments/g0;->H:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/f0;->a:Lcom/apple/android/music/library/fragments/g0;

    .line 4
    .line 5
    iget-boolean v0, p1, La8/a;->f:Z

    .line 6
    .line 7
    iget p1, p1, La8/a;->e:I

    .line 8
    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    const/16 v0, 0x64

    .line 12
    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/16 v0, 0x65

    .line 16
    .line 17
    if-ne p1, v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/g0;->y1(I)Z

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/g0;->x1()V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/g0;->z1(I)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_3
    const/4 v0, 0x3

    .line 45
    if-ne p1, v0, :cond_4

    .line 46
    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-eqz p1, :cond_5

    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const p1, 0x7f0a008c

    .line 58
    .line 59
    .line 60
    invoke-static {p0, p1}, LM9/p;->a(Landroid/content/Context;I)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_4
    const/4 v0, 0x5

    .line 65
    if-ne p1, v0, :cond_5

    .line 66
    .line 67
    const/4 p1, 0x1

    .line 68
    invoke-virtual {p0, p1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->setIsShowLibrarySectionEditMode(Z)V

    .line 69
    .line 70
    .line 71
    :cond_5
    :goto_1
    invoke-virtual {p2}, Landroid/widget/PopupWindow;->dismiss()V

    .line 72
    .line 73
    .line 74
    return-void
.end method
