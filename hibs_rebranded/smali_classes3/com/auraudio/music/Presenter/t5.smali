.class public final synthetic Lcom/auraudio/music/Presenter/t5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/UsbHidHelper;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/t5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper;

    iput p2, p0, Lcom/auraudio/music/Presenter/t5;->b:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/t5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper;

    iget v1, p0, Lcom/auraudio/music/Presenter/t5;->b:I

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->l(Lcom/auraudio/music/Presenter/UsbHidHelper;I)V

    return-void
.end method
