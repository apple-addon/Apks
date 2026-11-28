.class public final Lz3/w$d;
.super Lz3/w$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz3/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final r:Lz3/w$d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lz3/w$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lz3/w$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lz3/w$d;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 9
    .line 10
    .line 11
    sput-object v1, Lz3/w$d;->r:Lz3/w$d;

    .line 12
    .line 13
    return-void
.end method
