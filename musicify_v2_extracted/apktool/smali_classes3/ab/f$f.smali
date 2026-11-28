.class public final Lab/f$f;
.super Lab/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lab/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation


# static fields
.field public static final a:Lab/f$f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lab/f$f;

    .line 2
    .line 3
    invoke-direct {v0}, Lab/f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lab/f$f;->a:Lab/f$f;

    .line 7
    .line 8
    return-void
.end method
