.class public final Lׅ/go;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/fo;
.implements Lׅ/ho;


# instance fields
.field public A:I

.field public B:Ljava/lang/Object;

.field public А:I

.field public final synthetic В:I

.field public Х:Ljava/lang/Cloneable;

.field public х:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lׅ/go;->В:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/go;->В:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lׅ/go;->B:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/go;)V
    .locals 3

    const/4 v0, 0x1

    iput v0, p0, Lׅ/go;->В:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iget-object v0, p1, Lׅ/go;->B:Ljava/lang/Object;

    check-cast v0, Landroid/content/ClipData;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object v0, p0, Lׅ/go;->B:Ljava/lang/Object;

    .line 8
    iget v0, p1, Lׅ/go;->А:I

    if-ltz v0, :cond_2

    const/4 v1, 0x5

    if-gt v0, v1, :cond_1

    iput v0, p0, Lׅ/go;->А:I

    .line 9
    iget v0, p1, Lׅ/go;->A:I

    and-int/lit8 v1, v0, 0x1

    if-ne v1, v0, :cond_0

    iput v0, p0, Lׅ/go;->A:I

    .line 10
    iget-object v0, p1, Lׅ/go;->х:Ljava/lang/Object;

    check-cast v0, Landroid/net/Uri;

    iput-object v0, p0, Lׅ/go;->х:Ljava/lang/Object;

    .line 11
    iget-object p1, p1, Lׅ/go;->Х:Ljava/lang/Cloneable;

    check-cast p1, Landroid/os/Bundle;

    iput-object p1, p0, Lׅ/go;->Х:Ljava/lang/Cloneable;

    return-void

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Requested flags 0x"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", but only 0x"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v0, 0x1

    .line 14
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " are allowed"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 15
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 16
    const-string v0, "source is out of range of [0, 5] (too high)"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 17
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 18
    const-string v0, "source is out of range of [0, 5] (too low)"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public A(Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/go;->х:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public B()Landroid/view/ContentInfo;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public X()I
    .locals 8

    .line 1
    invoke-virtual {p0}, Lׅ/go;->Х()[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_9

    .line 7
    .line 8
    array-length v2, v0

    .line 9
    if-lez v2, :cond_9

    .line 10
    .line 11
    iget v2, p0, Lׅ/go;->А:I

    .line 12
    .line 13
    if-gez v2, :cond_0

    .line 14
    .line 15
    goto :goto_6

    .line 16
    :cond_0
    array-length v3, v0

    .line 17
    const/4 v4, 0x1

    .line 18
    if-ge v2, v3, :cond_2

    .line 19
    .line 20
    aget v3, v0, v2

    .line 21
    .line 22
    if-ne v3, v4, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/high16 v5, -0x1000000

    .line 26
    .line 27
    and-int v6, v3, v5

    .line 28
    .line 29
    if-nez v6, :cond_3

    .line 30
    .line 31
    or-int/2addr v3, v5

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    :goto_0
    const/4 v3, 0x0

    .line 34
    :cond_3
    :goto_1
    add-int/2addr v2, v4

    .line 35
    array-length v5, v0

    .line 36
    :goto_2
    const/4 v6, -0x1

    .line 37
    if-ge v2, v5, :cond_5

    .line 38
    .line 39
    aget v7, v0, v2

    .line 40
    .line 41
    if-nez v7, :cond_4

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_5
    const/4 v2, -0x1

    .line 48
    :goto_3
    if-eq v2, v6, :cond_6

    .line 49
    .line 50
    iget v5, p0, Lׅ/go;->A:I

    .line 51
    .line 52
    add-int/2addr v2, v5

    .line 53
    add-int/2addr v2, v4

    .line 54
    iput v2, p0, Lׅ/go;->А:I

    .line 55
    .line 56
    array-length v5, v0

    .line 57
    if-ge v2, v5, :cond_6

    .line 58
    .line 59
    goto :goto_4

    .line 60
    :cond_6
    iget v2, p0, Lׅ/go;->A:I

    .line 61
    .line 62
    add-int/2addr v2, v4

    .line 63
    iput v2, p0, Lׅ/go;->A:I

    .line 64
    .line 65
    iput v2, p0, Lׅ/go;->А:I

    .line 66
    .line 67
    array-length v4, v0

    .line 68
    if-ge v2, v4, :cond_8

    .line 69
    .line 70
    aget v0, v0, v2

    .line 71
    .line 72
    if-nez v0, :cond_7

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_7
    :goto_4
    return v3

    .line 76
    :cond_8
    :goto_5
    iput v1, p0, Lׅ/go;->A:I

    .line 77
    .line 78
    iput v1, p0, Lׅ/go;->А:I

    .line 79
    .line 80
    return v3

    .line 81
    :cond_9
    :goto_6
    return v1
.end method

.method public build()Lׅ/io;
    .locals 2

    .line 1
    new-instance v0, Lׅ/io;

    .line 2
    .line 3
    new-instance v1, Lׅ/go;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lׅ/go;-><init>(Lׅ/go;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Lׅ/io;-><init>(Lׅ/ho;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public getSource()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/go;->А:I

    .line 2
    .line 3
    return v0
.end method

.method public setExtras(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/go;->Х:Ljava/lang/Cloneable;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget v0, p0, Lׅ/go;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/go;->х:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Landroid/net/Uri;

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v2, "ContentInfoCompat{clip="

    .line 18
    .line 19
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, Lׅ/go;->B:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v2, Landroid/content/ClipData;

    .line 25
    .line 26
    invoke-virtual {v2}, Landroid/content/ClipData;->getDescription()Landroid/content/ClipDescription;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v2, ", source="

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v2, p0, Lׅ/go;->А:I

    .line 39
    .line 40
    if-eqz v2, :cond_5

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    if-eq v2, v3, :cond_4

    .line 44
    .line 45
    const/4 v3, 0x2

    .line 46
    if-eq v2, v3, :cond_3

    .line 47
    .line 48
    const/4 v3, 0x3

    .line 49
    if-eq v2, v3, :cond_2

    .line 50
    .line 51
    const/4 v3, 0x4

    .line 52
    if-eq v2, v3, :cond_1

    .line 53
    .line 54
    const/4 v3, 0x5

    .line 55
    if-eq v2, v3, :cond_0

    .line 56
    .line 57
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const-string v2, "SOURCE_PROCESS_TEXT"

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const-string v2, "SOURCE_AUTOFILL"

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const-string v2, "SOURCE_DRAG_AND_DROP"

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    const-string v2, "SOURCE_INPUT_METHOD"

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_4
    const-string v2, "SOURCE_CLIPBOARD"

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_5
    const-string v2, "SOURCE_APP"

    .line 78
    .line 79
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string v2, ", flags="

    .line 83
    .line 84
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    iget v2, p0, Lׅ/go;->A:I

    .line 88
    .line 89
    and-int/lit8 v3, v2, 0x1

    .line 90
    .line 91
    if-eqz v3, :cond_6

    .line 92
    .line 93
    const-string v2, "FLAG_CONVERT_TO_PLAIN_TEXT"

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_6
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    :goto_1
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v2, ""

    .line 104
    .line 105
    if-nez v0, :cond_7

    .line 106
    .line 107
    move-object v0, v2

    .line 108
    goto :goto_2

    .line 109
    :cond_7
    new-instance v3, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    const-string v4, ", hasLinkUri("

    .line 112
    .line 113
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v0, ")"

    .line 128
    .line 129
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    :goto_2
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    iget-object v0, p0, Lׅ/go;->Х:Ljava/lang/Cloneable;

    .line 140
    .line 141
    check-cast v0, Landroid/os/Bundle;

    .line 142
    .line 143
    if-nez v0, :cond_8

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_8
    const-string v2, ", hasExtras"

    .line 147
    .line 148
    :goto_3
    const-string v0, "}"

    .line 149
    .line 150
    invoke-static {v1, v2, v0}, Lׅ/hw1;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    return-object v0

    .line 155
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public А()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/go;->A:I

    .line 2
    .line 3
    return v0
.end method

.method public В()Landroid/content/ClipData;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/go;->B:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/ClipData;

    .line 4
    .line 5
    return-object v0
.end method

.method public Х()[I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/go;->B:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lׅ/go;->Х:Ljava/lang/Cloneable;

    .line 10
    .line 11
    check-cast v2, [I

    .line 12
    .line 13
    iget-object v3, p0, Lׅ/go;->х:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v3, Landroid/content/res/Resources$Theme;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    :cond_0
    iput-object v1, p0, Lׅ/go;->х:Ljava/lang/Object;

    .line 26
    .line 27
    const v3, 0x7f010578

    .line 28
    .line 29
    .line 30
    invoke-static {v0, v3}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/content/res/Resources$Theme;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getIntArray(I)[I

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lׅ/go;->Х:Ljava/lang/Cloneable;

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    iput v1, p0, Lׅ/go;->А:I

    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_1
    return-object v2
.end method

.method public х(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/go;->A:I

    .line 2
    .line 3
    return-void
.end method
