.class public final Lnd/i$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnd/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lnd/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lnd/i;

    .line 2
    .line 3
    invoke-direct {v0}, Lnd/i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lnd/i$a;->a:Lnd/i;

    .line 7
    .line 8
    return-void
.end method
