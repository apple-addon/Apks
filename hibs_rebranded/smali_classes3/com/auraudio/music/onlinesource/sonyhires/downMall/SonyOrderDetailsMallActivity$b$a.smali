.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 6
    .line 7
    const-class v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "update"

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;

    .line 19
    .line 20
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
