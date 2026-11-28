.class Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/AcquirePermissionsHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RemovePermissionsViewFromActivityRunnable"
.end annotation


# instance fields
.field private refActivity:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field

.field private refPermissionsIntroView:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper$1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;-><init>()V

    return-void
.end method

.method public static synthetic access$202(Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;Ljava/lang/ref/WeakReference;)Ljava/lang/ref/WeakReference;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;->refActivity:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$302(Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;Ljava/lang/ref/WeakReference;)Ljava/lang/ref/WeakReference;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;->refPermissionsIntroView:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;->refActivity:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;->refPermissionsIntroView:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/app/Activity;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;->refPermissionsIntroView:Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Landroid/view/View;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->removePermissionsViewFromActivity(Landroid/app/Activity;Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    :goto_0
    return-void
.end method
