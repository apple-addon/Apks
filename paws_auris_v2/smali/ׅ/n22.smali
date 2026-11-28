.class public Lׅ/n22;
.super Lׅ/af;
.source "_"

# interfaces
.implements Lׅ/uc;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[I)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lׅ/af;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[I)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-object p2, p1, Lׅ/md;->O:Lׅ/ld;

    .line 6
    .line 7
    check-cast p2, Lׅ/tc;

    .line 8
    .line 9
    const/4 p3, 0x0

    .line 10
    iput p3, p2, Lׅ/ld;->X:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public G()Lׅ/tc;
    .locals 1

    .line 1
    new-instance v0, Lׅ/tc;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/tc;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic с()Lׅ/ld;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/n22;->G()Lׅ/tc;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
