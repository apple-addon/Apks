.class public final LQ8/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "HardwareIds"
    }
.end annotation


# instance fields
.field public final a:Lg7/d;

.field public final b:Lee/j;


# direct methods
.method public constructor <init>(Lg7/d;Lee/j;)V
    .locals 3

    .line 1
    const-string v0, "connector"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fpdiConnector"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LQ8/a;->a:Lg7/d;

    .line 15
    .line 16
    iput-object p2, p0, LQ8/a;->b:Lee/j;

    .line 17
    .line 18
    sget-object p0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 19
    .line 20
    const-string p2, "<this>"

    .line 21
    .line 22
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lg7/d;->b()Ljava/io/File;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADISetProvisioningPath(Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-static {v1}, LH1/a;->n(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADILoadLibraryWithPath(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-static {v1}, LH1/a;->n(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADISetProvisioningPath(Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-static {v0}, LH1/a;->n(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Lg7/d;->a()[B

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    array-length v1, v0

    .line 59
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADISetAndroidID([BI)I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    invoke-static {p0}, LH1/a;->n(I)V

    .line 64
    .line 65
    .line 66
    sget-object p0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 67
    .line 68
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Lg7/d;->a()[B

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1}, Lg7/d;->b()Ljava/io/File;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    array-length v2, v0

    .line 84
    invoke-virtual {p0, v0, v2}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlaySetAndroidID([BI)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    invoke-static {v0}, LH1/a;->n(I)V

    .line 89
    .line 90
    .line 91
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, v1}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayLoadLibraryWithPath(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    invoke-static {p0}, LH1/a;->n(I)V

    .line 99
    .line 100
    .line 101
    sget-object p0, Lcom/apple/android/music/foothill/javanative/KDInterfacePublic;->a:Lcom/apple/android/music/foothill/javanative/KDInterfacePublic$Companion;

    .line 102
    .line 103
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Lg7/d;->a()[B

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    array-length v0, p1

    .line 111
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/foothill/javanative/KDInterfacePublic$Companion;->KDSetAndroidID([BI)I

    .line 112
    .line 113
    .line 114
    move-result p0

    .line 115
    invoke-static {p0}, LH1/a;->n(I)V

    .line 116
    .line 117
    .line 118
    sget-object p0, Lcom/apple/android/music/foothill/javanative/FPDIInterface;->a:Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;

    .line 119
    .line 120
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method
