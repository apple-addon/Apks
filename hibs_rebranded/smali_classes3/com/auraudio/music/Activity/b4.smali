.class public final synthetic Lcom/auraudio/music/Activity/b4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Z


# direct methods
.method public synthetic constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/auraudio/music/Activity/b4;->a:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/b4;->a:Z

    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->w3(Z)V

    return-void
.end method
