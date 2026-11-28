.class public final LO/l0$a;
.super LO/l0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LO/l0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LO/l0$a;

    .line 2
    .line 3
    invoke-direct {v0}, LO/l0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO/l0$a;->a:LO/l0$a;

    .line 7
    .line 8
    return-void
.end method
