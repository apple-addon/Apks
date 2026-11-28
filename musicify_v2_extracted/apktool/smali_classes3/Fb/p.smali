.class public final LFb/p;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests"
    f = "ICloudRequests.kt"
    l = {
        0x152,
        0x158
    }
    m = "removeFamilyMember"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/String;

.field public c:Ljava/util/Map;

.field public d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LFb/v;

.field public g:I


# direct methods
.method public constructor <init>(LFb/v;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LFb/p;->f:LFb/v;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iput-object p1, p0, LFb/p;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LFb/p;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LFb/p;->g:I

    .line 9
    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    iget-object p1, p0, LFb/p;->f:LFb/v;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {p1, v0, v1, p0, v2}, LFb/v;->q(JLgi/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
