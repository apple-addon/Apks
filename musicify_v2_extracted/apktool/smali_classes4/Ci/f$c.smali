.class public final LCi/f$c;
.super LCi/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LCi/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final c:LCi/f$c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LCi/f$c;

    .line 2
    .line 3
    sget-object v1, LBi/s;->i:Ldj/c;

    .line 4
    .line 5
    const-string v2, "KSuspendFunction"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, LCi/f;-><init>(Ldj/c;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LCi/f$c;->c:LCi/f$c;

    .line 11
    .line 12
    return-void
.end method
