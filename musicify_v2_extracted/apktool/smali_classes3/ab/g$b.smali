.class public final Lab/g$b;
.super Lab/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lab/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final a:Lab/g$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lab/g$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lab/g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lab/g$b;->a:Lab/g$b;

    .line 7
    .line 8
    return-void
.end method
