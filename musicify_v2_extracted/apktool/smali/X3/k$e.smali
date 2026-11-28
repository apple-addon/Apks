.class public final LX3/k$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/U$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX3/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# static fields
.field public static final a:LTf/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTf/r<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LX3/m;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LTf/s;->a(LTf/r;)LTf/r;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LX3/k$e;->a:LTf/r;

    .line 11
    .line 12
    return-void
.end method
