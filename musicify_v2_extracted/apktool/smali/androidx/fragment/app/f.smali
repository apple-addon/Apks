.class public final synthetic Landroidx/fragment/app/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lr2/d$a;
.implements LDh/e;


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Landroidx/fragment/app/i$a;Landroidx/fragment/app/i;Landroidx/fragment/app/d0$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/f;->a:Landroid/view/View;

    iput-object p3, p0, Landroidx/fragment/app/f;->b:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/fragment/app/f;->c:Ljava/lang/Object;

    iput-object p4, p0, Landroidx/fragment/app/f;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/common/r;Lcom/apple/android/music/common/activity/BaseActivity;Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/f;->b:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/fragment/app/f;->c:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/fragment/app/f;->a:Landroid/view/View;

    iput-object p4, p0, Landroidx/fragment/app/f;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 6

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/fragment/app/f;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lcom/apple/android/music/common/r;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Landroidx/fragment/app/f;->c:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v2, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 19
    .line 20
    iget-object v3, p0, Landroidx/fragment/app/f;->a:Landroid/view/View;

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    if-ne v1, v4, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    invoke-virtual {p1, p0}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lcom/apple/android/music/model/BaseShow;

    .line 31
    .line 32
    invoke-virtual {v0, p0, v2, v3}, Lcom/apple/android/music/common/r;->f0(Lcom/apple/android/music/model/BaseShow;Lcom/apple/android/music/common/activity/BaseActivity;Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const v1, 0x7f0a06c8

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Landroidx/fragment/app/f;->d:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 42
    .line 43
    invoke-virtual {v0, v1, v3, v2, p0}, Lcom/apple/android/music/common/r;->F(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, v0, LM9/s$a;->a:Landroid/os/Bundle;

    .line 48
    .line 49
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const-string v5, "intent_key_library_detail_title"

    .line 54
    .line 55
    invoke-virtual {v1, v5, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v2, "intent_key_show_albums"

    .line 59
    .line 60
    invoke-virtual {v1, v2, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    const-string v2, "intent_key_show_albums_for_type"

    .line 64
    .line 65
    const/16 v4, 0x21

    .line 66
    .line 67
    invoke-virtual {v1, v2, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 68
    .line 69
    .line 70
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 71
    .line 72
    invoke-virtual {v2}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    const-string v4, "intent_key_library_detail_pagetype_position"

    .line 77
    .line 78
    invoke-virtual {v1, v4, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    const-string v2, "intent_key_library_see_more_title"

    .line 82
    .line 83
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {v1, v2, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-static {v3, v0}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 91
    .line 92
    .line 93
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 94
    .line 95
    .line 96
    :cond_1
    return-void
.end method

.method public onCancel()V
    .locals 4

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/fragment/app/f;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Landroidx/fragment/app/i;

    .line 6
    .line 7
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "$animationInfo"

    .line 11
    .line 12
    iget-object v2, p0, Landroidx/fragment/app/f;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Landroidx/fragment/app/i$a;

    .line 15
    .line 16
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "$operation"

    .line 20
    .line 21
    iget-object v3, p0, Landroidx/fragment/app/f;->d:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v3, Landroidx/fragment/app/d0$b;

    .line 24
    .line 25
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Landroidx/fragment/app/f;->a:Landroid/view/View;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->clearAnimation()V

    .line 31
    .line 32
    .line 33
    iget-object v0, v1, Landroidx/fragment/app/d0;->a:Landroid/view/ViewGroup;

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Landroidx/fragment/app/i$b;->a()V

    .line 39
    .line 40
    .line 41
    const/4 p0, 0x2

    .line 42
    invoke-static {p0}, Landroidx/fragment/app/G;->M(I)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_0

    .line 47
    .line 48
    invoke-virtual {v3}, Landroidx/fragment/app/d0$b;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method
