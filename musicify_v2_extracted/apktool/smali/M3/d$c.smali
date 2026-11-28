.class public final LM3/d$c;
.super LM3/d$f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final x:Z

.field public final y:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LM3/d$e;JIJLz3/p;Ljava/lang/String;Ljava/lang/String;JJZZZ)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p15}, LM3/d$f;-><init>(Ljava/lang/String;LM3/d$e;JIJLz3/p;Ljava/lang/String;Ljava/lang/String;JJZ)V

    .line 2
    .line 3
    .line 4
    move/from16 p1, p16

    .line 5
    .line 6
    iput-boolean p1, p0, LM3/d$c;->x:Z

    .line 7
    .line 8
    move/from16 p1, p17

    .line 9
    .line 10
    iput-boolean p1, p0, LM3/d$c;->y:Z

    .line 11
    .line 12
    return-void
.end method
