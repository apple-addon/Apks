.class public final LRi/C$b$b;
.super LRi/C$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRi/C$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final a:LRi/C$b$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LRi/C$b$b;

    .line 2
    .line 3
    invoke-direct {v0}, LRi/C$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LRi/C$b$b;->a:LRi/C$b$b;

    .line 7
    .line 8
    return-void
.end method
