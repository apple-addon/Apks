.class public final LF9/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/g<",
        "Ljava/lang/Boolean;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Lzh/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/k<",
            "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
            ">;"
        }
    .end annotation
.end field

.field public b:Lzh/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/k<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lzh/k;

.field public final synthetic d:Lzh/k;


# direct methods
.method public constructor <init>(Lzh/k;Lzh/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF9/p;->c:Lzh/k;

    .line 5
    .line 6
    iput-object p2, p0, LF9/p;->d:Lzh/k;

    .line 7
    .line 8
    iput-object p1, p0, LF9/p;->a:Lzh/k;

    .line 9
    .line 10
    iput-object p2, p0, LF9/p;->b:Lzh/k;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LF9/p;->a:Lzh/k;

    .line 14
    .line 15
    instance-of v2, v1, LSh/a;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x1

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    check-cast v1, LSh/a;

    .line 22
    .line 23
    invoke-virtual {v1}, LSh/a;->e()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    move v1, v4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v1, v3

    .line 32
    :goto_0
    iget-object v2, p0, LF9/p;->a:Lzh/k;

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    move-object v1, v0

    .line 40
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 41
    .line 42
    iget-object v1, v1, Lcom/apple/android/medialibrary/library/a;->q:LXh/c;

    .line 43
    .line 44
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1, v2}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 53
    .line 54
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    new-instance v6, LKh/e;

    .line 62
    .line 63
    invoke-direct {v6, v1, v2}, LKh/e;-><init>(Lzh/i;LDh/e;)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, LF9/p;->a:Lzh/k;

    .line 67
    .line 68
    invoke-virtual {v6, v1}, Lzh/i;->d(Lzh/k;)V

    .line 69
    .line 70
    .line 71
    iput-object v5, p0, LF9/p;->a:Lzh/k;

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    :goto_1
    iget-object v1, p0, LF9/p;->b:Lzh/k;

    .line 78
    .line 79
    instance-of v2, v1, LSh/a;

    .line 80
    .line 81
    if-eqz v2, :cond_2

    .line 82
    .line 83
    check-cast v1, LSh/a;

    .line 84
    .line 85
    invoke-virtual {v1}, LSh/a;->e()Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_2

    .line 90
    .line 91
    move v3, v4

    .line 92
    :cond_2
    iget-object v1, p0, LF9/p;->b:Lzh/k;

    .line 93
    .line 94
    if-eqz v1, :cond_3

    .line 95
    .line 96
    if-nez v3, :cond_3

    .line 97
    .line 98
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 99
    .line 100
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 101
    .line 102
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v0, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    new-instance v1, Lcom/apple/android/music/common/D0;

    .line 111
    .line 112
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    new-instance v2, LKh/e;

    .line 120
    .line 121
    invoke-direct {v2, v0, v1}, LKh/e;-><init>(Lzh/i;LDh/e;)V

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, LF9/p;->b:Lzh/k;

    .line 125
    .line 126
    invoke-virtual {v2, v0}, Lzh/i;->d(Lzh/k;)V

    .line 127
    .line 128
    .line 129
    iput-object v5, p0, LF9/p;->b:Lzh/k;

    .line 130
    .line 131
    return-object p1

    .line 132
    :cond_3
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    :cond_4
    return-object p1
.end method
