.class public Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnSystemUiVisibilityChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->M3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSystemUiVisibilityChange(I)V
    .locals 0

    .line 1
    and-int/lit8 p1, p1, 0x4

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->L3(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
