.class public final LNj/h0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LUj/y;

.field public static final b:LUj/y;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LUj/y;

    .line 2
    .line 3
    const-string v1, "REMOVED_TASK"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LNj/h0;->a:LUj/y;

    .line 9
    .line 10
    new-instance v0, LUj/y;

    .line 11
    .line 12
    const-string v1, "CLOSED_EMPTY"

    .line 13
    .line 14
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LNj/h0;->b:LUj/y;

    .line 18
    .line 19
    return-void
.end method
