.class public LM6/j$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/j;->onEvent(LH4/D;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/j;


# direct methods
.method public constructor <init>(LM6/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/j$h;->a:LM6/j;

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
    .locals 2

    .line 1
    iget-object v0, p0, LM6/j$h;->a:LM6/j;

    .line 2
    .line 3
    invoke-static {v0}, LM6/j;->F1(LM6/j;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LM6/j$h$a;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LM6/j$h$a;-><init>(LM6/j$h;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
