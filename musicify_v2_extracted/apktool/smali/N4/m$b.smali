.class public final LN4/m$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:LN4/m;

.field public final b:LN4/m$a;

.field public c:LN4/l;

.field public d:I

.field public e:J


# direct methods
.method public constructor <init>(LN4/m;LN4/m$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN4/m$b;->a:LN4/m;

    .line 5
    .line 6
    iput-object p2, p0, LN4/m$b;->b:LN4/m$a;

    .line 7
    .line 8
    sget-object p1, LN4/l;->c:LN4/l;

    .line 9
    .line 10
    iput-object p1, p0, LN4/m$b;->c:LN4/l;

    .line 11
    .line 12
    return-void
.end method
