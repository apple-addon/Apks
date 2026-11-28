.class public interface abstract Lcom/auraudio/music/smartplayer/sort/ISortUtil;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract StringToAscII3(Ljava/lang/String;)J
.end method

.method public abstract compare(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
.end method

.method public abstract compare(Ljava/lang/String;Ljava/lang/String;)I
.end method

.method public abstract convertToOrgKey(J)I
.end method

.method public abstract getFileNameSortKey(Ljava/io/File;)J
.end method

.method public abstract getKeyForSort(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
.end method

.method public abstract getPositionForSectionInNormal(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I
.end method

.method public abstract getPositionForSectionInSpecialSort(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I
.end method

.method public abstract getSections()[Ljava/lang/Object;
.end method

.method public abstract getSectionsInSpecialSort()[Ljava/lang/Object;
.end method

.method public abstract getSortValue(II)J
.end method

.method public abstract stringToAscII3ForUnlimitedLength(Ljava/lang/String;)Ljava/lang/String;
.end method
