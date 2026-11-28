.class public Lcom/auraudio/music/Activity/DspManagerActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$Respond;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/DspManagerActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/DspManagerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/DspManagerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onRespond(ZLjava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->w3(Lcom/auraudio/music/Activity/DspManagerActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 8
    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->getInstance(Landroid/app/Activity;)Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 19
    .line 20
    new-instance v1, Lcom/auraudio/music/Activity/DspManagerActivity$a$a;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/DspManagerActivity$a$a;-><init>(Lcom/auraudio/music/Activity/DspManagerActivity$a;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0, p2, v1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->checkcurrentCupBit(Landroid/app/Activity;Ljava/util/List;Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->w3(Lcom/auraudio/music/Activity/DspManagerActivity;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-interface {p1, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 38
    .line 39
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/DspManagerActivity;->A3(Lcom/auraudio/music/Activity/DspManagerActivity;Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_1

    .line 49
    .line 50
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 51
    .line 52
    new-instance p2, Lcom/auraudio/music/Activity/DspManagerActivity$a$b;

    .line 53
    .line 54
    invoke-direct {p2, p0}, Lcom/auraudio/music/Activity/DspManagerActivity$a$b;-><init>(Lcom/auraudio/music/Activity/DspManagerActivity$a;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-void
.end method
