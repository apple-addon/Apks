.class abstract Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioUnitProcessor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "ItemParser"
.end annotation


# instance fields
.field public audioPathItem:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;

.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V

    return-void
.end method


# virtual methods
.method public setAudioPathItem(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;->audioPathItem:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;

    .line 2
    .line 3
    return-void
.end method

.method public abstract toAudioUnitItem()Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;
.end method
