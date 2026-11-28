.class public final synthetic LM6/M1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/MessageQueue$IdleHandler;


# instance fields
.field public final synthetic a:LM6/Q1;


# direct methods
.method public synthetic constructor <init>(LM6/Q1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM6/M1;->a:LM6/Q1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final queueIdle()Z
    .locals 1

    .line 1
    iget-object v0, p0, LM6/M1;->a:LM6/Q1;

    .line 2
    .line 3
    invoke-static {v0}, LM6/Q1;->B1(LM6/Q1;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
