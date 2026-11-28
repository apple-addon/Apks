.class public interface abstract Lcom/apple/android/music/playback/player/metadata/MetadataItem;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final ID_TYPE_ID3_ALBUM_TITLE:Ljava/lang/String; = "TALB"

.field public static final ID_TYPE_ID3_ARTIST_NAME:Ljava/lang/String; = "TPE1"

.field public static final ID_TYPE_ID3_COMPOSER_NAME:Ljava/lang/String; = "TCOM"

.field public static final ID_TYPE_ID3_PRIVATE:Ljava/lang/String; = "PRIV"

.field public static final ID_TYPE_ID3_RELEASE_DATE:Ljava/lang/String; = "TDAT"

.field public static final ID_TYPE_ID3_TITLE:Ljava/lang/String; = "TIT2"

.field public static final ID_TYPE_ID3_USER_TEXT:Ljava/lang/String; = "TXXX"

.field public static final ID_TYPE_ID3_USER_URL:Ljava/lang/String; = "WXXX"


# virtual methods
.method public abstract getId()Ljava/lang/String;
.end method

.method public abstract getInfo()Ljava/lang/String;
.end method

.method public abstract rawValue()[B
.end method

.method public abstract valueAsNumber()Ljava/lang/Number;
.end method

.method public abstract valueAsString()Ljava/lang/String;
.end method
