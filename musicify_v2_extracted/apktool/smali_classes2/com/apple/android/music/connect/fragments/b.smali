.class public final synthetic Lcom/apple/android/music/connect/fragments/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;Ljava/util/List;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/connect/fragments/b;->a:Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/connect/fragments/b;->b:Ljava/util/List;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/connect/fragments/b;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    sget v0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->c:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/connect/fragments/b;->a:Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->t1()Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/connect/fragments/b;->b:Ljava/util/List;

    .line 18
    .line 19
    iget p0, p0, Lcom/apple/android/music/connect/fragments/b;->c:I

    .line 20
    .line 21
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Ljava/util/Map$Entry;

    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Ljava/lang/String;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    :goto_0
    invoke-virtual {v0, p0}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->notifyConcernSelected(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
