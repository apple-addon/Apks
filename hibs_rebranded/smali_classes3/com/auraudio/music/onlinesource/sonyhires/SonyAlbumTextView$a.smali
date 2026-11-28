.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->g(IFILjava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$a;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->c:Landroid/widget/ImageView;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/widget/TextView;->getLineCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$a;->a:I

    .line 12
    .line 13
    if-le v0, v2, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/16 v0, 0x8

    .line 18
    .line 19
    :goto_0
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
