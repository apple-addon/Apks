.class public final synthetic Lcom/auraudio/music/Presenter/B5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/UsbHidHelper;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/B5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/B5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->a(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    return-void
.end method
