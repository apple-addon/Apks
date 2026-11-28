.class public final synthetic Lcom/auraudio/music/Presenter/V5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/V5;->a:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    return-void
.end method


# virtual methods
.method public final onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/V5;->a:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    invoke-static {v0, p1, p2, p3}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->w(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method
