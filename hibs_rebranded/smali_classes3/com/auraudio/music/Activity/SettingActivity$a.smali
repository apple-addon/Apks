.class public Lcom/auraudio/music/Activity/SettingActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/SettingActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/SettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity$a;->a:Lcom/auraudio/music/Activity/SettingActivity;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity$a;->a:Lcom/auraudio/music/Activity/SettingActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/SettingActivity;->v3(Lcom/auraudio/music/Activity/SettingActivity;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x3

    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity$a;->a:Lcom/auraudio/music/Activity/SettingActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Activity/SettingActivity;->w3(Lcom/auraudio/music/Activity/SettingActivity;)LM6/L0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity$a;->a:Lcom/auraudio/music/Activity/SettingActivity;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/Activity/SettingActivity;->w3(Lcom/auraudio/music/Activity/SettingActivity;)LM6/L0;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, LM6/L0;->c2()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity$a;->a:Lcom/auraudio/music/Activity/SettingActivity;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method
