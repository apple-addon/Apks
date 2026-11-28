.class public final Lcom/apple/android/music/library/fragments/LibraryBaseFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/fragments/LibraryBaseFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryBaseFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$b;->a:Lcom/apple/android/music/library/fragments/LibraryBaseFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    sget-object p1, LQb/a;->a:LQb/a;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, LQb/a;->j()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    sget p1, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->Q:I

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$b;->a:Lcom/apple/android/music/library/fragments/LibraryBaseFragment;

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->recoverLibraryFromStateError()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method
