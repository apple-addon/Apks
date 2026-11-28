.class public final LWi/q$a;
.super LWi/q;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LWi/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final i:LWi/q;


# direct methods
.method public constructor <init>(LWi/q;)V
    .locals 1

    .line 1
    const-string v0, "elementType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LWi/q;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LWi/q$a;->i:LWi/q;

    .line 10
    .line 11
    return-void
.end method
