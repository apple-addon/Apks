.class public final synthetic LF2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Thread$UncaughtExceptionHandler;


# instance fields
.field public final synthetic a:Lcom/android/tony/defenselib/hook/HookThreadLoop;


# direct methods
.method public synthetic constructor <init>(Lcom/android/tony/defenselib/hook/HookThreadLoop;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF2/b;->a:Lcom/android/tony/defenselib/hook/HookThreadLoop;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LF2/b;->a:Lcom/android/tony/defenselib/hook/HookThreadLoop;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/android/tony/defenselib/hook/HookThreadLoop;->a(Lcom/android/tony/defenselib/hook/HookThreadLoop;Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
