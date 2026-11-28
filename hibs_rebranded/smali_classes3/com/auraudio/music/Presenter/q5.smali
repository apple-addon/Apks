.class public final synthetic Lcom/auraudio/music/Presenter/q5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/UsbHidHelper;

.field public final synthetic b:LZ6/q;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper;LZ6/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/q5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Presenter/q5;->b:LZ6/q;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/q5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/q5;->b:LZ6/q;

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->k(Lcom/auraudio/music/Presenter/UsbHidHelper;LZ6/q;)V

    return-void
.end method
