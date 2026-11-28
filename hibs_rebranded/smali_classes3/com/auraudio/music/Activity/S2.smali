.class public final synthetic Lcom/auraudio/music/Activity/S2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnResetConfirmCallback;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/PEQActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/PEQActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/S2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    return-void
.end method


# virtual methods
.method public final onReset()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/S2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    invoke-static {v0}, Lcom/auraudio/music/Activity/PEQActivity;->R3(Lcom/auraudio/music/Activity/PEQActivity;)V

    return-void
.end method
