.class public abstract Lׅ/j90;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static В:Ljava/util/Formatter;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lׅ/j90;->В()Ljava/util/Formatter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lׅ/j90;->В:Ljava/util/Formatter;

    .line 6
    .line 7
    return-void
.end method

.method public static В()Ljava/util/Formatter;
    .locals 3

    .line 1
    sget-object v0, Lׅ/j90;->В:Ljava/util/Formatter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/Formatter;->locale()Ljava/util/Locale;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    :cond_0
    new-instance v0, Ljava/util/Formatter;

    .line 16
    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const/16 v2, 0x80

    .line 20
    .line 21
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/util/Formatter;-><init>(Ljava/lang/Appendable;)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/j90;->В:Ljava/util/Formatter;

    .line 28
    .line 29
    :cond_1
    sget-object v0, Lׅ/j90;->В:Ljava/util/Formatter;

    .line 30
    .line 31
    return-object v0
.end method
