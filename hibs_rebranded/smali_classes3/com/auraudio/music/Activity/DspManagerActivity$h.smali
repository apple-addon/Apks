.class public Lcom/auraudio/music/Activity/DspManagerActivity$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/DspManagerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/DspManagerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/DspManagerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$h;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity$h;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 4
    .line 5
    const-class v1, Lcom/auraudio/music/Activity/DspPluginListActivity;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity$h;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/DspManagerActivity;->F3(Lcom/auraudio/music/Activity/DspManagerActivity;Z)Z

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity$h;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
