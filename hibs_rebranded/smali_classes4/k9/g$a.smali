.class public Lk9/g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk9/o$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk9/g;->p(Lk9/e;[Ljavax/mail/Message;Ljavax/mail/FetchProfile;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:Z

.field public b:Z

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljavax/mail/FetchProfile;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lk9/g$a;->a:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lk9/g$a;->b:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lk9/g$a;->c:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lk9/g$a;->d:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lk9/g$a;->e:Z

    .line 14
    .line 15
    iput-boolean v0, p0, Lk9/g$a;->f:Z

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lk9/g$a;->g:[Ljava/lang/String;

    .line 19
    .line 20
    sget-object v0, Ljavax/mail/FetchProfile$Item;->ENVELOPE:Ljavax/mail/FetchProfile$Item;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v1, 0x1

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iput-boolean v1, p0, Lk9/g$a;->a:Z

    .line 30
    .line 31
    :cond_0
    sget-object v0, Ljavax/mail/FetchProfile$Item;->FLAGS:Ljavax/mail/FetchProfile$Item;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iput-boolean v1, p0, Lk9/g$a;->b:Z

    .line 40
    .line 41
    :cond_1
    sget-object v0, Ljavax/mail/FetchProfile$Item;->CONTENT_INFO:Ljavax/mail/FetchProfile$Item;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iput-boolean v1, p0, Lk9/g$a;->c:Z

    .line 50
    .line 51
    :cond_2
    sget-object v0, Ljavax/mail/UIDFolder$FetchProfileItem;->UID:Ljavax/mail/UIDFolder$FetchProfileItem;

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    iput-boolean v1, p0, Lk9/g$a;->d:Z

    .line 60
    .line 61
    :cond_3
    sget-object v0, Lk9/e$t;->a:Lk9/e$t;

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    iput-boolean v1, p0, Lk9/g$a;->e:Z

    .line 70
    .line 71
    :cond_4
    sget-object v0, Lk9/e$t;->b:Lk9/e$t;

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_5

    .line 78
    .line 79
    iput-boolean v1, p0, Lk9/g$a;->f:Z

    .line 80
    .line 81
    :cond_5
    invoke-virtual {p1}, Ljavax/mail/FetchProfile;->getHeaderNames()[Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iput-object p1, p0, Lk9/g$a;->g:[Ljava/lang/String;

    .line 86
    .line 87
    return-void
.end method


# virtual methods
.method public a(Lk9/g;)Z
    .locals 6

    .line 1
    iget-boolean v0, p0, Lk9/g$a;->a:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-static {p1}, Lk9/g;->g(Lk9/g;)Ll9/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    iget-boolean v0, p0, Lk9/g$a;->b:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-static {p1}, Lk9/g;->h(Lk9/g;)Ljavax/mail/Flags;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    return v1

    .line 24
    :cond_1
    iget-boolean v0, p0, Lk9/g$a;->c:Z

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-static {p1}, Lk9/g;->i(Lk9/g;)Ll9/d;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    return v1

    .line 35
    :cond_2
    iget-boolean v0, p0, Lk9/g$a;->d:Z

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    invoke-virtual {p1}, Lk9/g;->x()J

    .line 40
    .line 41
    .line 42
    move-result-wide v2

    .line 43
    const-wide/16 v4, -0x1

    .line 44
    .line 45
    cmp-long v0, v2, v4

    .line 46
    .line 47
    if-nez v0, :cond_3

    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    iget-boolean v0, p0, Lk9/g$a;->e:Z

    .line 51
    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    invoke-static {p1}, Lk9/g;->j(Lk9/g;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_4

    .line 59
    .line 60
    return v1

    .line 61
    :cond_4
    iget-boolean v0, p0, Lk9/g$a;->f:Z

    .line 62
    .line 63
    if-eqz v0, :cond_5

    .line 64
    .line 65
    invoke-static {p1}, Lk9/g;->k(Lk9/g;)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    const/4 v2, -0x1

    .line 70
    if-ne v0, v2, :cond_5

    .line 71
    .line 72
    return v1

    .line 73
    :cond_5
    const/4 v0, 0x0

    .line 74
    const/4 v2, 0x0

    .line 75
    :goto_0
    iget-object v3, p0, Lk9/g$a;->g:[Ljava/lang/String;

    .line 76
    .line 77
    array-length v4, v3

    .line 78
    if-lt v2, v4, :cond_6

    .line 79
    .line 80
    return v0

    .line 81
    :cond_6
    aget-object v3, v3, v2

    .line 82
    .line 83
    invoke-static {p1, v3}, Lk9/g;->l(Lk9/g;Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-nez v3, :cond_7

    .line 88
    .line 89
    return v1

    .line 90
    :cond_7
    add-int/lit8 v2, v2, 0x1

    .line 91
    .line 92
    goto :goto_0
.end method
