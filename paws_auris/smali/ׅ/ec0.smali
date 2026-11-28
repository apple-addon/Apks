.class public final Lׅ/ec0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/dn2;
.implements Lׅ/jw2;
.implements Lׅ/pf1;
.implements Lׅ/e92;


# static fields
.field public static final A:Lׅ/ec0;

.field public static final H:Lׅ/ec0;

.field public static final K:Lׅ/ec0;

.field public static final X:Lׅ/ec0;

.field public static final x:Lׅ/ec0;

.field public static final y:Lׅ/ec0;

.field public static final Р:Lׅ/ec0;


# instance fields
.field public final synthetic B:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/ec0;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lׅ/ec0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/ec0;->A:Lׅ/ec0;

    .line 8
    .line 9
    new-instance v0, Lׅ/ec0;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-direct {v0, v1}, Lׅ/ec0;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lׅ/ec0;->X:Lׅ/ec0;

    .line 16
    .line 17
    new-instance v0, Lׅ/ec0;

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    invoke-direct {v0, v1}, Lׅ/ec0;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lׅ/ec0;->x:Lׅ/ec0;

    .line 24
    .line 25
    new-instance v0, Lׅ/ec0;

    .line 26
    .line 27
    const/4 v1, 0x5

    .line 28
    invoke-direct {v0, v1}, Lׅ/ec0;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lׅ/ec0;->y:Lׅ/ec0;

    .line 32
    .line 33
    new-instance v0, Lׅ/ec0;

    .line 34
    .line 35
    const/4 v1, 0x6

    .line 36
    invoke-direct {v0, v1}, Lׅ/ec0;-><init>(I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lׅ/ec0;->K:Lׅ/ec0;

    .line 40
    .line 41
    new-instance v0, Lׅ/ec0;

    .line 42
    .line 43
    const/4 v1, 0x7

    .line 44
    invoke-direct {v0, v1}, Lׅ/ec0;-><init>(I)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lׅ/ec0;->H:Lׅ/ec0;

    .line 48
    .line 49
    new-instance v0, Lׅ/ec0;

    .line 50
    .line 51
    const/16 v1, 0x8

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lׅ/ec0;-><init>(I)V

    .line 54
    .line 55
    .line 56
    sput-object v0, Lׅ/ec0;->Р:Lׅ/ec0;

    .line 57
    .line 58
    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/ec0;->B:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final H(Ljava/lang/Object;Ljava/lang/Object;)Lׅ/bn2;
    .locals 1

    .line 1
    check-cast p0, Lׅ/bn2;

    .line 2
    .line 3
    check-cast p1, Lׅ/bn2;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iget-boolean v0, p0, Lׅ/bn2;->B:Z

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    new-instance p0, Lׅ/bn2;

    .line 22
    .line 23
    invoke-direct {p0}, Lׅ/bn2;-><init>()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v0, Lׅ/bn2;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    iput-boolean p0, v0, Lׅ/bn2;->B:Z

    .line 34
    .line 35
    move-object p0, v0

    .line 36
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lׅ/bn2;->B()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lׅ/bn2;->putAll(Ljava/util/Map;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    return-object p0
.end method

.method public static final K(I)V
    .locals 2

    .line 1
    sget-object v0, Lׅ/aj0;->Р:Lׅ/pg0;

    .line 2
    .line 3
    iget v1, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    if-nez v1, :cond_2

    .line 6
    .line 7
    if-nez p0, :cond_2

    .line 8
    .line 9
    sget-object p0, Lׅ/aj0;->p:Lׅ/ey1;

    .line 10
    .line 11
    iget-object p0, p0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 25
    :cond_2
    :goto_1
    if-eqz p0, :cond_3

    .line 26
    .line 27
    if-eq v1, p0, :cond_3

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Lׅ/qg0;->у(I)V

    .line 30
    .line 31
    .line 32
    :cond_3
    return-void
.end method

.method public static Н(Ljava/lang/String;Ljava/lang/String;)Lׅ/vd0;
    .locals 2

    .line 1
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    const-string v1, "charset"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lׅ/vd0;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {v1, p0, p1}, Lׅ/vd0;-><init>(Ljava/lang/String;[B)V

    .line 15
    .line 16
    .line 17
    return-object v1
.end method


# virtual methods
.method public A(Ljava/lang/Class;)Lׅ/mn2;
    .locals 3

    .line 1
    const-class v0, Lׅ/gm2;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 2
    :try_start_0
    invoke-virtual {p1, v0}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v0

    .line 3
    invoke-static {v0}, Lׅ/gm2;->x(Ljava/lang/Class;)Lׅ/gm2;

    move-result-object v0

    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Lׅ/gm2;->A(I)Ljava/lang/Object;

    move-result-object v0

    .line 5
    check-cast v0, Lׅ/mn2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    .line 6
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v2, "Unable to get message info for "

    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 7
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v1, "Unsupported message type: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public A(Ljava/lang/Class;)Lׅ/qw2;
    .locals 3

    .line 9
    const-class v0, Lׅ/wv2;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 10
    :try_start_0
    invoke-virtual {p1, v0}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v0

    .line 11
    invoke-static {v0}, Lׅ/wv2;->К(Ljava/lang/Class;)Lׅ/wv2;

    move-result-object v0

    const/4 v1, 0x3

    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, v1, v2}, Lׅ/wv2;->x(ILׅ/wv2;)Ljava/lang/Object;

    move-result-object v0

    .line 13
    check-cast v0, Lׅ/qw2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    .line 14
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v2, "Unable to get message info for "

    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 16
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v1, "Unsupported message type: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public synthetic B()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public X(Ljava/lang/Class;)Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ec0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-class v0, Lׅ/wv2;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1

    .line 13
    :pswitch_0
    const-class v0, Lׅ/gm2;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic x()V
    .locals 0

    .line 1
    return-void
.end method

.method public synthetic y(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public synthetic А(JZI)V
    .locals 0

    .line 1
    return-void
.end method

.method public В(Ljava/io/FileReader;Ljava/lang/String;)[Lׅ/pr;
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Landroid/util/JsonReader;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroid/util/JsonReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 4
    .line 5
    .line 6
    :try_start_1
    invoke-static {v0, p2}, Lׅ/u31;->t(Landroid/util/JsonReader;Ljava/lang/String;)[Lׅ/pr;

    .line 7
    .line 8
    .line 9
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    :try_start_2
    invoke-virtual {v0}, Landroid/util/JsonReader;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 11
    .line 12
    .line 13
    return-object p1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 16
    :catchall_1
    move-exception p2

    .line 17
    :try_start_4
    invoke-static {v0, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 21
    :catchall_2
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public synthetic К(Landroid/content/Intent;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public synthetic Х()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public synthetic у(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public synthetic х(IZ)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
