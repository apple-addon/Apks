.class public Ll9/k$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/security/auth/callback/CallbackHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll9/k;->a([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ll9/k;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ll9/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll9/k$a;->a:Ll9/k;

    .line 2
    .line 3
    iput-object p2, p0, Ll9/k$a;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Ll9/k$a;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Ll9/k$a;->d:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public handle([Ljavax/security/auth/callback/Callback;)V
    .locals 7

    .line 1
    iget-object v0, p0, Ll9/k$a;->a:Ll9/k;

    .line 2
    .line 3
    invoke-static {v0}, Ll9/k;->b(Ll9/k;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ll9/k$a;->a:Ll9/k;

    .line 10
    .line 11
    invoke-static {v0}, Ll9/k;->c(Ll9/k;)Ljava/io/PrintStream;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v2, "IMAP SASL DEBUG: callback length: "

    .line 18
    .line 19
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    array-length v2, p1

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    const/4 v0, 0x0

    .line 34
    const/4 v1, 0x0

    .line 35
    :goto_0
    array-length v2, p1

    .line 36
    if-lt v1, v2, :cond_1

    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    iget-object v2, p0, Ll9/k$a;->a:Ll9/k;

    .line 40
    .line 41
    invoke-static {v2}, Ll9/k;->b(Ll9/k;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    iget-object v2, p0, Ll9/k$a;->a:Ll9/k;

    .line 48
    .line 49
    invoke-static {v2}, Ll9/k;->c(Ll9/k;)Ljava/io/PrintStream;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    new-instance v3, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    const-string v4, "IMAP SASL DEBUG: callback "

    .line 56
    .line 57
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v4, ": "

    .line 64
    .line 65
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    aget-object v4, p1, v1

    .line 69
    .line 70
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :cond_2
    aget-object v2, p1, v1

    .line 81
    .line 82
    instance-of v3, v2, Ljavax/security/auth/callback/NameCallback;

    .line 83
    .line 84
    if-eqz v3, :cond_3

    .line 85
    .line 86
    check-cast v2, Ljavax/security/auth/callback/NameCallback;

    .line 87
    .line 88
    iget-object v3, p0, Ll9/k$a;->b:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v2, v3}, Ljavax/security/auth/callback/NameCallback;->setName(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_3
    instance-of v3, v2, Ljavax/security/auth/callback/PasswordCallback;

    .line 95
    .line 96
    if-eqz v3, :cond_4

    .line 97
    .line 98
    check-cast v2, Ljavax/security/auth/callback/PasswordCallback;

    .line 99
    .line 100
    iget-object v3, p0, Ll9/k$a;->c:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {v3}, Ljava/lang/String;->toCharArray()[C

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {v2, v3}, Ljavax/security/auth/callback/PasswordCallback;->setPassword([C)V

    .line 107
    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_4
    instance-of v3, v2, Ljavax/security/sasl/RealmCallback;

    .line 111
    .line 112
    if-eqz v3, :cond_6

    .line 113
    .line 114
    check-cast v2, Ljavax/security/sasl/RealmCallback;

    .line 115
    .line 116
    iget-object v3, p0, Ll9/k$a;->d:Ljava/lang/String;

    .line 117
    .line 118
    if-eqz v3, :cond_5

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_5
    invoke-virtual {v2}, Ljavax/security/sasl/RealmCallback;->getDefaultText()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    :goto_1
    invoke-virtual {v2, v3}, Ljavax/security/sasl/RealmCallback;->setText(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_6
    instance-of v3, v2, Ljavax/security/sasl/RealmChoiceCallback;

    .line 130
    .line 131
    if-eqz v3, :cond_a

    .line 132
    .line 133
    check-cast v2, Ljavax/security/sasl/RealmChoiceCallback;

    .line 134
    .line 135
    iget-object v3, p0, Ll9/k$a;->d:Ljava/lang/String;

    .line 136
    .line 137
    if-nez v3, :cond_7

    .line 138
    .line 139
    invoke-virtual {v2}, Ljavax/security/sasl/RealmChoiceCallback;->getDefaultChoice()I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    invoke-virtual {v2, v3}, Ljavax/security/sasl/RealmChoiceCallback;->setSelectedIndex(I)V

    .line 144
    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_7
    invoke-virtual {v2}, Ljavax/security/sasl/RealmChoiceCallback;->getChoices()[Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    const/4 v4, 0x0

    .line 152
    :goto_2
    array-length v5, v3

    .line 153
    if-lt v4, v5, :cond_8

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_8
    aget-object v5, v3, v4

    .line 157
    .line 158
    iget-object v6, p0, Ll9/k$a;->d:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    if-eqz v5, :cond_9

    .line 165
    .line 166
    invoke-virtual {v2, v4}, Ljavax/security/sasl/RealmChoiceCallback;->setSelectedIndex(I)V

    .line 167
    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_9
    add-int/lit8 v4, v4, 0x1

    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_a
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 174
    .line 175
    goto/16 :goto_0
.end method
