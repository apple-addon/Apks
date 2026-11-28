.class public Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$b;->a(Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$b;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$b$a;->b:Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$b;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$b$a;->a:I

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$b$a;->b:Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$b;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$b$a;->a:I

    .line 6
    .line 7
    invoke-static {p1, p1, v0}, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;->C3(Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;Landroid/content/Context;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
