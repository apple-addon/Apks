.class public Lcom/auraudio/music/Activity/UsbHidActivity$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/UsbHidActivity;->V3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbHidActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$j;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Activity/UsbHidActivity$j;->b(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->Q3(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onSuccess([B)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$j;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->H3(Lcom/auraudio/music/Activity/UsbHidActivity;)LZ6/n;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LZ6/n;->v0()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$j;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->L3(Lcom/auraudio/music/Activity/UsbHidActivity;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v3, "getFunctionFeatures(): usbdev name:"

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget-object v3, p0, Lcom/auraudio/music/Activity/UsbHidActivity$j;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 28
    .line 29
    invoke-static {v3}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-object v3, v3, Lcom/auraudio/music/Activity/UsbHidActivity$m;->a:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v3, ", features:"

    .line 39
    .line 40
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v3, ", protocol:"

    .line 47
    .line 48
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-object v3, p0, Lcom/auraudio/music/Activity/UsbHidActivity$j;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 52
    .line 53
    invoke-static {v3}, Lcom/auraudio/music/Activity/UsbHidActivity;->H3(Lcom/auraudio/music/Activity/UsbHidActivity;)LZ6/n;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v3}, LZ6/n;->P0()Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-static {p1, v2}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-wide/16 v2, 0x0

    .line 72
    .line 73
    cmp-long p1, v2, v0

    .line 74
    .line 75
    if-eqz p1, :cond_0

    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$j;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iget-object p1, p1, Lcom/auraudio/music/Activity/UsbHidActivity$m;->a:Ljava/lang/String;

    .line 84
    .line 85
    const-string v2, "fc5"

    .line 86
    .line 87
    invoke-virtual {p1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-nez p1, :cond_0

    .line 92
    .line 93
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$j;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 94
    .line 95
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/Activity/UsbHidActivity;->P3(Lcom/auraudio/music/Activity/UsbHidActivity;J)J

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$j;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 99
    .line 100
    new-instance v0, Lcom/auraudio/music/Activity/w4;

    .line 101
    .line 102
    invoke-direct {v0, p1}, Lcom/auraudio/music/Activity/w4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 106
    .line 107
    .line 108
    :cond_0
    return-void
.end method
