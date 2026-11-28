.class public Lx7/f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx7/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx7/f;-><init>(Landroid/net/Uri;Lx7/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lx7/f;


# direct methods
.method public constructor <init>(Lx7/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx7/f$a;->a:Lx7/f;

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
    iget-object p1, p0, Lx7/f$a;->a:Lx7/f;

    .line 11
    .line 12
    invoke-static {p1, v1}, Lx7/f;->a(Lx7/f;Z)Z

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string v0, "no-store"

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
    iget-object p1, p0, Lx7/f$a;->a:Lx7/f;

    .line 25
    .line 26
    invoke-static {p1, v1}, Lx7/f;->b(Lx7/f;Z)Z

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-string v0, "max-age"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object p1, p0, Lx7/f$a;->a:Lx7/f;

    .line 39
    .line 40
    invoke-static {p2}, Lx7/a;->b(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    invoke-static {p1, p2}, Lx7/f;->c(Lx7/f;I)I

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const-string v0, "s-maxage"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    iget-object p1, p0, Lx7/f$a;->a:Lx7/f;

    .line 57
    .line 58
    invoke-static {p2}, Lx7/a;->b(Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    invoke-static {p1, p2}, Lx7/f;->d(Lx7/f;I)I

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    const-string p2, "public"

    .line 67
    .line 68
    invoke-virtual {p1, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    if-eqz p2, :cond_4

    .line 73
    .line 74
    iget-object p1, p0, Lx7/f$a;->a:Lx7/f;

    .line 75
    .line 76
    invoke-static {p1, v1}, Lx7/f;->e(Lx7/f;Z)Z

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_4
    const-string p2, "must-revalidate"

    .line 81
    .line 82
    invoke-virtual {p1, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_5

    .line 87
    .line 88
    iget-object p1, p0, Lx7/f$a;->a:Lx7/f;

    .line 89
    .line 90
    invoke-static {p1, v1}, Lx7/f;->f(Lx7/f;Z)Z

    .line 91
    .line 92
    .line 93
    :cond_5
    :goto_0
    return-void
.end method
