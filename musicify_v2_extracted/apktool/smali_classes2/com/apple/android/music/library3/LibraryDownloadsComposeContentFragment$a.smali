.class public final Lcom/apple/android/music/library3/LibraryDownloadsComposeContentFragment$a;
.super Lcom/apple/android/music/library2/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/LibraryDownloadsComposeContentFragment;->z1(Z)Lcom/apple/android/music/common/t0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic c0:Z


# direct methods
.method public constructor <init>(ZLandroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library3/LibraryDownloadsComposeContentFragment$a;->c0:Z

    .line 2
    .line 3
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, p2, p3, p4}, Lcom/apple/android/music/library2/m;-><init>(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;)V

    .line 10
    .line 11
    .line 12
    new-instance p1, LF9/a$b;

    .line 13
    .line 14
    invoke-direct {p1}, LF9/a$b;-><init>()V

    .line 15
    .line 16
    .line 17
    const/4 p2, 0x1

    .line 18
    iput-boolean p2, p1, LF9/a$b;->a:Z

    .line 19
    .line 20
    new-instance p2, LF9/a;

    .line 21
    .line 22
    invoke-direct {p2, p1}, LF9/a;-><init>(LF9/a$b;)V

    .line 23
    .line 24
    .line 25
    iput-object p2, p0, Lcom/apple/android/music/common/r;->x:LF9/a;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final S()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final p0()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library3/LibraryDownloadsComposeContentFragment$a;->c0:Z

    .line 2
    .line 3
    return p0
.end method
