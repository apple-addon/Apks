.class public final Lcom/apple/android/music/common/views/EditorsTextParagraph$b;
.super Landroid/text/style/ForegroundColorSpan;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/views/EditorsTextParagraph;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/EditorsTextParagraph;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/EditorsTextParagraph;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/EditorsTextParagraph$b;->a:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 2
    .line 3
    iget p1, p1, Lcom/apple/android/music/common/views/EditorsTextParagraph;->g:I

    .line 4
    .line 5
    invoke-direct {p0, p1}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final updateDrawState(Landroid/text/TextPaint;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/EditorsTextParagraph$b;->a:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/common/views/EditorsTextParagraph;->g:I

    .line 4
    .line 5
    invoke-virtual {p1, p0}, Landroid/graphics/Paint;->setColor(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
