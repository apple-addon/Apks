.class public final LK3/M$d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK3/M;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final a:Lz3/r;

.field public final b:Lz3/r;

.field public final c:I

.field public final d:I

.field public final e:LK3/i$f;

.field public final f:LA3/k;


# direct methods
.method public constructor <init>(Lz3/r;Lz3/r;IILK3/i$f;LA3/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/M$d;->a:Lz3/r;

    .line 5
    .line 6
    iput-object p2, p0, LK3/M$d;->b:Lz3/r;

    .line 7
    .line 8
    iput p3, p0, LK3/M$d;->c:I

    .line 9
    .line 10
    iput p4, p0, LK3/M$d;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LK3/M$d;->e:LK3/i$f;

    .line 13
    .line 14
    iput-object p6, p0, LK3/M$d;->f:LA3/k;

    .line 15
    .line 16
    return-void
.end method

.method public static a(LK3/M$d;)Z
    .locals 1

    .line 1
    iget-object p0, p0, LK3/M$d;->a:Lz3/r;

    .line 2
    .line 3
    iget-object p0, p0, Lz3/r;->o:Ljava/lang/String;

    .line 4
    .line 5
    const-string v0, "audio/raw"

    .line 6
    .line 7
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
