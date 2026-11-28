.class public final Lcom/apple/android/music/utils/j0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a()Ljava/lang/String;
    .locals 7

    .line 1
    const-string v0, "7.0.3"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/utils/j0;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v0, "1626"

    .line 8
    .line 9
    invoke-static {v0}, Lcom/apple/android/music/utils/j0;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    sget-object v0, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 14
    .line 15
    const-string v3, "RELEASE"

    .line 16
    .line 17
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Lcom/apple/android/music/utils/j0;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    sget-object v0, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 25
    .line 26
    const-string v4, "BRAND"

    .line 27
    .line 28
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, Lcom/apple/android/music/utils/j0;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 36
    .line 37
    const-string v5, "MODEL"

    .line 38
    .line 39
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v0}, Lcom/apple/android/music/utils/j0;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    sget-object v0, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 47
    .line 48
    const-string v6, "DEVICE"

    .line 49
    .line 50
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v0}, Lcom/apple/android/music/utils/j0;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    filled-new-array/range {v1 .. v6}, [Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const/4 v1, 0x6

    .line 62
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const-string v1, "version: %s (%s) | Android %s | brand: %s | model: %s | codename: %s"

    .line 67
    .line 68
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    const-string v1, "(function() { var androidRadio = document.getElementById(\'android\');if (androidRadio) {androidRadio.checked = true;}document.addEventListener(\'submit\', function(e) {var commentField = document.getElementById(\'feedback_comment\');if (!commentField) { return; }var config = \'"

    .line 73
    .line 74
    const-string v2, "\';if (commentField.value.indexOf(config) !== -1) { return; }commentField.value = commentField.value + \'\\n\' + config;}, true);var devicesClass = document.getElementsByClassName(\'form-group form-fieldset-group devices checkbox-group\');if (devicesClass && devicesClass.length > 0) {var grouping = devicesClass[0];grouping.style.display = \'none\';}})()"

    .line 75
    .line 76
    invoke-static {v1, v0, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    return-object v0
.end method

.method public static b(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "\\"

    .line 2
    .line 3
    const-string v1, "\\\\"

    .line 4
    .line 5
    invoke-static {p0, v0, v1}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "\'"

    .line 10
    .line 11
    const-string v1, "\\\'"

    .line 12
    .line 13
    invoke-static {p0, v0, v1}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
