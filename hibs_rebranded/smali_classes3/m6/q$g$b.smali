.class public Lm6/q$g$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/q$g;->onAudioStarted(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lm6/q$g;


# direct methods
.method public constructor <init>(Lm6/q$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/q$g$b;->a:Lm6/q$g;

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
    iget-object v0, p0, Lm6/q$g$b;->a:Lm6/q$g;

    .line 2
    .line 3
    iget-object v0, v0, Lm6/q$g;->a:Lm6/q;

    .line 4
    .line 5
    invoke-static {v0}, Lm6/q;->M1(Lm6/q;)Lo6/f;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lm6/q$g$b;->a:Lm6/q$g;

    .line 12
    .line 13
    iget-object v0, v0, Lm6/q$g;->a:Lm6/q;

    .line 14
    .line 15
    invoke-static {v0}, Lm6/q;->E1(Lm6/q;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lm6/q$g$b;->a:Lm6/q$g;

    .line 19
    .line 20
    iget-object v0, v0, Lm6/q$g;->a:Lm6/q;

    .line 21
    .line 22
    invoke-static {v0}, Lm6/q;->F1(Lm6/q;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
