.class public final synthetic Lcom/auraudio/music/Presenter/C5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/UsbHidHelper$12;

.field public final synthetic b:Lo5/a;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper$12;Lo5/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/C5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper$12;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Presenter/C5;->b:Lo5/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/C5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper$12;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/C5;->b:Lo5/a;

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper$12;->a(Lcom/auraudio/music/Presenter/UsbHidHelper$12;Lo5/a;)V

    return-void
.end method
