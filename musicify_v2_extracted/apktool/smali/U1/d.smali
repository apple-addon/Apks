.class public final LU1/d;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final c:LU1/d;

.field public static final d:LU1/d;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/Float;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LU1/d;

    .line 2
    .line 3
    const-string v1, "spread"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LU1/d;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LU1/d;->c:LU1/d;

    .line 9
    .line 10
    new-instance v0, LU1/d;

    .line 11
    .line 12
    const-string v1, "spread_inside"

    .line 13
    .line 14
    invoke-direct {v0, v1}, LU1/d;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LU1/d;->d:LU1/d;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU1/d;->a:Ljava/lang/String;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, LU1/d;->b:Ljava/lang/Float;

    .line 8
    .line 9
    return-void
.end method
