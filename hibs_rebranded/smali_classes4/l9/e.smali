.class public Ll9/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll9/m;


# static fields
.field public static final l:[C

.field public static m:Ljavax/mail/internet/MailDateFormat;


# instance fields
.field public a:I

.field public b:Ljava/util/Date;

.field public c:Ljava/lang/String;

.field public d:[Ljavax/mail/internet/InternetAddress;

.field public e:[Ljavax/mail/internet/InternetAddress;

.field public f:[Ljavax/mail/internet/InternetAddress;

.field public g:[Ljavax/mail/internet/InternetAddress;

.field public h:[Ljavax/mail/internet/InternetAddress;

.field public i:[Ljavax/mail/internet/InternetAddress;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [C

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Ll9/e;->l:[C

    .line 9
    .line 10
    new-instance v0, Ljavax/mail/internet/MailDateFormat;

    .line 11
    .line 12
    invoke-direct {v0}, Ljavax/mail/internet/MailDateFormat;-><init>()V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ll9/e;->m:Ljavax/mail/internet/MailDateFormat;

    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :array_0
    .array-data 2
        0x45s
        0x4es
        0x56s
        0x45s
        0x4cs
        0x4fs
        0x50s
        0x45s
    .end array-data
.end method

.method public constructor <init>(Ll9/g;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/j;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Ll9/e;->b:Ljava/util/Date;

    .line 6
    .line 7
    invoke-virtual {p1}, Ll9/j;->F()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Ll9/e;->a:I

    .line 12
    .line 13
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/16 v1, 0x28

    .line 21
    .line 22
    const-string v2, "ENVELOPE parse error"

    .line 23
    .line 24
    if-ne v0, v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p1}, Lj9/m;->x()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    :try_start_0
    sget-object v1, Ll9/e;->m:Ljavax/mail/internet/MailDateFormat;

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Ll9/e;->b:Ljava/util/Date;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_0
    nop

    .line 42
    :cond_0
    :goto_0
    invoke-virtual {p1}, Lj9/m;->x()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Ll9/e;->c:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Ll9/e;->a(Lj9/m;)[Ljavax/mail/internet/InternetAddress;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Ll9/e;->d:[Ljavax/mail/internet/InternetAddress;

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Ll9/e;->a(Lj9/m;)[Ljavax/mail/internet/InternetAddress;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, Ll9/e;->e:[Ljavax/mail/internet/InternetAddress;

    .line 59
    .line 60
    invoke-virtual {p0, p1}, Ll9/e;->a(Lj9/m;)[Ljavax/mail/internet/InternetAddress;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iput-object v0, p0, Ll9/e;->f:[Ljavax/mail/internet/InternetAddress;

    .line 65
    .line 66
    invoke-virtual {p0, p1}, Ll9/e;->a(Lj9/m;)[Ljavax/mail/internet/InternetAddress;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Ll9/e;->g:[Ljavax/mail/internet/InternetAddress;

    .line 71
    .line 72
    invoke-virtual {p0, p1}, Ll9/e;->a(Lj9/m;)[Ljavax/mail/internet/InternetAddress;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iput-object v0, p0, Ll9/e;->h:[Ljavax/mail/internet/InternetAddress;

    .line 77
    .line 78
    invoke-virtual {p0, p1}, Ll9/e;->a(Lj9/m;)[Ljavax/mail/internet/InternetAddress;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iput-object v0, p0, Ll9/e;->i:[Ljavax/mail/internet/InternetAddress;

    .line 83
    .line 84
    invoke-virtual {p1}, Lj9/m;->x()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    iput-object v0, p0, Ll9/e;->j:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {p1}, Lj9/m;->x()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iput-object v0, p0, Ll9/e;->k:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    const/16 v0, 0x29

    .line 101
    .line 102
    if-ne p1, v0, :cond_1

    .line 103
    .line 104
    return-void

    .line 105
    :cond_1
    new-instance p1, Lj9/j;

    .line 106
    .line 107
    invoke-direct {p1, v2}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw p1

    .line 111
    :cond_2
    new-instance p1, Lj9/j;

    .line 112
    .line 113
    invoke-direct {p1, v2}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p1
.end method


# virtual methods
.method public final a(Lj9/m;)[Ljavax/mail/internet/InternetAddress;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/j;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x28

    .line 9
    .line 10
    if-ne v0, v1, :cond_2

    .line 11
    .line 12
    new-instance v1, Ljava/util/Vector;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/Vector;-><init>()V

    .line 15
    .line 16
    .line 17
    :cond_0
    new-instance v0, Ll9/h;

    .line 18
    .line 19
    invoke-direct {v0, p1}, Ll9/h;-><init>(Lj9/m;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ll9/h;->a()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-virtual {p1}, Lj9/m;->o()B

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const/16 v2, 0x29

    .line 36
    .line 37
    if-ne v0, v2, :cond_0

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-virtual {p1, v0}, Lj9/m;->B(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    new-array p1, p1, [Ljavax/mail/internet/InternetAddress;

    .line 48
    .line 49
    invoke-virtual {v1, p1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-object p1

    .line 53
    :cond_2
    const/16 v1, 0x4e

    .line 54
    .line 55
    if-eq v0, v1, :cond_4

    .line 56
    .line 57
    const/16 v1, 0x6e

    .line 58
    .line 59
    if-ne v0, v1, :cond_3

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    new-instance p1, Lj9/j;

    .line 63
    .line 64
    const-string v0, "ADDRESS parse error"

    .line 65
    .line 66
    invoke-direct {p1, v0}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p1

    .line 70
    :cond_4
    :goto_0
    const/4 v0, 0x2

    .line 71
    invoke-virtual {p1, v0}, Lj9/m;->B(I)V

    .line 72
    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    return-object p1
.end method
