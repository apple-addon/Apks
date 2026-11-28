.class public final Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/soundeffect/ServerConfigManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ServerEqDataConfig"
.end annotation


# instance fields
.field private value:[F


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getValue()[F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;->value:[F

    .line 2
    .line 3
    return-object v0
.end method

.method public setValue([F)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;->value:[F

    .line 2
    .line 3
    return-void
.end method
