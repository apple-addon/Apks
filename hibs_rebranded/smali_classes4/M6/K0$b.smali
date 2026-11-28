.class public LM6/K0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/K0;->K0(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:LM6/K0;


# direct methods
.method public constructor <init>(LM6/K0;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/K0$b;->b:LM6/K0;

    .line 2
    .line 3
    iput-object p2, p0, LM6/K0$b;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/K0$b;->b:LM6/K0;

    .line 2
    .line 3
    invoke-static {v0}, LM6/K0;->C1(LM6/K0;)LM6/K0$m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LM6/K0$b;->a:Ljava/util/List;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LM6/K0$m;->j(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LM6/K0$b;->b:LM6/K0;

    .line 13
    .line 14
    invoke-static {v0}, LM6/K0;->E1(LM6/K0;)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, LM6/K0$b;->b:LM6/K0;

    .line 21
    .line 22
    invoke-static {v0}, LM6/K0;->E1(LM6/K0;)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, LM6/K0$b;->a:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_0

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/16 v1, 0x8

    .line 37
    .line 38
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method
