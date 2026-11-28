.class public Lx7/d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx7/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx7/d;-><init>(Landroid/net/Uri;Lx7/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lx7/d;


# direct methods
.method public constructor <init>(Lx7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx7/d$a;->a:Lx7/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "no-cache"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lx7/d$a;->a:Lx7/d;

    .line 11
    .line 12
    invoke-static {p1, v1}, Lx7/d;->a(Lx7/d;Z)Z

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string v0, "max-age"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lx7/d$a;->a:Lx7/d;

    .line 25
    .line 26
    invoke-static {p2}, Lx7/a;->b(Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    invoke-static {p1, p2}, Lx7/d;->b(Lx7/d;I)I

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const-string v0, "max-stale"

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    iget-object p1, p0, Lx7/d$a;->a:Lx7/d;

    .line 43
    .line 44
    invoke-static {p2}, Lx7/a;->b(Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    invoke-static {p1, p2}, Lx7/d;->c(Lx7/d;I)I

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const-string v0, "min-fresh"

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    iget-object p1, p0, Lx7/d$a;->a:Lx7/d;

    .line 61
    .line 62
    invoke-static {p2}, Lx7/a;->b(Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    invoke-static {p1, p2}, Lx7/d;->d(Lx7/d;I)I

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    const-string p2, "only-if-cached"

    .line 71
    .line 72
    invoke-virtual {p1, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    iget-object p1, p0, Lx7/d$a;->a:Lx7/d;

    .line 79
    .line 80
    invoke-static {p1, v1}, Lx7/d;->e(Lx7/d;Z)Z

    .line 81
    .line 82
    .line 83
    :cond_4
    :goto_0
    return-void
.end method
