.class public final Li3/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LD1/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LD1/b;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LD1/b;

    .line 2
    .line 3
    new-instance v1, LUj/A;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v1, v2, v3}, LUj/A;-><init>(IB)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1}, LD1/b;-><init>(LUj/A;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Li3/c;->a:LD1/b;

    .line 14
    .line 15
    return-void
.end method
