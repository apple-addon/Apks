.class public final Lja/B0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "LAST_SEEN_NAVIGATION_TAB_IDENTIFIER"

    .line 2
    .line 3
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lja/B0;->a:LO2/e$a;

    .line 8
    .line 9
    const-string v0, "LAST_SEEN_NAVIGATION_TABS"

    .line 10
    .line 11
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lja/B0;->b:LO2/e$a;

    .line 16
    .line 17
    return-void
.end method
