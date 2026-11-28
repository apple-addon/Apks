.class public Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->L0(LE5/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LE5/c;

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;LE5/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$b;->b:Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$b;->a:LE5/c;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$b;->b:Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->v3(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;)Lh4/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Lh4/a;->getItem(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$b;->b:Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->v3(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;)Lh4/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, v1}, Lh4/a;->z(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    new-instance v0, Ln4/m;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$b;->a:LE5/c;

    .line 26
    .line 27
    invoke-direct {v0, v2}, Ln4/m;-><init>(Li4/h;)V

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$b;->b:Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;

    .line 31
    .line 32
    invoke-static {v2}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->v3(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;)Lh4/a;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2, v1, v0}, Lh4/a;->d(ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
