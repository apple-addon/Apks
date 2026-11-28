.class public final LKf/o;
.super LLf/c;
.source "MusicApp"


# instance fields
.field public final f:LMe/d;

.field public final g:LVe/l;

.field public final synthetic h:LKf/p;


# direct methods
.method public constructor <init>(LKf/p;LVe/l;)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKf/o;->h:LKf/p;

    .line 5
    .line 6
    const-string p1, "com.google.android.play.agesignals.protocol.IAgeSignalsServiceCallback"

    .line 7
    .line 8
    invoke-direct {p0, p1}, LMe/b;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p1, LMe/d;

    .line 12
    .line 13
    const-string v0, "OnCheckAgeSignalsCallback"

    .line 14
    .line 15
    invoke-direct {p1, v0}, LMe/d;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LKf/o;->f:LMe/d;

    .line 19
    .line 20
    iput-object p2, p0, LKf/o;->g:LVe/l;

    .line 21
    .line 22
    return-void
.end method
