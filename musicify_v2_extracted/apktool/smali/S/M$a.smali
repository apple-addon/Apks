.class public final LS/M$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS/M;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Lm1/Z;

.field public final b:Lm1/y0;

.field public final c:J

.field public d:Z


# direct methods
.method public constructor <init>(Lm1/Z;Lm1/y0;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/M$a;->a:Lm1/Z;

    .line 5
    .line 6
    iput-object p2, p0, LS/M$a;->b:Lm1/y0;

    .line 7
    .line 8
    iput-wide p3, p0, LS/M$a;->c:J

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, LS/M$a;->d:Z

    .line 12
    .line 13
    return-void
.end method
