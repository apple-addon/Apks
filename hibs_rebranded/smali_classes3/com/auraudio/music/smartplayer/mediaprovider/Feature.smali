.class public abstract Lcom/auraudio/music/smartplayer/mediaprovider/Feature;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final MEDIA_EXPLORER:Ljava/lang/String; = "media_explorer"

.field public static final SETTING:Ljava/lang/String; = "setting"


# instance fields
.field protected mName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->mName:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public abstract func()Ljava/lang/Object;
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
