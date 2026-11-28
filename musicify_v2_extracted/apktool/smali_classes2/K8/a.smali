.class public final synthetic LK8/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/download/views/DownloadProgressButton;

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/download/views/DownloadProgressButton;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK8/a;->a:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 5
    .line 6
    iput p2, p0, LK8/a;->b:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    sget p1, Lcom/apple/android/music/download/views/DownloadProgressButton;->e:I

    .line 4
    .line 5
    iget-object p1, p0, LK8/a;->a:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 6
    .line 7
    iget-object v0, p1, Lcom/apple/android/music/common/views/i0;->b:Lcom/apple/android/music/common/views/CircleView;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->n(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    iget p0, p0, LK8/a;->b:F

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/views/i0;->setProgress(F)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
