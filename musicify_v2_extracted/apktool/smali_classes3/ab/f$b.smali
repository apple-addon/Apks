.class public final Lab/f$b;
.super Lab/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lab/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final a:Lab/f$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lab/f$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lab/f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lab/f$b;->a:Lab/f$b;

    .line 7
    .line 8
    return-void
.end method
