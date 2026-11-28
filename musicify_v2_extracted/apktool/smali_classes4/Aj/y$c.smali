.class public final LAj/y$c;
.super LAj/y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAj/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final c:LAj/y$c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LAj/y$c;

    .line 2
    .line 3
    sget-object v1, LAj/A;->a:LAj/A;

    .line 4
    .line 5
    const-string v2, "Unit"

    .line 6
    .line 7
    invoke-direct {v0, v2, v1}, LAj/y;-><init>(Ljava/lang/String;Loi/l;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LAj/y$c;->c:LAj/y$c;

    .line 11
    .line 12
    return-void
.end method
