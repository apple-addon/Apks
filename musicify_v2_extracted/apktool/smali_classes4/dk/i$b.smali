.class public final Ldk/i$b;
.super Ldk/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldk/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final a:Ldk/i$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ldk/i$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ldk/i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ldk/i$b;->a:Ldk/i$b;

    .line 7
    .line 8
    return-void
.end method
