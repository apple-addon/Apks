.class public final Lׅ/jj0;
.super Lׅ/kl0;
.source "_"


# instance fields
.field public final O:Ljava/util/ArrayList;

.field public final о:I


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;)V
    .locals 7

    .line 1
    sget-object v2, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 2
    .line 3
    const/4 v6, -0x1

    .line 4
    const/4 v4, -0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    move-object v0, p0

    .line 9
    invoke-direct/range {v0 .. v6}, Lׅ/kl0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lׅ/jj0;->O:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iput p1, v0, Lׅ/jj0;->о:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/jj0;->о:I

    .line 2
    .line 3
    return v0
.end method
