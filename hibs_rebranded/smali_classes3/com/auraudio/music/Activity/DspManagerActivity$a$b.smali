.class public Lcom/auraudio/music/Activity/DspManagerActivity$a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/DspManagerActivity$a;->onRespond(ZLjava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/DspManagerActivity$a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/DspManagerActivity$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$a$b;->a:Lcom/auraudio/music/Activity/DspManagerActivity$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity$a$b;->a:Lcom/auraudio/music/Activity/DspManagerActivity$a;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/DspManagerActivity$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Activity/DspManagerActivity;->C3(Lcom/auraudio/music/Activity/DspManagerActivity;)Lcom/auraudio/music/ui/adapters/DspsAdapter;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$a$b;->a:Lcom/auraudio/music/Activity/DspManagerActivity$a;

    .line 10
    .line 11
    iget-object v1, v1, Lcom/auraudio/music/Activity/DspManagerActivity$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 12
    .line 13
    invoke-static {v1}, Lcom/auraudio/music/Activity/DspManagerActivity;->B3(Lcom/auraudio/music/Activity/DspManagerActivity;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/DspsAdapter;->setData(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
