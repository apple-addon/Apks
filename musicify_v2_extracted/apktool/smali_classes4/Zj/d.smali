.class public final LZj/d;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LUj/y;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LUj/y;

    .line 2
    .line 3
    const-string v1, "NO_OWNER"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LZj/d;->a:LUj/y;

    .line 9
    .line 10
    return-void
.end method

.method public static a()LZj/c;
    .locals 2

    .line 1
    new-instance v0, LZj/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LZj/c;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
