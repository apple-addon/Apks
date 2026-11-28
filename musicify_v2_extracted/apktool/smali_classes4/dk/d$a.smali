.class public final Ldk/d$a;
.super Ldk/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldk/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Ldk/d$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ldk/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ldk/d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ldk/d$a;->a:Ldk/d$a;

    .line 7
    .line 8
    return-void
.end method
