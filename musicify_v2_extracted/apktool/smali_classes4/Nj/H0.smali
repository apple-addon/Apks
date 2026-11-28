.class public final LNj/H0;
.super LNj/w0;
.source "MusicApp"


# instance fields
.field public final e:LNj/l;


# direct methods
.method public constructor <init>(LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LNj/w0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LNj/H0;->e:LNj/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    iget-object p0, p0, LNj/H0;->e:LNj/l;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
