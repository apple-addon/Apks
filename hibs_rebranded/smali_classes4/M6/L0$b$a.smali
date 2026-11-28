.class public LM6/L0$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/L0$b;->onDeciveConfigsUpdate(Ljava/lang/String;Ljava/lang/String;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LM6/L0$b;


# direct methods
.method public constructor <init>(LM6/L0$b;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/L0$b$a;->c:LM6/L0$b;

    .line 2
    .line 3
    iput-object p2, p0, LM6/L0$b$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LM6/L0$b$a;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onDeciveConfigsUpdate(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    .line 1
    iget-object p3, p0, LM6/L0$b$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    invoke-virtual {p3, p0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->removeGetValueLienter(Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingViewCtrl;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingViewCtrl;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-virtual {p3, p2}, Lcom/auraudio/music/tools/HiByLinkSettingViewCtrl;->getMapTableString(Ljava/lang/String;)Ljava/util/HashMap;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    invoke-virtual {p3, p2}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->setmLaguageStringMap(Ljava/util/HashMap;)V

    .line 33
    .line 34
    .line 35
    iget-object p2, p0, LM6/L0$b$a;->b:Ljava/lang/String;

    .line 36
    .line 37
    const/4 p3, 0x1

    .line 38
    invoke-static {p2, p3, p1}, Lcom/auraudio/music/tools/DspManagerUtils;->getDspViewLaytout(Ljava/lang/String;ZLjava/lang/String;)LE4/b;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance p2, LM6/L0$i;

    .line 43
    .line 44
    iget-object p3, p0, LM6/L0$b$a;->c:LM6/L0$b;

    .line 45
    .line 46
    iget-object p3, p3, LM6/L0$b;->a:LM6/L0;

    .line 47
    .line 48
    const/4 v0, 0x0

    .line 49
    invoke-direct {p2, p3, v0}, LM6/L0$i;-><init>(LM6/L0;LM6/L0$a;)V

    .line 50
    .line 51
    .line 52
    if-eqz p1, :cond_0

    .line 53
    .line 54
    iget-object p3, p0, LM6/L0$b$a;->c:LM6/L0$b;

    .line 55
    .line 56
    iget-object p3, p3, LM6/L0$b;->a:LM6/L0;

    .line 57
    .line 58
    invoke-static {p3}, LM6/L0;->P1(LM6/L0;)Landroid/os/Handler;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    new-instance v0, LM6/L0$b$a$a;

    .line 63
    .line 64
    invoke-direct {v0, p0, p1, p2}, LM6/L0$b$a$a;-><init>(LM6/L0$b$a;LE4/b;LM6/L0$i;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p3, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 68
    .line 69
    .line 70
    :cond_0
    return-void
.end method
