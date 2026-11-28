.class public final LO/F$a;
.super LO/F;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LO/F$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LO/F$a;

    .line 2
    .line 3
    invoke-direct {v0}, LO/F;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO/F$a;->a:LO/F$a;

    .line 7
    .line 8
    return-void
.end method
