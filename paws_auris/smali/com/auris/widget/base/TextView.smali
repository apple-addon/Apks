.class public Lcom/auris/widget/base/TextView;
.super Landroid/widget/TextView;
.source "_"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "AppCompatCustomView"
    }
.end annotation

.annotation runtime Landroid/widget/RemoteViews$RemoteView;
.end annotation


# instance fields
.field public B:Lׅ/c5;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "base.TextView"

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :try_start_0
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v3, 0x1a

    .line 10
    .line 11
    const v4, 0x1010084

    .line 12
    .line 13
    .line 14
    if-ge v2, v3, :cond_0

    .line 15
    .line 16
    invoke-static {p0, p1, p2, v4}, Lׅ/w02;->В(Landroid/widget/TextView;Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {p0, p1, p2, v4}, Lׅ/w02;->B(Landroid/widget/TextView;Landroid/content/Context;Landroid/util/AttributeSet;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {v0, p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 31
    .line 32
    .line 33
    :goto_1
    :try_start_1
    iget-object p1, p0, Lcom/auris/widget/base/TextView;->B:Lׅ/c5;

    .line 34
    .line 35
    if-nez p1, :cond_1

    .line 36
    .line 37
    new-instance p1, Lׅ/c5;

    .line 38
    .line 39
    const/4 p2, 0x1

    .line 40
    invoke-direct {p1, p0, p2}, Lׅ/c5;-><init>(Landroid/widget/TextView;Z)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/auris/widget/base/TextView;->B:Lׅ/c5;

    .line 44
    .line 45
    :cond_1
    iget-object p1, p0, Lcom/auris/widget/base/TextView;->B:Lׅ/c5;

    .line 46
    .line 47
    iget-object p1, p1, Lׅ/c5;->A:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, Lׅ/lp1;

    .line 50
    .line 51
    invoke-virtual {p1}, Lׅ/lp1;->k()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :catchall_1
    move-exception p1

    .line 56
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {v0, p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 61
    .line 62
    .line 63
    :goto_2
    return-void
.end method


# virtual methods
.method public final setAllCaps(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/auris/widget/base/TextView;->B:Lׅ/c5;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lׅ/c5;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, p0, v1}, Lׅ/c5;-><init>(Landroid/widget/TextView;Z)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/auris/widget/base/TextView;->B:Lׅ/c5;

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/base/TextView;->B:Lׅ/c5;

    .line 17
    .line 18
    iget-object v0, v0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lׅ/lp1;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lׅ/lp1;->i(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/4 v0, 0x0

    .line 32
    const-string v1, "base.TextView"

    .line 33
    .line 34
    invoke-static {v1, p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final setFilters([Landroid/text/InputFilter;)V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auris/widget/base/TextView;->B:Lׅ/c5;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/c5;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, p0, v1}, Lׅ/c5;-><init>(Landroid/widget/TextView;Z)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auris/widget/base/TextView;->B:Lׅ/c5;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/base/TextView;->B:Lׅ/c5;

    .line 14
    .line 15
    iget-object v0, v0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lׅ/lp1;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lׅ/lp1;->р([Landroid/text/InputFilter;)[Landroid/text/InputFilter;

    .line 20
    .line 21
    .line 22
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x0

    .line 30
    const-string v2, "base.TextView"

    .line 31
    .line 32
    invoke-static {v2, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 33
    .line 34
    .line 35
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/TextView;->setFilters([Landroid/text/InputFilter;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
