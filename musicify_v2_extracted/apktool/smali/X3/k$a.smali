.class public final LX3/k$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX3/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LX3/o;

.field public c:LX3/k$f;

.field public d:Z

.field public e:LC3/Q;

.field public f:Z

.field public g:J

.field public final h:LX3/p;


# direct methods
.method public constructor <init>(Landroid/content/Context;LX3/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LX3/k$a;->a:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p2, p0, LX3/k$a;->b:LX3/o;

    .line 11
    .line 12
    const-wide/16 p1, 0x3a98

    .line 13
    .line 14
    iput-wide p1, p0, LX3/k$a;->g:J

    .line 15
    .line 16
    new-instance p1, LX3/p;

    .line 17
    .line 18
    invoke-direct {p1}, LX3/p;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LX3/k$a;->h:LX3/p;

    .line 22
    .line 23
    sget-object p1, LC3/j;->a:LC3/Q;

    .line 24
    .line 25
    iput-object p1, p0, LX3/k$a;->e:LC3/Q;

    .line 26
    .line 27
    return-void
.end method
