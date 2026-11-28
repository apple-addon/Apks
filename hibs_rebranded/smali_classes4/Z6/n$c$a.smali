.class public LZ6/n$c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n$c;->onSuccess()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/n$c;


# direct methods
.method public constructor <init>(LZ6/n$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n$c$a;->a:LZ6/n$c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "UsbHidDeviceManager"

    .line 2
    .line 3
    const-string v1, "writeContrlData onFailed: "

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LZ6/n$c$a;->a:LZ6/n$c;

    .line 9
    .line 10
    iget-object v0, v0, LZ6/n$c;->a:LZ6/d;

    .line 11
    .line 12
    invoke-interface {v0, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LZ6/n$c$a;->a:LZ6/n$c;

    .line 16
    .line 17
    iget v0, p1, LZ6/n$c;->b:I

    .line 18
    .line 19
    if-lez v0, :cond_0

    .line 20
    .line 21
    iget-object v1, p1, LZ6/n$c;->c:LZ6/n;

    .line 22
    .line 23
    add-int/lit8 v0, v0, -0x1

    .line 24
    .line 25
    iget-object p1, p1, LZ6/n$c;->a:LZ6/d;

    .line 26
    .line 27
    invoke-virtual {v1, v0, p1}, LZ6/n;->G0(ILZ6/d;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object p1, p1, LZ6/n$c;->c:LZ6/n;

    .line 32
    .line 33
    const-string v0, ""

    .line 34
    .line 35
    invoke-static {p1, v0}, LZ6/n;->o(LZ6/n;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void
.end method

.method public onSuccess([B)V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/lang/String;-><init>([B)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "###versionStr:"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :try_start_0
    const-string v1, "\"\\d+\":\"(.*?)\""

    .line 27
    .line 28
    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->find()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    iget-object v2, p0, LZ6/n$c$a;->a:LZ6/n$c;

    .line 43
    .line 44
    iget-object v2, v2, LZ6/n$c;->c:LZ6/n;

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    invoke-virtual {v1, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v2, v1}, LZ6/n;->o(LZ6/n;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception v1

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    iget-object v1, p0, LZ6/n$c$a;->a:LZ6/n$c;

    .line 58
    .line 59
    iget-object v1, v1, LZ6/n$c;->c:LZ6/n;

    .line 60
    .line 61
    invoke-static {v1, v0}, LZ6/n;->o(LZ6/n;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    :goto_0
    iget-object v1, p0, LZ6/n$c$a;->a:LZ6/n$c;

    .line 65
    .line 66
    iget-object v1, v1, LZ6/n$c;->c:LZ6/n;

    .line 67
    .line 68
    invoke-static {v1}, LZ6/n;->p(LZ6/n;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_1

    .line 73
    .line 74
    iget-object v1, p0, LZ6/n$c$a;->a:LZ6/n$c;

    .line 75
    .line 76
    iget-object v1, v1, LZ6/n$c;->c:LZ6/n;

    .line 77
    .line 78
    const-string v2, "1.0"

    .line 79
    .line 80
    invoke-static {v1, v2}, LZ6/n;->s(LZ6/n;Ljava/lang/String;)Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :goto_1
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    :goto_2
    iget-object v1, p0, LZ6/n$c$a;->a:LZ6/n$c;

    .line 88
    .line 89
    iget-object v1, v1, LZ6/n$c;->c:LZ6/n;

    .line 90
    .line 91
    invoke-static {v1}, LZ6/n;->n(LZ6/n;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_2

    .line 100
    .line 101
    iget-object v1, p0, LZ6/n$c$a;->a:LZ6/n$c;

    .line 102
    .line 103
    iget-object v1, v1, LZ6/n$c;->c:LZ6/n;

    .line 104
    .line 105
    invoke-static {v1, v0}, LZ6/n;->o(LZ6/n;Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    :cond_2
    iget-object v0, p0, LZ6/n$c$a;->a:LZ6/n$c;

    .line 109
    .line 110
    iget-object v0, v0, LZ6/n$c;->a:LZ6/d;

    .line 111
    .line 112
    invoke-interface {v0, p1}, LZ6/d;->onSuccess([B)V

    .line 113
    .line 114
    .line 115
    return-void
.end method
