.class public final Lcom/apple/android/music/common/fragment/p$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/fragment/p;->a()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/p$a;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 14

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/p$a;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    instance-of v4, v3, Lcom/google/android/material/internal/NavigationMenuItemView;

    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    const/16 v6, 0xa

    .line 22
    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    check-cast v3, Lcom/google/android/material/internal/NavigationMenuItemView;

    .line 26
    .line 27
    const v4, 0x7f0a02f1

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Landroid/widget/TextView;

    .line 35
    .line 36
    sget-object v4, Lbc/x;->a:LBa/q;

    .line 37
    .line 38
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-virtual {v4, v7}, LBa/q;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, Lbc/g;

    .line 45
    .line 46
    iget-object v4, v4, Lbc/g;->l:Lg8/a;

    .line 47
    .line 48
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v3, v5, v4, v1, v6}, Lcom/apple/android/music/utils/i1;->q(Landroid/widget/TextView;Landroid/util/AttributeSet;Lg8/a;ZI)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_0
    instance-of v4, v3, Landroid/widget/TextView;

    .line 56
    .line 57
    if-eqz v4, :cond_1

    .line 58
    .line 59
    new-instance v7, Lg8/a;

    .line 60
    .line 61
    check-cast v3, Landroid/widget/TextView;

    .line 62
    .line 63
    invoke-virtual {v3}, Landroid/widget/TextView;->getTextSize()F

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    invoke-static {v4, v8}, Lcom/apple/android/music/utils/f1;->c(FLandroid/content/Context;)F

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    const-wide v8, 0x100000000L

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    invoke-static {v8, v9, v4}, LO1/q;->p(JF)J

    .line 81
    .line 82
    .line 83
    move-result-wide v8

    .line 84
    const v10, 0x7f09001f

    .line 85
    .line 86
    .line 87
    const-wide/16 v12, 0x0

    .line 88
    .line 89
    const/16 v11, 0x1c

    .line 90
    .line 91
    invoke-direct/range {v7 .. v13}, Lg8/a;-><init>(JIIJ)V

    .line 92
    .line 93
    .line 94
    invoke-static {v3, v5, v7, v1, v6}, Lcom/apple/android/music/utils/i1;->q(Landroid/widget/TextView;Landroid/util/AttributeSet;Lg8/a;ZI)V

    .line 95
    .line 96
    .line 97
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_2
    return-void
.end method
