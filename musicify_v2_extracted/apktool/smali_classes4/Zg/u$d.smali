.class public final LZg/u$d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZg/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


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


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "session_id"

    .line 2
    .line 3
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LZg/u$d;->a:LO2/e$a;

    .line 8
    .line 9
    return-void
.end method
