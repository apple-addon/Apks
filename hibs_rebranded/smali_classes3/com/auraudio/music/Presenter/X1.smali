.class public final synthetic Lcom/auraudio/music/Presenter/X1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/X1;->a:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    return-void
.end method


# virtual methods
.method public final onSelected(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/X1;->a:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->c(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Ljava/lang/String;)V

    return-void
.end method
