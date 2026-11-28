.class public final LBb/a;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.requests.browse.BrowsePageRequestKt"
    f = "BrowsePageRequest.kt"
    l = {
        0x104
    }
    m = "getAppUpdateCheck"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/storeapi/model/responses/update/SoftwareUpdatesResponse$Companion;

.field public synthetic b:Ljava/lang/Object;

.field public c:I


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LBb/a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LBb/a;->c:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LBb/a;->c:I

    .line 9
    .line 10
    invoke-static {p0}, LBb/g;->a(Lgi/c;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
