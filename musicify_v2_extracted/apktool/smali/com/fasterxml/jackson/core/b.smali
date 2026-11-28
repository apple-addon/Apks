.class public final Lcom/fasterxml/jackson/core/b;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lcom/fasterxml/jackson/core/a;

.field public static final b:Lcom/fasterxml/jackson/core/a;

.field public static final c:Lcom/fasterxml/jackson/core/a;

.field public static final d:Lcom/fasterxml/jackson/core/a;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Lcom/fasterxml/jackson/core/a;

    .line 2
    .line 3
    const/4 v3, 0x1

    .line 4
    const/16 v4, 0x3d

    .line 5
    .line 6
    const-string v1, "MIME"

    .line 7
    .line 8
    const-string v2, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

    .line 9
    .line 10
    const/16 v5, 0x4c

    .line 11
    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/fasterxml/jackson/core/a;-><init>(Ljava/lang/String;Ljava/lang/String;ZCI)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/fasterxml/jackson/core/b;->a:Lcom/fasterxml/jackson/core/a;

    .line 16
    .line 17
    new-instance v1, Lcom/fasterxml/jackson/core/a;

    .line 18
    .line 19
    const-string v2, "MIME-NO-LINEFEEDS"

    .line 20
    .line 21
    const v3, 0x7fffffff

    .line 22
    .line 23
    .line 24
    invoke-direct {v1, v0, v2, v3}, Lcom/fasterxml/jackson/core/a;-><init>(Lcom/fasterxml/jackson/core/a;Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    sput-object v1, Lcom/fasterxml/jackson/core/b;->b:Lcom/fasterxml/jackson/core/a;

    .line 28
    .line 29
    new-instance v1, Lcom/fasterxml/jackson/core/a;

    .line 30
    .line 31
    const/16 v2, 0x40

    .line 32
    .line 33
    const-string v3, "PEM"

    .line 34
    .line 35
    invoke-direct {v1, v0, v3, v2}, Lcom/fasterxml/jackson/core/a;-><init>(Lcom/fasterxml/jackson/core/a;Ljava/lang/String;I)V

    .line 36
    .line 37
    .line 38
    sput-object v1, Lcom/fasterxml/jackson/core/b;->c:Lcom/fasterxml/jackson/core/a;

    .line 39
    .line 40
    new-instance v0, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v1, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

    .line 43
    .line 44
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const-string v1, "+"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->indexOf(Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    const/16 v2, 0x2d

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->setCharAt(IC)V

    .line 56
    .line 57
    .line 58
    const-string v1, "/"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->indexOf(Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    const/16 v2, 0x5f

    .line 65
    .line 66
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->setCharAt(IC)V

    .line 67
    .line 68
    .line 69
    new-instance v3, Lcom/fasterxml/jackson/core/a;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    const-string v4, "MODIFIED-FOR-URL"

    .line 76
    .line 77
    const/4 v6, 0x0

    .line 78
    const/4 v7, 0x0

    .line 79
    const v8, 0x7fffffff

    .line 80
    .line 81
    .line 82
    invoke-direct/range {v3 .. v8}, Lcom/fasterxml/jackson/core/a;-><init>(Ljava/lang/String;Ljava/lang/String;ZCI)V

    .line 83
    .line 84
    .line 85
    sput-object v3, Lcom/fasterxml/jackson/core/b;->d:Lcom/fasterxml/jackson/core/a;

    .line 86
    .line 87
    return-void
.end method
