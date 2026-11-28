.class public Lcom/auraudio/music/onlinesource/sonyhires/b$i;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/OnMultiClickListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMultiClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const v0, 0x7f130158

    .line 20
    .line 21
    .line 22
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    sparse-switch p1, :sswitch_data_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :sswitch_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->P1(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->U1(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->S1(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :sswitch_3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->Q1(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void

    .line 58
    nop

    .line 59
    :sswitch_data_0
    .sparse-switch
        0x7f0a0140 -> :sswitch_3
        0x7f0a06db -> :sswitch_2
        0x7f0a077f -> :sswitch_1
        0x7f0a07e5 -> :sswitch_0
    .end sparse-switch
.end method
