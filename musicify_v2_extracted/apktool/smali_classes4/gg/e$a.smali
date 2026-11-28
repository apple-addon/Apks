.class public final Lgg/e$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbg/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lgg/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Lbg/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lbg/l<",
            "Lbg/k;",
            ">;"
        }
    .end annotation
.end field

.field public final b:[B


# direct methods
.method public constructor <init>(Lbg/l;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    new-array v1, v1, [B

    .line 7
    .line 8
    aput-byte v0, v1, v0

    .line 9
    .line 10
    iput-object v1, p0, Lgg/e$a;->b:[B

    .line 11
    .line 12
    iput-object p1, p0, Lgg/e$a;->a:Lbg/l;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a([B[B)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x5

    .line 3
    if-le v0, v1, :cond_3

    .line 4
    .line 5
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    array-length v2, p1

    .line 10
    invoke-static {p1, v1, v2}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Lgg/e$a;->a:Lbg/l;

    .line 15
    .line 16
    invoke-virtual {v2, v0}, Lbg/l;->a([B)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Lbg/l$a;

    .line 35
    .line 36
    :try_start_0
    iget-object v4, v3, Lbg/l$a;->d:Lig/I;

    .line 37
    .line 38
    sget-object v5, Lig/I;->LEGACY:Lig/I;

    .line 39
    .line 40
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v4
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    iget-object v3, v3, Lbg/l$a;->a:Ljava/lang/Object;

    .line 45
    .line 46
    if-eqz v4, :cond_0

    .line 47
    .line 48
    :try_start_1
    check-cast v3, Lbg/k;

    .line 49
    .line 50
    iget-object v4, p0, Lgg/e$a;->b:[B

    .line 51
    .line 52
    filled-new-array {p2, v4}, [[B

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-static {v4}, Ljg/f;->a([[B)[B

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-interface {v3, v1, v4}, Lbg/k;->a([B[B)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :catch_0
    move-exception v3

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    check-cast v3, Lbg/k;

    .line 67
    .line 68
    invoke-interface {v3, v1, p2}, Lbg/k;->a([B[B)V
    :try_end_1
    .catch Ljava/security/GeneralSecurityException; {:try_start_1 .. :try_end_1} :catch_0

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :goto_1
    sget-object v4, Lgg/e;->a:Ljava/util/logging/Logger;

    .line 73
    .line 74
    new-instance v5, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    const-string v6, "tag prefix matches a key, but cannot verify: "

    .line 77
    .line 78
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-virtual {v4, v3}, Ljava/util/logging/Logger;->info(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_1
    sget-object p0, Lbg/b;->a:[B

    .line 93
    .line 94
    invoke-virtual {v2, p0}, Lbg/l;->a([B)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    :catch_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_2

    .line 107
    .line 108
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Lbg/l$a;

    .line 113
    .line 114
    :try_start_2
    iget-object v0, v0, Lbg/l$a;->a:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v0, Lbg/k;

    .line 117
    .line 118
    invoke-interface {v0, p1, p2}, Lbg/k;->a([B[B)V
    :try_end_2
    .catch Ljava/security/GeneralSecurityException; {:try_start_2 .. :try_end_2} :catch_1

    .line 119
    .line 120
    .line 121
    :goto_2
    return-void

    .line 122
    :cond_2
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 123
    .line 124
    const-string p1, "invalid MAC"

    .line 125
    .line 126
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw p0

    .line 130
    :cond_3
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 131
    .line 132
    const-string p1, "tag too short"

    .line 133
    .line 134
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    throw p0
.end method

.method public final b([B)[B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lgg/e$a;->a:Lbg/l;

    .line 2
    .line 3
    iget-object v1, v0, Lbg/l;->b:Lbg/l$a;

    .line 4
    .line 5
    iget-object v1, v1, Lbg/l$a;->d:Lig/I;

    .line 6
    .line 7
    sget-object v2, Lig/I;->LEGACY:Lig/I;

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, v0, Lbg/l;->b:Lbg/l$a;

    .line 16
    .line 17
    invoke-virtual {v1}, Lbg/l$a;->a()[B

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v0, v0, Lbg/l;->b:Lbg/l$a;

    .line 22
    .line 23
    iget-object v0, v0, Lbg/l$a;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lbg/k;

    .line 26
    .line 27
    iget-object p0, p0, Lgg/e$a;->b:[B

    .line 28
    .line 29
    filled-new-array {p1, p0}, [[B

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {p0}, Ljg/f;->a([[B)[B

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {v0, p0}, Lbg/k;->b([B)[B

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    filled-new-array {v1, p0}, [[B

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, Ljg/f;->a([[B)[B

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_0
    iget-object p0, v0, Lbg/l;->b:Lbg/l$a;

    .line 51
    .line 52
    invoke-virtual {p0}, Lbg/l$a;->a()[B

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    iget-object v0, v0, Lbg/l;->b:Lbg/l$a;

    .line 57
    .line 58
    iget-object v0, v0, Lbg/l$a;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lbg/k;

    .line 61
    .line 62
    invoke-interface {v0, p1}, Lbg/k;->b([B)[B

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    filled-new-array {p0, p1}, [[B

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-static {p0}, Ljg/f;->a([[B)[B

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0
.end method
