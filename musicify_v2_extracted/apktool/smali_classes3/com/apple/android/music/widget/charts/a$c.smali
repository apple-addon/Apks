.class public final Lcom/apple/android/music/widget/charts/a$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/widget/charts/a;->PageContent(Lz0/n;I)V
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

.field public final synthetic b:Lcom/apple/android/music/widget/charts/a;


# direct methods
.method public constructor <init>(LSa/Q;Lcom/apple/android/music/widget/charts/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/widget/charts/a$c;->a:LSa/Q;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/widget/charts/a$c;->b:Lcom/apple/android/music/widget/charts/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/widget/charts/a$c;->a:LSa/Q;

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
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/a$c;->b:Lcom/apple/android/music/widget/charts/a;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/a;->g1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, v0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->selectDataSource(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lmc/v;->d1()V

    .line 25
    .line 26
    .line 27
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
