.class public final Lok/g;
.super Ljk/F;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:J

.field public final c:Lwk/C;


# direct methods
.method public constructor <init>(Ljava/lang/String;JLwk/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljk/F;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lok/g;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-wide p2, p0, Lok/g;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lok/g;->c:Lwk/C;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lok/g;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final c()Ljk/w;
    .locals 1

    .line 1
    iget-object p0, p0, Lok/g;->a:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 6
    .line 7
    invoke-static {p0}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final h()Lwk/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lok/g;->c:Lwk/C;

    .line 2
    .line 3
    return-object p0
.end method
