.class public final Lcom/apple/android/music/download/views/SwipingDownloadProgressButton$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;->setDownloadProgress(F)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/e;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;

.field public final synthetic b:F


# direct methods
.method public constructor <init>(Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/download/views/SwipingDownloadProgressButton$a;->a:Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/download/views/SwipingDownloadProgressButton$a;->b:F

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
    sget p1, Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;->d:I

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/download/views/SwipingDownloadProgressButton$a;->a:Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;

    .line 6
    .line 7
    iget-object v0, p1, Lcom/apple/android/music/common/views/s0;->a:Lcom/apple/android/music/common/views/CircleView;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->n(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    iget p0, p0, Lcom/apple/android/music/download/views/SwipingDownloadProgressButton$a;->b:F

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/views/s0;->setProgress(F)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
