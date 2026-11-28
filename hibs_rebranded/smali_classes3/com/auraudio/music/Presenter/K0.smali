.class public final synthetic Lcom/auraudio/music/Presenter/K0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Presenter/AudioUnitProcessor$CustomValue;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AudioUnitProcessor;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/K0;->a:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    return-void
.end method


# virtual methods
.method public final valueView()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/K0;->a:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->f(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Landroid/view/View;

    move-result-object v0

    return-object v0
.end method
