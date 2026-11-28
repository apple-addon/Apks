.class public LM6/W1$i$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/W1$i;->onAudioStarted(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/W1$i;


# direct methods
.method public constructor <init>(LM6/W1$i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/W1$i$b;->a:LM6/W1$i;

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
    .locals 1

    .line 1
    iget-object v0, p0, LM6/W1$i$b;->a:LM6/W1$i;

    .line 2
    .line 3
    iget-object v0, v0, LM6/W1$i;->b:LM6/W1;

    .line 4
    .line 5
    invoke-static {v0}, LM6/W1;->Q1(LM6/W1;)LM6/W1$h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LM6/W1$i$b;->a:LM6/W1$i;

    .line 12
    .line 13
    iget-object v0, v0, LM6/W1$i;->b:LM6/W1;

    .line 14
    .line 15
    invoke-static {v0}, LM6/W1;->S1(LM6/W1;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LM6/W1$i$b;->a:LM6/W1$i;

    .line 19
    .line 20
    iget-object v0, v0, LM6/W1$i;->b:LM6/W1;

    .line 21
    .line 22
    invoke-static {v0}, LM6/W1;->U1(LM6/W1;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
