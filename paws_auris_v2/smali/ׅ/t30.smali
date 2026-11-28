.class public final Lׅ/t30;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Lׅ/ka1;

.field public static final В:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    sput-boolean v0, Lׅ/t30;->В:Z

    .line 11
    .line 12
    new-instance v0, Lׅ/b0;

    .line 13
    .line 14
    const/4 v1, 0x7

    .line 15
    invoke-direct {v0, v1}, Lׅ/b0;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lׅ/t30;->B:Lׅ/ka1;

    .line 23
    .line 24
    return-void
.end method

.method public static B(I)Landroid/text/style/LeadingMarginSpan$Standard;
    .locals 2

    .line 1
    new-instance v0, Landroid/text/style/LeadingMarginSpan$Standard;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, p0}, Landroid/text/style/LeadingMarginSpan$Standard;-><init>(II)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static В(Landroid/content/Context;IZ)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    sget-object p1, Lׅ/t30;->B:Lׅ/ka1;

    .line 9
    .line 10
    invoke-virtual {p1}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/util/regex/Matcher;

    .line 15
    .line 16
    invoke-virtual {p1, p0}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const-string p1, ""

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
