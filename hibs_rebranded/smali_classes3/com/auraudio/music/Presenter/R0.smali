.class public final synthetic Lcom/auraudio/music/Presenter/R0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Presenter/AudioUnitProcessor$CustomValue;


# instance fields
.field public final synthetic a:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/R0;->a:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final valueView()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/R0;->a:Ljava/lang/String;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->c(Ljava/lang/String;)Landroid/view/View;

    move-result-object v0

    return-object v0
.end method
