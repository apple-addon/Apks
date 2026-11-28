.class public final Lce/n;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final b:Lge/b;


# instance fields
.field public final a:Lce/x;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "DiscoveryManager"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lce/n;->b:Lge/b;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lce/x;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lce/n;->a:Lce/x;

    .line 5
    .line 6
    return-void
.end method
