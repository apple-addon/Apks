.class public final La3/t;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LY2/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LY2/c$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LY2/c$a;

    .line 2
    .line 3
    const-string v1, "android.widget.extra.CHECKED"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LY2/c$a;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, La3/t;->a:LY2/c$a;

    .line 9
    .line 10
    return-void
.end method
