.class public final Ldk/c$a;
.super Ldk/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldk/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Ldk/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ldk/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ldk/i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ldk/c$a;->a:Ldk/c$a;

    .line 7
    .line 8
    return-void
.end method
