.class public final LPe/C;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lje/d;

.field public static final b:Lje/d;

.field public static final c:[Lje/d;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lje/d;

    .line 2
    .line 3
    const-string v1, "name_ulr_private"

    .line 4
    .line 5
    const-wide/16 v2, 0x1

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, v3}, Lje/d;-><init>(Ljava/lang/String;J)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lje/d;

    .line 11
    .line 12
    const-string v4, "name_sleep_segment_request"

    .line 13
    .line 14
    invoke-direct {v1, v4, v2, v3}, Lje/d;-><init>(Ljava/lang/String;J)V

    .line 15
    .line 16
    .line 17
    new-instance v4, Lje/d;

    .line 18
    .line 19
    const-string v5, "support_context_feature_id"

    .line 20
    .line 21
    invoke-direct {v4, v5, v2, v3}, Lje/d;-><init>(Ljava/lang/String;J)V

    .line 22
    .line 23
    .line 24
    sput-object v4, LPe/C;->a:Lje/d;

    .line 25
    .line 26
    new-instance v5, Lje/d;

    .line 27
    .line 28
    const-string v6, "get_current_location"

    .line 29
    .line 30
    invoke-direct {v5, v6, v2, v3}, Lje/d;-><init>(Ljava/lang/String;J)V

    .line 31
    .line 32
    .line 33
    sput-object v5, LPe/C;->b:Lje/d;

    .line 34
    .line 35
    new-instance v6, Lje/d;

    .line 36
    .line 37
    const-string v7, "get_last_activity_feature_id"

    .line 38
    .line 39
    invoke-direct {v6, v7, v2, v3}, Lje/d;-><init>(Ljava/lang/String;J)V

    .line 40
    .line 41
    .line 42
    filled-new-array {v0, v1, v4, v5, v6}, [Lje/d;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, LPe/C;->c:[Lje/d;

    .line 47
    .line 48
    return-void
.end method
