.class public Lcom/auraudio/music/widget/m$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/widget/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "j"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/m;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/m$j;->a:Lcom/auraudio/music/widget/m;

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
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a01f0

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    packed-switch p1, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/widget/m$j;->a:Lcom/auraudio/music/widget/m;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->m0()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/widget/m$j;->a:Lcom/auraudio/music/widget/m;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->k0()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/widget/m$j;->a:Lcom/auraudio/music/widget/m;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->l0()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/widget/m$j;->a:Lcom/auraudio/music/widget/m;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/auraudio/music/widget/m;->k(Lcom/auraudio/music/widget/m;)Landroid/app/Activity;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivity()V

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x7f0a068f
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
