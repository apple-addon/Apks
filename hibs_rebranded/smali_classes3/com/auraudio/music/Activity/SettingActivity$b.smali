.class public Lcom/auraudio/music/Activity/SettingActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/SettingActivity;->C3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/A;

.field public final synthetic b:Lcom/auraudio/music/Activity/SettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SettingActivity;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity$b;->b:Lcom/auraudio/music/Activity/SettingActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/SettingActivity$b;->a:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity$b;->a:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity$b;->b:Lcom/auraudio/music/Activity/SettingActivity;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
