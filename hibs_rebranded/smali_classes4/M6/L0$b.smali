.class public LM6/L0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/L0;->Z1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/L0;


# direct methods
.method public constructor <init>(LM6/L0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/L0$b;->a:LM6/L0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDeciveConfigsUpdate(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    .line 1
    const-string p3, "ui_main"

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
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, LM6/L0$b;->a:LM6/L0;

    .line 21
    .line 22
    invoke-static {v0}, LM6/L0;->F1(LM6/L0;)Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1, v0}, Lcom/hiby/music/sdk/util/DspUtil;->getAPPLanguageCurrent(Landroid/content/Context;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0, p3, p1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getTableString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    new-instance v0, LM6/L0$b$a;

    .line 43
    .line 44
    invoke-direct {v0, p0, p1, p2}, LM6/L0$b$a;-><init>(LM6/L0$b;Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p3, v0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->addlGetValueLienter(Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    return-void
.end method
