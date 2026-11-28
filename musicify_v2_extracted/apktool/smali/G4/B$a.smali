.class public final LG4/B$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG4/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LG4/l;

.field public final b:LC3/U;

.field public final c:LC3/I;

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:J


# direct methods
.method public constructor <init>(LG4/l;LC3/U;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG4/B$a;->a:LG4/l;

    .line 5
    .line 6
    iput-object p2, p0, LG4/B$a;->b:LC3/U;

    .line 7
    .line 8
    new-instance p1, LC3/I;

    .line 9
    .line 10
    const/16 p2, 0x40

    .line 11
    .line 12
    new-array v0, p2, [B

    .line 13
    .line 14
    invoke-direct {p1, v0, p2}, LC3/I;-><init>([BI)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, LG4/B$a;->c:LC3/I;

    .line 18
    .line 19
    return-void
.end method
