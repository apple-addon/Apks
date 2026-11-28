.class Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/AudioOptionTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ShowSoftInputRunnable"
.end annotation


# instance fields
.field private dialogWeakReference:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Dialog;",
            ">;"
        }
    .end annotation
.end field

.field private editTextWeakReference:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/widget/EditText;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;->editTextWeakReference:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/widget/EditText;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;->dialogWeakReference:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Landroid/app/Dialog;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/AudioOptionTool;->showKeyboard(Landroid/widget/EditText;Landroid/app/Dialog;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public setComponent(Landroid/widget/EditText;Landroid/app/Dialog;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;->editTextWeakReference:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 9
    .line 10
    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;->dialogWeakReference:Ljava/lang/ref/WeakReference;

    .line 14
    .line 15
    return-void
.end method
