.class public final LTf/p;
.super LTf/q$b;
.source "MusicApp"


# instance fields
.field public final synthetic g:LTf/q$a;


# direct methods
.method public constructor <init>(LTf/q$a;LTf/q;Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, LTf/p;->g:LTf/q$a;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, LTf/q$b;-><init>(LTf/q;Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(I)I
    .locals 0

    .line 1
    iget-object p0, p0, LTf/p;->g:LTf/q$a;

    .line 2
    .line 3
    iget-object p0, p0, LTf/q$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    add-int/2addr p0, p1

    .line 10
    return p0
.end method

.method public final b(I)I
    .locals 6

    .line 1
    iget-object v0, p0, LTf/p;->g:LTf/q$a;

    .line 2
    .line 3
    iget-object v1, v0, LTf/q$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object p0, p0, LTf/q$b;->c:Ljava/lang/CharSequence;

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    sub-int/2addr v2, v1

    .line 16
    :goto_0
    if-gt p1, v2, :cond_2

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_1
    if-ge v3, v1, :cond_1

    .line 20
    .line 21
    add-int v4, v3, p1

    .line 22
    .line 23
    invoke-interface {p0, v4}, Ljava/lang/CharSequence;->charAt(I)C

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    iget-object v5, v0, LTf/q$a;->a:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v5, v3}, Ljava/lang/String;->charAt(I)C

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eq v4, v5, :cond_0

    .line 34
    .line 35
    add-int/lit8 p1, p1, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    return p1

    .line 42
    :cond_2
    const/4 p0, -0x1

    .line 43
    return p0
.end method
