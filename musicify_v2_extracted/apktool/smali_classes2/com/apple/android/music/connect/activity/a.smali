.class public final synthetic Lcom/apple/android/music/connect/activity/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

.field public final synthetic c:I

.field public final synthetic d:Lkotlin/jvm/internal/F;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lcom/apple/android/music/connect/activity/ReportConcernViewModel;ILkotlin/jvm/internal/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/connect/activity/a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/connect/activity/a;->b:Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/connect/activity/a;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/connect/activity/a;->d:Lkotlin/jvm/internal/F;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/connect/activity/a;->d:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    check-cast p1, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/connect/activity/a;->a:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/music/connect/activity/a;->b:Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 8
    .line 9
    iget p0, p0, Lcom/apple/android/music/connect/activity/a;->c:I

    .line 10
    .line 11
    invoke-static {v1, v2, p0, v0, p1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->d(Ljava/lang/String;Lcom/apple/android/music/connect/activity/ReportConcernViewModel;ILkotlin/jvm/internal/F;Lcom/apple/android/music/storeapi/model/BagConfig;)Lkotlin/Unit;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
