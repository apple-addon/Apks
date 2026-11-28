.class public LM6/L0$b$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/L0$b$a;->onDeciveConfigsUpdate(Ljava/lang/String;Ljava/lang/String;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LE4/b;

.field public final synthetic b:LM6/L0$i;

.field public final synthetic c:LM6/L0$b$a;


# direct methods
.method public constructor <init>(LM6/L0$b$a;LE4/b;LM6/L0$i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/L0$b$a$a;->c:LM6/L0$b$a;

    .line 2
    .line 3
    iput-object p2, p0, LM6/L0$b$a$a;->a:LE4/b;

    .line 4
    .line 5
    iput-object p3, p0, LM6/L0$b$a$a;->b:LM6/L0$i;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget-object v0, p0, LM6/L0$b$a$a;->c:LM6/L0$b$a;

    .line 2
    .line 3
    iget-object v0, v0, LM6/L0$b$a;->c:LM6/L0$b;

    .line 4
    .line 5
    iget-object v0, v0, LM6/L0$b;->a:LM6/L0;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingViewCtrl;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingViewCtrl;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, LM6/L0$b$a$a;->c:LM6/L0$b$a;

    .line 12
    .line 13
    iget-object v2, v2, LM6/L0$b$a;->c:LM6/L0$b;

    .line 14
    .line 15
    iget-object v2, v2, LM6/L0$b;->a:LM6/L0;

    .line 16
    .line 17
    invoke-static {v2}, LM6/L0;->F1(LM6/L0;)Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v3, p0, LM6/L0$b$a$a;->a:LE4/b;

    .line 22
    .line 23
    invoke-virtual {v3}, LE4/b;->a()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    iget-object v4, p0, LM6/L0$b$a$a;->b:LM6/L0$i;

    .line 28
    .line 29
    invoke-virtual {v1, v2, v3, v4}, Lcom/auraudio/music/tools/HiByLinkSettingViewCtrl;->createView(Landroid/content/Context;Ljava/util/List;Lt5/c;)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v0, v1}, LM6/L0;->H1(LM6/L0;Landroid/view/View;)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LM6/L0$b$a$a;->c:LM6/L0$b$a;

    .line 37
    .line 38
    iget-object v0, v0, LM6/L0$b$a;->c:LM6/L0$b;

    .line 39
    .line 40
    iget-object v0, v0, LM6/L0$b;->a:LM6/L0;

    .line 41
    .line 42
    invoke-static {v0}, LM6/L0;->G1(LM6/L0;)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    iget-object v0, p0, LM6/L0$b$a$a;->c:LM6/L0$b$a;

    .line 49
    .line 50
    iget-object v0, v0, LM6/L0$b$a;->c:LM6/L0$b;

    .line 51
    .line 52
    iget-object v0, v0, LM6/L0$b;->a:LM6/L0;

    .line 53
    .line 54
    invoke-static {v0}, LM6/L0;->G1(LM6/L0;)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v0, v1}, LM6/L0;->M1(LM6/L0;Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, LM6/L0$b$a$a;->c:LM6/L0$b$a;

    .line 62
    .line 63
    iget-object v0, v0, LM6/L0$b$a;->c:LM6/L0$b;

    .line 64
    .line 65
    iget-object v0, v0, LM6/L0$b;->a:LM6/L0;

    .line 66
    .line 67
    const/4 v1, 0x1

    .line 68
    invoke-static {v0, v1}, LM6/L0;->O1(LM6/L0;Z)Z

    .line 69
    .line 70
    .line 71
    :cond_0
    return-void
.end method
