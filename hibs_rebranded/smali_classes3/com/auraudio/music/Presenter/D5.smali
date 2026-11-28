.class public final synthetic Lcom/auraudio/music/Presenter/D5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/UsbHidHelper$17;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper$17;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/D5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper$17;

    iput p2, p0, Lcom/auraudio/music/Presenter/D5;->b:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/D5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper$17;

    iget v1, p0, Lcom/auraudio/music/Presenter/D5;->b:I

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper$17;->a(Lcom/auraudio/music/Presenter/UsbHidHelper$17;I)V

    return-void
.end method
