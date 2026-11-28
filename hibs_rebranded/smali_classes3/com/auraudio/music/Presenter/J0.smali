.class public final synthetic Lcom/auraudio/music/Presenter/J0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AudioUnitProcessor;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/J0;->a:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    return-void
.end method


# virtual methods
.method public final onClick()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/J0;->a:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->d(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V

    return-void
.end method
