.class public final Lׅ/ev0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/pn1;


# instance fields
.field public A:Z

.field public final synthetic B:I

.field public final X:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;Z)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/ev0;->B:I

    iput-object p2, p0, Lׅ/ev0;->X:Ljava/lang/Object;

    iput-boolean p3, p0, Lׅ/ev0;->A:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, Lׅ/ev0;->B:I

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lׅ/ev0;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/graphics/Bitmap;Z)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/ev0;->B:I

    .line 63
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p2, p0, Lׅ/ev0;->A:Z

    iput-object p1, p0, Lׅ/ev0;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 17

    move-object/from16 v1, p0

    const/4 v0, 0x0

    iput v0, v1, Lׅ/ev0;->B:I

    .line 7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 8
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    if-eqz p2, :cond_1

    move-object/from16 v0, p2

    goto :goto_0

    :cond_1
    move-object/from16 v0, p1

    :goto_0
    if-eqz v0, :cond_15

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_2

    goto/16 :goto_e

    .line 10
    :cond_2
    new-instance v3, Lkotlin/text/Regex;

    const-string v4, "\u001f"

    .line 11
    invoke-static {v4}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v4

    invoke-direct {v3, v4}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 12
    invoke-virtual {v3, v0}, Lkotlin/text/Regex;->split(Ljava/lang/CharSequence;)Ljava/util/List;

    move-result-object v0

    const/4 v3, 0x0

    .line 13
    new-array v4, v3, [Ljava/lang/String;

    invoke-interface {v0, v4}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    .line 14
    check-cast v0, [Ljava/lang/String;

    .line 15
    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    .line 16
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    array-length v6, v0

    const/4 v7, 0x0

    const/4 v8, 0x0

    :goto_1
    const-string v9, "|"

    const/16 v10, 0x20

    const/4 v11, 0x1

    if-ge v7, v6, :cond_8

    aget-object v12, v0, v7

    .line 18
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v13

    if-nez v13, :cond_3

    goto :goto_4

    .line 19
    :cond_3
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v13

    invoke-virtual {v12, v13}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v13

    .line 20
    invoke-virtual {v12, v3}, Ljava/lang/String;->charAt(I)C

    move-result v14

    if-ne v14, v10, :cond_4

    const/4 v10, 0x1

    goto :goto_2

    :cond_4
    const/4 v10, 0x0

    .line 21
    :goto_2
    invoke-static {v12}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    if-nez v8, :cond_6

    .line 22
    const-string v8, "\\s*+$|\\s*"

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-nez v10, :cond_5

    const/16 v8, 0x2b

    .line 23
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    :cond_5
    const-string v8, "("

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_3

    .line 25
    :cond_6
    invoke-virtual {v4, v13}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7

    goto :goto_4

    .line 26
    :cond_7
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    :goto_3
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v4, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/4 v8, 0x1

    :goto_4
    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_8
    if-eqz v8, :cond_15

    .line 29
    const-string v0, ")\\s*+"

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    const-string v4, ""

    if-nez p3, :cond_9

    move-object v0, v4

    goto :goto_5

    :cond_9
    move-object/from16 v0, p3

    :goto_5
    new-instance v6, Lkotlin/text/Regex;

    const-string v7, "\\s*\\|\\s*"

    .line 31
    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v7

    invoke-direct {v6, v7}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 32
    invoke-virtual {v6, v0}, Lkotlin/text/Regex;->split(Ljava/lang/CharSequence;)Ljava/util/List;

    move-result-object v0

    .line 33
    new-array v6, v3, [Ljava/lang/String;

    invoke-interface {v0, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    .line 34
    check-cast v0, [Ljava/lang/String;

    .line 35
    new-instance v6, Ljava/util/HashSet;

    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    .line 36
    array-length v7, v0

    const/4 v8, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    :goto_6
    if-ge v8, v7, :cond_13

    aget-object v14, v0, v8

    .line 37
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v15

    sub-int/2addr v15, v11

    const/4 v2, 0x0

    const/16 v16, 0x0

    :goto_7
    if-gt v2, v15, :cond_f

    if-nez v16, :cond_a

    move v3, v2

    goto :goto_8

    :cond_a
    move v3, v15

    .line 38
    :goto_8
    invoke-virtual {v14, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    .line 39
    invoke-static {v3, v10}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    move-result v3

    if-gtz v3, :cond_b

    const/4 v3, 0x1

    goto :goto_9

    :cond_b
    const/4 v3, 0x0

    :goto_9
    if-nez v16, :cond_d

    if-nez v3, :cond_c

    const/4 v3, 0x0

    const/16 v16, 0x1

    goto :goto_7

    :cond_c
    add-int/lit8 v2, v2, 0x1

    :goto_a
    const/4 v3, 0x0

    goto :goto_7

    :cond_d
    if-nez v3, :cond_e

    goto :goto_b

    :cond_e
    add-int/lit8 v15, v15, -0x1

    goto :goto_a

    :cond_f
    :goto_b
    add-int/lit8 v15, v15, 0x1

    .line 40
    invoke-virtual {v14, v2, v15}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v2

    .line 41
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    .line 42
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_10

    goto :goto_d

    .line 43
    :cond_10
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    if-nez v13, :cond_11

    .line 44
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    const-string v12, "(?:\\G\\s*+("

    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v12, 0x1

    goto :goto_c

    .line 46
    :cond_11
    invoke-virtual {v6, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_12

    goto :goto_d

    .line 47
    :cond_12
    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    :goto_c
    invoke-static {v2}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 49
    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    invoke-virtual {v6, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :goto_d
    add-int/lit8 v8, v8, 0x1

    const/4 v3, 0x0

    goto :goto_6

    :cond_13
    if-eqz v12, :cond_14

    if-eqz v13, :cond_14

    .line 51
    const-string v0, "))?(?>"

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 53
    const-string v0, ")"

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    iput-boolean v11, v1, Lׅ/ev0;->A:Z

    move-object v5, v13

    .line 55
    :cond_14
    :try_start_0
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/16 v2, 0x42

    invoke-static {v0, v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v0

    .line 56
    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_f

    :catchall_0
    move-exception v0

    .line 57
    const-string v2, "MultiTagMatcher"

    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_15
    :goto_e
    const/4 v2, 0x0

    .line 58
    :goto_f
    iput-object v2, v1, Lׅ/ev0;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/ev0;)V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, Lׅ/ev0;->B:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iget-object v0, p1, Lׅ/ev0;->X:Ljava/lang/Object;

    check-cast v0, Ljava/util/regex/Matcher;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->pattern()Ljava/util/regex/Pattern;

    move-result-object v0

    const-string v1, ""

    invoke-virtual {v0, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-object v0, p0, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 6
    iget-boolean p1, p1, Lׅ/ev0;->A:Z

    iput-boolean p1, p0, Lׅ/ev0;->A:Z

    return-void
.end method

.method public constructor <init>(Lׅ/kx;Z)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lׅ/ev0;->B:I

    .line 59
    iput v0, p0, Lׅ/ev0;->B:I

    .line 60
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 61
    iput-object p1, p0, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 62
    iput-boolean p2, p0, Lׅ/ev0;->A:Z

    return-void
.end method


# virtual methods
.method public A(Ljava/lang/CharSequence;I)Z
    .locals 6

    .line 1
    if-eqz p1, :cond_6

    .line 2
    .line 3
    if-ltz p2, :cond_6

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    sub-int/2addr v0, p2

    .line 10
    if-ltz v0, :cond_6

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lׅ/kx;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lׅ/ev0;->В()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    const/4 v1, 0x2

    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, 0x2

    .line 30
    :goto_0
    const/4 v4, 0x1

    .line 31
    if-ge v2, p2, :cond_3

    .line 32
    .line 33
    if-ne v3, v1, :cond_3

    .line 34
    .line 35
    invoke-interface {p1, v2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-static {v3}, Ljava/lang/Character;->getDirectionality(C)B

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    sget-object v5, Lׅ/n02;->В:Lׅ/ev0;

    .line 44
    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    if-eq v3, v4, :cond_1

    .line 48
    .line 49
    if-eq v3, v1, :cond_1

    .line 50
    .line 51
    packed-switch v3, :pswitch_data_0

    .line 52
    .line 53
    .line 54
    const/4 v3, 0x2

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    :pswitch_0
    const/4 v3, 0x0

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    :pswitch_1
    const/4 v3, 0x1

    .line 59
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    if-eqz v3, :cond_5

    .line 63
    .line 64
    if-eq v3, v4, :cond_4

    .line 65
    .line 66
    invoke-virtual {p0}, Lׅ/ev0;->В()Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    return p1

    .line 71
    :cond_4
    return v0

    .line 72
    :cond_5
    return v4

    .line 73
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 74
    .line 75
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 76
    .line 77
    .line 78
    throw p1

    .line 79
    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public B()Landroid/content/SharedPreferences;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/ev0;->A:Z

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v0, Landroid/content/Context;

    .line 7
    .line 8
    const-string v1, "tracer-ru.rustore.sdk.pay"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public X([Z)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-boolean v1, p0, Lׅ/ev0;->A:Z

    .line 3
    .line 4
    aput-boolean v1, p1, v0

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Landroid/graphics/Bitmap;

    .line 9
    .line 10
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/ev0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-boolean v1, p0, Lׅ/ev0;->A:Z

    .line 16
    .line 17
    iget-object v2, p0, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, Ljava/util/regex/Matcher;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->pattern()Ljava/util/regex/Pattern;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const-string v2, ""

    .line 29
    .line 30
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v0, " mHasExceptions="

    .line 39
    .line 40
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v0, " pattern="

    .line 47
    .line 48
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    return-object v0

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public А()Z
    .locals 7

    .line 1
    iget-boolean v0, p0, Lׅ/ev0;->A:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    invoke-virtual {p0}, Lׅ/ev0;->B()Landroid/content/SharedPreferences;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const-string v3, "system.shutdown.until.ts"

    .line 29
    .line 30
    const-wide/high16 v4, -0x8000000000000000L

    .line 31
    .line 32
    invoke-interface {v2, v3, v4, v5}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    cmp-long v6, v0, v2

    .line 37
    .line 38
    if-gez v6, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {p0}, Lׅ/ev0;->B()Landroid/content/SharedPreferences;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const-string v3, "system.CRASH_REPORT.shutdown.until.ts"

    .line 46
    .line 47
    invoke-interface {v2, v3, v4, v5}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 48
    .line 49
    .line 50
    move-result-wide v2

    .line 51
    cmp-long v4, v0, v2

    .line 52
    .line 53
    if-gez v4, :cond_2

    .line 54
    .line 55
    :goto_0
    const/4 v0, 0x1

    .line 56
    return v0

    .line 57
    :cond_2
    :goto_1
    const/4 v0, 0x0

    .line 58
    return v0
.end method

.method public В()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/ev0;->A:Z

    .line 2
    .line 3
    return v0
.end method

.method public х(Ljava/lang/String;Lׅ/bx;)Z
    .locals 11

    .line 1
    invoke-virtual {p2}, Lׅ/bx;->clear()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/ev0;->X:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v0, Ljava/util/regex/Matcher;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_7

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 12
    .line 13
    .line 14
    iget-boolean v2, p0, Lׅ/ev0;->A:Z

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    const/4 v5, 0x1

    .line 22
    if-eqz v4, :cond_6

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->start()I

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    const/4 v7, -0x1

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    invoke-virtual {v0, v5}, Ljava/util/regex/Matcher;->start(I)I

    .line 36
    .line 37
    .line 38
    move-result v8

    .line 39
    invoke-virtual {v0, v5}, Ljava/util/regex/Matcher;->end(I)I

    .line 40
    .line 41
    .line 42
    move-result v9

    .line 43
    if-eq v8, v7, :cond_0

    .line 44
    .line 45
    if-eq v9, v7, :cond_0

    .line 46
    .line 47
    invoke-virtual {p1, v8, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {p2, v3}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    move v3, v9

    .line 55
    const/4 v8, 0x1

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    const/4 v8, 0x0

    .line 58
    :goto_1
    if-eqz v2, :cond_1

    .line 59
    .line 60
    const/4 v9, 0x2

    .line 61
    goto :goto_2

    .line 62
    :cond_1
    const/4 v9, 0x1

    .line 63
    :goto_2
    invoke-virtual {v0, v9}, Ljava/util/regex/Matcher;->start(I)I

    .line 64
    .line 65
    .line 66
    move-result v10

    .line 67
    invoke-virtual {v0, v9}, Ljava/util/regex/Matcher;->end(I)I

    .line 68
    .line 69
    .line 70
    move-result v9

    .line 71
    if-eq v10, v7, :cond_4

    .line 72
    .line 73
    if-eq v9, v7, :cond_4

    .line 74
    .line 75
    if-eqz v2, :cond_2

    .line 76
    .line 77
    if-eqz v8, :cond_2

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_2
    if-le v6, v3, :cond_3

    .line 81
    .line 82
    invoke-virtual {p1, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {p2, v3}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :cond_3
    :goto_3
    move v3, v4

    .line 90
    goto :goto_0

    .line 91
    :cond_4
    if-eqz v8, :cond_5

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_5
    if-le v6, v3, :cond_6

    .line 95
    .line 96
    invoke-virtual {p1, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p2, p1}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_6
    :goto_4
    iget p1, p2, Lׅ/bx;->A:I

    .line 104
    .line 105
    if-lez p1, :cond_7

    .line 106
    .line 107
    return v5

    .line 108
    :cond_7
    return v1
.end method
