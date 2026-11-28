.class public final Lcom/apple/android/music/library/fragments/a0;
.super Landroidx/recyclerview/widget/GridLayoutManager$c;
.source "MusicApp"


# instance fields
.field public final synthetic e:Lcom/apple/android/music/library/fragments/Y;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/Y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/a0;->e:Lcom/apple/android/music/library/fragments/Y;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/GridLayoutManager$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final f(I)I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/a0;->e:Lcom/apple/android/music/library/fragments/Y;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->T:Lf9/c;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lf9/c;->t(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    :goto_0
    const/16 p1, 0x21

    .line 29
    .line 30
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-static {p1, p0, v0}, LW/K;->e(ILandroid/content/Context;Z)I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :cond_1
    const/4 p0, 0x1

    .line 40
    return p0
.end method
