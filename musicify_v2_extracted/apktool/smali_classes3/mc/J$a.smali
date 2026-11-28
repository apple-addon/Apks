.class public final Lmc/J$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lmc/J;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LSa/Q;

.field public final synthetic b:Lmc/J;


# direct methods
.method public constructor <init>(LSa/Q;Lmc/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lmc/J$a;->a:LSa/Q;

    .line 5
    .line 6
    iput-object p2, p0, Lmc/J$a;->b:Lmc/J;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lmc/J$a;->a:LSa/Q;

    .line 2
    .line 3
    iget-object v0, v0, LSa/Q;->a:Ljava/io/Serializable;

    .line 4
    .line 5
    instance-of v1, v0, Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, Lmc/J$a;->b:Lmc/J;

    .line 16
    .line 17
    iget-object v1, p0, Lmc/J;->a:Landroidx/lifecycle/d0;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/apple/android/music/widget/recommendations/RecommendationsWidgetConfigViewModel;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Lcom/apple/android/music/widget/recommendations/RecommendationsWidgetConfigViewModel;->selectDataSource(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lmc/v;->d1()V

    .line 29
    .line 30
    .line 31
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
