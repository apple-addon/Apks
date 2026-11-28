.class public Lcom/sun/jersey/localization/Localizer;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final _locale:Ljava/util/Locale;

.field private final _resourceBundles:Ljava/util/HashMap;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/sun/jersey/localization/Localizer;-><init>(Ljava/util/Locale;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Locale;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/sun/jersey/localization/Localizer;->_locale:Ljava/util/Locale;

    .line 4
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/sun/jersey/localization/Localizer;->_resourceBundles:Ljava/util/HashMap;

    return-void
.end method

.method private getDefaultMessage(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-interface {p1}, Lcom/sun/jersey/localization/Localizable;->getKey()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, Lcom/sun/jersey/localization/Localizable;->getArguments()[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "[failed to localize] "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    const/16 v0, 0x28

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    :goto_0
    array-length v2, p1

    .line 31
    if-ge v0, v2, :cond_1

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    const-string v2, ", "

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    :cond_0
    aget-object v2, p1, v0

    .line 41
    .line 42
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    add-int/lit8 v0, v0, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/16 p1, 0x29

    .line 53
    .line 54
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    :cond_2
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    return-object p1
.end method


# virtual methods
.method public getLocale()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/localization/Localizer;->_locale:Ljava/util/Locale;

    .line 2
    .line 3
    return-object v0
.end method

.method public localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-interface {p1}, Lcom/sun/jersey/localization/Localizable;->getKey()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/sun/jersey/localization/Localizable;->NOT_LOCALIZABLE:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/sun/jersey/localization/Localizable;->getArguments()[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    aget-object p1, p1, v2

    .line 15
    .line 16
    check-cast p1, Ljava/lang/String;

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    invoke-interface {p1}, Lcom/sun/jersey/localization/Localizable;->getResourceBundleName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :try_start_0
    iget-object v3, p0, Lcom/sun/jersey/localization/Localizer;->_resourceBundles:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Ljava/util/ResourceBundle;
    :try_end_0
    .catch Ljava/util/MissingResourceException; {:try_start_0 .. :try_end_0} :catch_3

    .line 30
    .line 31
    if-nez v3, :cond_2

    .line 32
    .line 33
    :try_start_1
    iget-object v4, p0, Lcom/sun/jersey/localization/Localizer;->_locale:Ljava/util/Locale;

    .line 34
    .line 35
    invoke-static {v1, v4}, Ljava/util/ResourceBundle;->getBundle(Ljava/lang/String;Ljava/util/Locale;)Ljava/util/ResourceBundle;

    .line 36
    .line 37
    .line 38
    move-result-object v3
    :try_end_1
    .catch Ljava/util/MissingResourceException; {:try_start_1 .. :try_end_1} :catch_0

    .line 39
    goto :goto_0

    .line 40
    :catch_0
    const/16 v4, 0x2e

    .line 41
    .line 42
    :try_start_2
    invoke-virtual {v1, v4}, Ljava/lang/String;->lastIndexOf(I)I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    const/4 v5, -0x1

    .line 47
    if-eq v4, v5, :cond_1

    .line 48
    .line 49
    add-int/lit8 v4, v4, 0x1

    .line 50
    .line 51
    invoke-virtual {v1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3
    :try_end_2
    .catch Ljava/util/MissingResourceException; {:try_start_2 .. :try_end_2} :catch_3

    .line 55
    :try_start_3
    iget-object v4, p0, Lcom/sun/jersey/localization/Localizer;->_locale:Ljava/util/Locale;

    .line 56
    .line 57
    invoke-static {v3, v4}, Ljava/util/ResourceBundle;->getBundle(Ljava/lang/String;Ljava/util/Locale;)Ljava/util/ResourceBundle;

    .line 58
    .line 59
    .line 60
    move-result-object v3
    :try_end_3
    .catch Ljava/util/MissingResourceException; {:try_start_3 .. :try_end_3} :catch_1

    .line 61
    goto :goto_0

    .line 62
    :catch_1
    :try_start_4
    invoke-direct {p0, p1}, Lcom/sun/jersey/localization/Localizer;->getDefaultMessage(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    return-object p1

    .line 67
    :cond_1
    :goto_0
    iget-object v4, p0, Lcom/sun/jersey/localization/Localizer;->_resourceBundles:Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-virtual {v4, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    :cond_2
    if-nez v3, :cond_3

    .line 73
    .line 74
    invoke-direct {p0, p1}, Lcom/sun/jersey/localization/Localizer;->getDefaultMessage(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1
    :try_end_4
    .catch Ljava/util/MissingResourceException; {:try_start_4 .. :try_end_4} :catch_3

    .line 78
    return-object p1

    .line 79
    :cond_3
    const-string v1, "undefined"

    .line 80
    .line 81
    if-nez v0, :cond_4

    .line 82
    .line 83
    move-object v0, v1

    .line 84
    :cond_4
    :try_start_5
    invoke-virtual {v3, v0}, Ljava/util/ResourceBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0
    :try_end_5
    .catch Ljava/util/MissingResourceException; {:try_start_5 .. :try_end_5} :catch_2

    .line 88
    goto :goto_1

    .line 89
    :catch_2
    :try_start_6
    invoke-virtual {v3, v1}, Ljava/util/ResourceBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :goto_1
    invoke-interface {p1}, Lcom/sun/jersey/localization/Localizable;->getArguments()[Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    :goto_2
    array-length v3, v1

    .line 98
    if-ge v2, v3, :cond_6

    .line 99
    .line 100
    aget-object v3, v1, v2

    .line 101
    .line 102
    instance-of v4, v3, Lcom/sun/jersey/localization/Localizable;

    .line 103
    .line 104
    if-eqz v4, :cond_5

    .line 105
    .line 106
    check-cast v3, Lcom/sun/jersey/localization/Localizable;

    .line 107
    .line 108
    invoke-virtual {p0, v3}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    aput-object v3, v1, v2

    .line 113
    .line 114
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_6
    invoke-static {v0, v1}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1
    :try_end_6
    .catch Ljava/util/MissingResourceException; {:try_start_6 .. :try_end_6} :catch_3

    .line 121
    return-object p1

    .line 122
    :catch_3
    invoke-direct {p0, p1}, Lcom/sun/jersey/localization/Localizer;->getDefaultMessage(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    return-object p1
.end method
