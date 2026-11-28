.class public final LUf/I$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/I;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# static fields
.field public static final a:LUf/r0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/r0$a<",
            "LUf/I;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:LUf/r0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/r0$a<",
            "LUf/I;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "map"

    .line 2
    .line 3
    const-class v1, LUf/I;

    .line 4
    .line 5
    invoke-static {v1, v0}, LUf/r0;->a(Ljava/lang/Class;Ljava/lang/String;)LUf/r0$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, LUf/I$b;->a:LUf/r0$a;

    .line 10
    .line 11
    const-string v0, "size"

    .line 12
    .line 13
    invoke-static {v1, v0}, LUf/r0;->a(Ljava/lang/Class;Ljava/lang/String;)LUf/r0$a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, LUf/I$b;->b:LUf/r0$a;

    .line 18
    .line 19
    return-void
.end method
