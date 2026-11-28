.class public final LK3/i$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK3/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK3/i$c$a;
    }
.end annotation


# instance fields
.field public final a:Z

.field public final b:Z

.field public final c:Z

.field public final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LK3/i$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, LK3/i$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LK3/i$c$a;->a()LK3/i$c;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LK3/i$c$a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p1, LK3/i$c$a;->a:Z

    .line 5
    .line 6
    iput-boolean v0, p0, LK3/i$c;->a:Z

    .line 7
    .line 8
    iget-boolean v0, p1, LK3/i$c$a;->b:Z

    .line 9
    .line 10
    iput-boolean v0, p0, LK3/i$c;->b:Z

    .line 11
    .line 12
    iget-boolean v0, p1, LK3/i$c$a;->c:Z

    .line 13
    .line 14
    iput-boolean v0, p0, LK3/i$c;->c:Z

    .line 15
    .line 16
    iget p1, p1, LK3/i$c$a;->d:I

    .line 17
    .line 18
    iput p1, p0, LK3/i$c;->d:I

    .line 19
    .line 20
    return-void
.end method
