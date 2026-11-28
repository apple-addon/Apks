.class public final LO/l0$c;
.super LO/l0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final a:LO/l0$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LO/l0$c;

    .line 2
    .line 3
    invoke-direct {v0}, LO/l0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO/l0$c;->a:LO/l0$c;

    .line 7
    .line 8
    return-void
.end method
