.class public final Lw1/E;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lw1/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw1/K<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Lw1/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw1/K<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lw1/K;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v2, Lw1/E$b;->a:Lw1/E$b;

    .line 5
    .line 6
    const-string v3, "TestTagsAsResourceId"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lw1/K;-><init>(Ljava/lang/String;ZLoi/p;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lw1/E;->a:Lw1/K;

    .line 12
    .line 13
    new-instance v0, Lw1/K;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    sget-object v2, Lw1/E$a;->a:Lw1/E$a;

    .line 17
    .line 18
    const-string v3, "AccessibilityClassName"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lw1/K;-><init>(Ljava/lang/String;ZLoi/p;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lw1/E;->b:Lw1/K;

    .line 24
    .line 25
    return-void
.end method
