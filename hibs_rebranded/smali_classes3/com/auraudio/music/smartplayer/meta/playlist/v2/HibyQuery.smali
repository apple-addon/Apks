.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private projection:[Ljava/lang/String;

.field private selection:Ljava/lang/String;

.field private selectionArgs:[Ljava/lang/String;

.field private uri:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;->uri:Landroid/net/Uri;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;->projection:[Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;->selection:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;->selectionArgs:[Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method
