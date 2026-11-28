.class public final synthetic Lcom/apple/android/music/commerce/fragments/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/a0;->a:Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 8

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/a0;->a:Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 2
    .line 3
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    const v1, 0x7f0a0861

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/16 v5, 0xe

    .line 14
    .line 15
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 16
    .line 17
    .line 18
    const-string p0, "copy"

    .line 19
    .line 20
    const-string v0, "SeeAllPlans"

    .line 21
    .line 22
    invoke-static {p0, v0}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 23
    .line 24
    .line 25
    move-result-object v7

    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 31
    .line 32
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x0

    .line 36
    const-string v4, "SeeMorePlans"

    .line 37
    .line 38
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
