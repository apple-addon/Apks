.class public final synthetic Lׅ/z61;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/a71;


# instance fields
.field public final synthetic B:Lׅ/a71;

.field public final synthetic В:Lׅ/a71;


# direct methods
.method public synthetic constructor <init>(Lׅ/a71;Lׅ/a71;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/z61;->В:Lׅ/a71;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/z61;->B:Lׅ/a71;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final test(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/z61;->В:Lׅ/a71;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lׅ/a71;->test(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/z61;->B:Lׅ/a71;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Lׅ/a71;->test(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    return p1
.end method

.method public final В(Lׅ/a71;)Lׅ/z61;
    .locals 1

    .line 1
    new-instance v0, Lׅ/z61;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lׅ/z61;-><init>(Lׅ/a71;Lׅ/a71;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
