.class public final Lz3/n$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz3/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:J

.field public d:J

.field public e:J

.field public f:J

.field public g:Ljava/util/AbstractCollection;

.field public h:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz3/n$a;->a:Ljava/lang/String;

    .line 5
    .line 6
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    iput-wide v0, p0, Lz3/n$a;->c:J

    .line 12
    .line 13
    iput-wide v0, p0, Lz3/n$a;->d:J

    .line 14
    .line 15
    iput-wide v0, p0, Lz3/n$a;->e:J

    .line 16
    .line 17
    iput-wide v0, p0, Lz3/n$a;->f:J

    .line 18
    .line 19
    sget-object p1, LUf/E;->b:LUf/E$b;

    .line 20
    .line 21
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 22
    .line 23
    iput-object p1, p0, Lz3/n$a;->g:Ljava/util/AbstractCollection;

    .line 24
    .line 25
    return-void
.end method
