.class public Lcom/auraudio/music/tools/ContentString;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final QZoneappId:Ljava/lang/String; = "1103565891"

.field public static final QZoneappKey:Ljava/lang/String; = "pr7HvE7BTJ6FHxiu"

.field public static final WXappId:Ljava/lang/String; = "wx6710a239fadd104a"

.field public static final WXappSecret:Ljava/lang/String; = "6afb1197c82c86e38e815bae0f1e04e7"

.field public static mcontex:Landroid/content/Context; = null

.field public static targetUrl:Ljava/lang/String; = "http://www.hiby.cd"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getContentTitle()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/ContentString;->mcontex:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f13019f

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0

    .line 17
    :cond_0
    const-string v0, ""

    .line 18
    .line 19
    return-object v0
.end method

.method public static getIntroduction()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/ContentString;->mcontex:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f130606

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0

    .line 17
    :cond_0
    const-string v0, ""

    .line 18
    .line 19
    return-object v0
.end method

.method public static setContext(Landroid/content/Context;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/tools/ContentString;->mcontex:Landroid/content/Context;

    .line 2
    .line 3
    return-void
.end method
