.class public Lcom/auraudio/music/Activity/EqActivity$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/EqActivity;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/EqActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/EqActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$m;->a:Lcom/auraudio/music/Activity/EqActivity;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity$m;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/EqActivity;->u4(Lcom/auraudio/music/Activity/EqActivity;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity$m;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/auraudio/music/Activity/EqActivity;->w4(Lcom/auraudio/music/Activity/EqActivity;)Landroid/widget/TextView;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity$m;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 14
    .line 15
    invoke-static {v2}, Lcom/auraudio/music/Activity/EqActivity;->v4(Lcom/auraudio/music/Activity/EqActivity;)[Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    aget-object v0, v2, v0

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity$m;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/auraudio/music/Activity/EqActivity;->x4(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
