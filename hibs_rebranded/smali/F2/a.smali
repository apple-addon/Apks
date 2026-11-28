.class public final synthetic LF2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Lcom/android/tony/defenselib/hook/HookHandler;

.field public final synthetic b:Landroid/os/Handler;


# direct methods
.method public synthetic constructor <init>(Lcom/android/tony/defenselib/hook/HookHandler;Landroid/os/Handler;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF2/a;->a:Lcom/android/tony/defenselib/hook/HookHandler;

    .line 5
    .line 6
    iput-object p2, p0, LF2/a;->b:Landroid/os/Handler;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LF2/a;->a:Lcom/android/tony/defenselib/hook/HookHandler;

    .line 2
    .line 3
    iget-object v1, p0, LF2/a;->b:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/android/tony/defenselib/hook/HookHandler;->a(Lcom/android/tony/defenselib/hook/HookHandler;Landroid/os/Handler;Landroid/os/Message;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
