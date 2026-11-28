.class public final LL0/v;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LL0/u;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LL0/t;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LL0/t;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, LK/o;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, v2}, LK/o;-><init>(I)V

    .line 11
    .line 12
    .line 13
    new-instance v2, LL0/u;

    .line 14
    .line 15
    invoke-direct {v2, v0, v1}, LL0/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    sput-object v2, LL0/v;->a:LL0/u;

    .line 19
    .line 20
    return-void
.end method
