.class public LR3/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final a:LV3/v;


# direct methods
.method public constructor <init>(LV3/v;)V
    .locals 0
    .annotation runtime Lv3/k;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/a;->a:LV3/v;

    .line 5
    .line 6
    return-void
.end method

.method public static a()LG3/m;
    .locals 3

    .line 1
    sget-object v0, LV3/n;->d:LV3/n;

    .line 2
    .line 3
    invoke-virtual {v0}, LV3/n;->L()LV3/v;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "type"

    .line 8
    .line 9
    const-string v2, "any"

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, LV3/v;->X1(Ljava/lang/String;Ljava/lang/String;)LV3/v;

    .line 12
    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public b()LV3/v;
    .locals 1
    .annotation runtime Lv3/I;
    .end annotation

    .line 1
    iget-object v0, p0, LR3/a;->a:LV3/v;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    instance-of v2, p1, LR3/a;

    .line 10
    .line 11
    if-nez v2, :cond_2

    .line 12
    .line 13
    return v1

    .line 14
    :cond_2
    check-cast p1, LR3/a;

    .line 15
    .line 16
    iget-object v2, p0, LR3/a;->a:LV3/v;

    .line 17
    .line 18
    if-nez v2, :cond_4

    .line 19
    .line 20
    iget-object p1, p1, LR3/a;->a:LV3/v;

    .line 21
    .line 22
    if-nez p1, :cond_3

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_3
    const/4 v0, 0x0

    .line 26
    :goto_0
    return v0

    .line 27
    :cond_4
    iget-object p1, p1, LR3/a;->a:LV3/v;

    .line 28
    .line 29
    invoke-virtual {v2, p1}, LV3/v;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LR3/a;->a:LV3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LV3/v;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LR3/a;->a:LV3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LV3/b;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
