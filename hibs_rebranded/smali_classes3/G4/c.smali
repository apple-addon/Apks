.class public LG4/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Landroid/widget/Toast;

.field public static b:J

.field public static c:J

.field public static d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static b(Landroid/content/Context;Ljava/lang/String;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-object v0, LG4/c;->a:Landroid/widget/Toast;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sput-object p0, LG4/c;->a:Landroid/widget/Toast;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    sput-wide v0, LG4/c;->b:J

    .line 23
    .line 24
    sput-object p1, LG4/c;->d:Ljava/lang/String;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    sput-wide v0, LG4/c;->c:J

    .line 32
    .line 33
    sget-object p0, LG4/c;->d:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    sget-wide p0, LG4/c;->c:J

    .line 42
    .line 43
    sget-wide v0, LG4/c;->b:J

    .line 44
    .line 45
    sub-long/2addr p0, v0

    .line 46
    const-wide/16 v0, 0x0

    .line 47
    .line 48
    cmp-long v2, p0, v0

    .line 49
    .line 50
    if-lez v2, :cond_3

    .line 51
    .line 52
    sget-object p0, LG4/c;->a:Landroid/widget/Toast;

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    sput-object p1, LG4/c;->d:Ljava/lang/String;

    .line 59
    .line 60
    sget-object p0, LG4/c;->a:Landroid/widget/Toast;

    .line 61
    .line 62
    invoke-virtual {p0, p1}, Landroid/widget/Toast;->setText(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    sget-object p0, LG4/c;->a:Landroid/widget/Toast;

    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 68
    .line 69
    .line 70
    :cond_3
    :goto_0
    sget-wide p0, LG4/c;->c:J

    .line 71
    .line 72
    sput-wide p0, LG4/c;->b:J

    .line 73
    .line 74
    return-void
.end method
