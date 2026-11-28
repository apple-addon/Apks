.class public LM6/L0$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/L0$d;->onDeciveConfigsUpdate(Ljava/lang/String;Ljava/lang/String;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LM6/L0$d;


# direct methods
.method public constructor <init>(LM6/L0$d;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/L0$d$a;->c:LM6/L0$d;

    .line 2
    .line 3
    iput-object p2, p0, LM6/L0$d$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LM6/L0$d$a;->b:Ljava/lang/String;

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
    .locals 0

    .line 1
    iget-object p3, p0, LM6/L0$d$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, p0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->removeGetValueLienter(Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingViewCtrl;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingViewCtrl;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/HiByLinkSettingViewCtrl;->getMapTableString(Ljava/lang/String;)Ljava/util/HashMap;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p2, p1}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->setmLaguageStringMap(Ljava/util/HashMap;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, LM6/L0$d$a;->c:LM6/L0$d;

    .line 32
    .line 33
    iget-object p1, p1, LM6/L0$d;->d:LM6/L0;

    .line 34
    .line 35
    invoke-static {p1}, LM6/L0;->P1(LM6/L0;)Landroid/os/Handler;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance p2, LM6/L0$d$a$a;

    .line 40
    .line 41
    invoke-direct {p2, p0}, LM6/L0$d$a$a;-><init>(LM6/L0$d$a;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method
