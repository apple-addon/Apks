.class public interface abstract Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider$ContentObserver;
    }
.end annotation


# static fields
.field public static final CONTENTPROVIDER_ALLSONGPLAYLIST:I = 0x1


# virtual methods
.method public abstract onChange(I)V
.end method

.method public abstract registerContentObserve(ILcom/auraudio/music/smartplayer/contentprovider/IContentProvider$ContentObserver;)V
.end method

.method public abstract unregisterContentObserve(Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider$ContentObserver;)V
.end method

.method public abstract updateProviderRealize(Ljava/lang/String;)V
.end method
