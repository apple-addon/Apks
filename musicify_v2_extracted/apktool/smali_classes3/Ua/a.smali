.class public final LUa/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "LV0/y;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LUa/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LUa/a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LUa/a;->a:LUa/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    sget-wide v0, LV0/y;->h:J

    .line 2
    .line 3
    new-instance p0, LV0/y;

    .line 4
    .line 5
    invoke-direct {p0, v0, v1}, LV0/y;-><init>(J)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
