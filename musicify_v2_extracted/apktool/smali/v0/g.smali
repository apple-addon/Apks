.class public final Lv0/g;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LI/R0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/R0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LI/R0;

    .line 2
    .line 3
    sget-object v1, LI/D;->d:LI/C;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/16 v3, 0xf

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LI/R0;-><init>(ILI/B;I)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lv0/g;->a:LI/R0;

    .line 12
    .line 13
    return-void
.end method
