.class public interface abstract Lcom/apple/android/music/playback/model/PlayerTimedTextItem;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/model/PlayerTimedTextItem$LineType;,
        Lcom/apple/android/music/playback/model/PlayerTimedTextItem$AnchorType;
    }
.end annotation


# static fields
.field public static final DIMENSION_UNSET:F = -3.4028235E38f


# virtual methods
.method public abstract getAnchorType()I
.end method

.method public abstract getBackgroundColor()I
.end method

.method public abstract getImage()Landroid/graphics/Bitmap;
.end method

.method public abstract getImageHeight()F
.end method

.method public abstract getLineAnchorType()I
.end method

.method public abstract getLinePosition()F
.end method

.method public abstract getLineType()I
.end method

.method public abstract getPosition()F
.end method

.method public abstract getSize()F
.end method

.method public abstract getText()Ljava/lang/CharSequence;
.end method

.method public abstract getTextAlignment()Landroid/text/Layout$Alignment;
.end method

.method public abstract hasBackgroundColor()Z
.end method
