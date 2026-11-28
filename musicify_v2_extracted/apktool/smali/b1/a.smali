.class public final Lb1/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:LV0/g;

.field public b:LV0/b;

.field public c:LX0/e;

.field public d:J

.field public e:I

.field public final f:LX0/a;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LO1/n;->Ltr:LO1/n;

    .line 5
    .line 6
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    iput-wide v0, p0, Lb1/a;->d:J

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput v0, p0, Lb1/a;->e:I

    .line 12
    .line 13
    new-instance v0, LX0/a;

    .line 14
    .line 15
    invoke-direct {v0}, LX0/a;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lb1/a;->f:LX0/a;

    .line 19
    .line 20
    return-void
.end method
