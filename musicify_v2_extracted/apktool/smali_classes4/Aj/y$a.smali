.class public final LAj/y$a;
.super LAj/y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAj/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final c:LAj/y$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LAj/y$a;

    .line 2
    .line 3
    sget-object v1, LAj/x;->a:LAj/x;

    .line 4
    .line 5
    const-string v2, "Boolean"

    .line 6
    .line 7
    invoke-direct {v0, v2, v1}, LAj/y;-><init>(Ljava/lang/String;Loi/l;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LAj/y$a;->c:LAj/y$a;

    .line 11
    .line 12
    return-void
.end method
