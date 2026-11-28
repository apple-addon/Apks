.class public final Ldk/i$a;
.super Ldk/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldk/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Ldk/i$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ldk/i$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ldk/i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ldk/i$a;->a:Ldk/i$a;

    .line 7
    .line 8
    return-void
.end method
