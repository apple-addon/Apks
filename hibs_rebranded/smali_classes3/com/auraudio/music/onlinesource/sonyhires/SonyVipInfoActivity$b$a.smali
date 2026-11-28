.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/sonyhires/c$l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;->onError(Ljava/lang/Throwable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public isLogin()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
