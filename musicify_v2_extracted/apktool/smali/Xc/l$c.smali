.class public final LXc/l$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXc/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public a:Z

.field public final b:LXc/l$b;

.field public final c:Led/f;

.field public final d:LXc/l$c$a;


# direct methods
.method public constructor <init>(Led/f;LXc/l$b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LXc/l$c$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LXc/l$c$a;-><init>(LXc/l$c;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LXc/l$c;->d:LXc/l$c$a;

    .line 10
    .line 11
    iput-object p1, p0, LXc/l$c;->c:Led/f;

    .line 12
    .line 13
    iput-object p2, p0, LXc/l$c;->b:LXc/l$b;

    .line 14
    .line 15
    return-void
.end method
