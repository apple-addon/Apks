.class public final Lc3/b;
.super Landroidx/glance/appwidget/protobuf/x;
.source "MusicApp"

# interfaces
.implements Landroidx/glance/appwidget/protobuf/T;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc3/b$d;,
        Lc3/b$f;,
        Lc3/b$c;,
        Lc3/b$b;,
        Lc3/b$e;,
        Lc3/b$g;,
        Lc3/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/glance/appwidget/protobuf/x<",
        "Lc3/b;",
        "Lc3/b$a;",
        ">;",
        "Landroidx/glance/appwidget/protobuf/T;"
    }
.end annotation


# static fields
.field private static final DEFAULT_INSTANCE:Lc3/b;

.field public static final DELETE_FIELD_NUMBER:I = 0x3

.field public static final LAMBDA_FIELD_NUMBER:I = 0x4

.field public static final MY_PACKAGE_REPLACED_FIELD_NUMBER:I = 0x6

.field public static final OPTIONS_CHANGED_FIELD_NUMBER:I = 0x2

.field private static volatile PARSER:Landroidx/glance/appwidget/protobuf/a0; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/a0<",
            "Lc3/b;",
            ">;"
        }
    .end annotation
.end field

.field public static final RUN_CALLBACK_FIELD_NUMBER:I = 0x5

.field public static final UPDATE_FIELD_NUMBER:I = 0x1


# instance fields
.field private requestCase_:I

.field private request_:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lc3/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lc3/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lc3/b;->DEFAULT_INSTANCE:Lc3/b;

    .line 7
    .line 8
    const-class v1, Lc3/b;

    .line 9
    .line 10
    invoke-static {v1, v0}, Landroidx/glance/appwidget/protobuf/x;->p(Ljava/lang/Class;Landroidx/glance/appwidget/protobuf/x;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/glance/appwidget/protobuf/x;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lc3/b;->requestCase_:I

    .line 6
    .line 7
    return-void
.end method

.method public static I()Lc3/b$a;
    .locals 1

    .line 1
    sget-object v0, Lc3/b;->DEFAULT_INSTANCE:Lc3/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x;->h()Landroidx/glance/appwidget/protobuf/x$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lc3/b$a;

    .line 8
    .line 9
    return-object v0
.end method

.method public static J([B)Lc3/b;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/glance/appwidget/protobuf/A;
        }
    .end annotation

    .line 1
    sget-object v0, Lc3/b;->DEFAULT_INSTANCE:Lc3/b;

    .line 2
    .line 3
    array-length v5, p0

    .line 4
    invoke-static {}, Landroidx/glance/appwidget/protobuf/p;->a()Landroidx/glance/appwidget/protobuf/p;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-nez v5, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x;->o()Landroidx/glance/appwidget/protobuf/x;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    :try_start_0
    sget-object v0, Landroidx/glance/appwidget/protobuf/d0;->c:Landroidx/glance/appwidget/protobuf/d0;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v0, v3}, Landroidx/glance/appwidget/protobuf/d0;->a(Ljava/lang/Class;)Landroidx/glance/appwidget/protobuf/g0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v6, Landroidx/glance/appwidget/protobuf/e$a;

    .line 29
    .line 30
    invoke-direct {v6, v1}, Landroidx/glance/appwidget/protobuf/e$a;-><init>(Landroidx/glance/appwidget/protobuf/p;)V

    .line 31
    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    move-object v3, p0

    .line 35
    move-object v1, v0

    .line 36
    invoke-interface/range {v1 .. v6}, Landroidx/glance/appwidget/protobuf/g0;->h(Ljava/lang/Object;[BIILandroidx/glance/appwidget/protobuf/e$a;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v1, v2}, Landroidx/glance/appwidget/protobuf/g0;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroidx/glance/appwidget/protobuf/A; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroidx/glance/appwidget/protobuf/l0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_3

    .line 40
    .line 41
    .line 42
    move-object v0, v2

    .line 43
    :goto_0
    if-eqz v0, :cond_2

    .line 44
    .line 45
    const/4 p0, 0x1

    .line 46
    invoke-static {v0, p0}, Landroidx/glance/appwidget/protobuf/x;->l(Landroidx/glance/appwidget/protobuf/x;Z)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    new-instance p0, Landroidx/glance/appwidget/protobuf/l0;

    .line 54
    .line 55
    invoke-direct {p0}, Landroidx/glance/appwidget/protobuf/l0;-><init>()V

    .line 56
    .line 57
    .line 58
    new-instance v0, Landroidx/glance/appwidget/protobuf/A;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v0

    .line 68
    :cond_2
    :goto_1
    check-cast v0, Lc3/b;

    .line 69
    .line 70
    return-object v0

    .line 71
    :catch_0
    move-exception v0

    .line 72
    move-object p0, v0

    .line 73
    goto :goto_2

    .line 74
    :catch_1
    move-exception v0

    .line 75
    move-object p0, v0

    .line 76
    goto :goto_3

    .line 77
    :catch_2
    move-exception v0

    .line 78
    move-object p0, v0

    .line 79
    goto :goto_4

    .line 80
    :catch_3
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    throw p0

    .line 85
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    instance-of v0, v0, Landroidx/glance/appwidget/protobuf/A;

    .line 90
    .line 91
    if-eqz v0, :cond_3

    .line 92
    .line 93
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    check-cast p0, Landroidx/glance/appwidget/protobuf/A;

    .line 98
    .line 99
    throw p0

    .line 100
    :cond_3
    new-instance v0, Landroidx/glance/appwidget/protobuf/A;

    .line 101
    .line 102
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-direct {v0, v1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    throw v0

    .line 110
    :goto_3
    new-instance v0, Landroidx/glance/appwidget/protobuf/A;

    .line 111
    .line 112
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw v0

    .line 120
    :goto_4
    iget-boolean v0, p0, Landroidx/glance/appwidget/protobuf/A;->a:Z

    .line 121
    .line 122
    if-eqz v0, :cond_4

    .line 123
    .line 124
    new-instance v0, Landroidx/glance/appwidget/protobuf/A;

    .line 125
    .line 126
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-direct {v0, v1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    move-object p0, v0

    .line 134
    :cond_4
    throw p0
.end method

.method public static synthetic q()Lc3/b;
    .locals 1

    .line 1
    sget-object v0, Lc3/b;->DEFAULT_INSTANCE:Lc3/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static r(Lc3/b;Lc3/b$g;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc3/b;->request_:Ljava/lang/Object;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput p1, p0, Lc3/b;->requestCase_:I

    .line 8
    .line 9
    return-void
.end method

.method public static s(Lc3/b;Lc3/b$e;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc3/b;->request_:Ljava/lang/Object;

    .line 5
    .line 6
    const/4 p1, 0x2

    .line 7
    iput p1, p0, Lc3/b;->requestCase_:I

    .line 8
    .line 9
    return-void
.end method

.method public static t(Lc3/b;Lc3/b$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc3/b;->request_:Ljava/lang/Object;

    .line 5
    .line 6
    const/4 p1, 0x3

    .line 7
    iput p1, p0, Lc3/b;->requestCase_:I

    .line 8
    .line 9
    return-void
.end method

.method public static u(Lc3/b;Lc3/b$c;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc3/b;->request_:Ljava/lang/Object;

    .line 5
    .line 6
    const/4 p1, 0x4

    .line 7
    iput p1, p0, Lc3/b;->requestCase_:I

    .line 8
    .line 9
    return-void
.end method

.method public static v(Lc3/b;Lc3/b$f;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc3/b;->request_:Ljava/lang/Object;

    .line 5
    .line 6
    const/4 p1, 0x5

    .line 7
    iput p1, p0, Lc3/b;->requestCase_:I

    .line 8
    .line 9
    return-void
.end method

.method public static w(Lc3/b;Lc3/b$d;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc3/b;->request_:Ljava/lang/Object;

    .line 5
    .line 6
    const/4 p1, 0x6

    .line 7
    iput p1, p0, Lc3/b;->requestCase_:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final A()Lc3/b$f;
    .locals 2

    .line 1
    iget v0, p0, Lc3/b;->requestCase_:I

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lc3/b;->request_:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lc3/b$f;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-static {}, Lc3/b$f;->w()Lc3/b$f;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final B()Lc3/b$g;
    .locals 2

    .line 1
    iget v0, p0, Lc3/b;->requestCase_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lc3/b;->request_:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lc3/b$g;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-static {}, Lc3/b$g;->u()Lc3/b$g;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final C()Z
    .locals 1

    .line 1
    iget p0, p0, Lc3/b;->requestCase_:I

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final D()Z
    .locals 1

    .line 1
    iget p0, p0, Lc3/b;->requestCase_:I

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final E()Z
    .locals 1

    .line 1
    iget p0, p0, Lc3/b;->requestCase_:I

    .line 2
    .line 3
    const/4 v0, 0x6

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final F()Z
    .locals 1

    .line 1
    iget p0, p0, Lc3/b;->requestCase_:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final G()Z
    .locals 1

    .line 1
    iget p0, p0, Lc3/b;->requestCase_:I

    .line 2
    .line 3
    const/4 v0, 0x5

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final H()Z
    .locals 1

    .line 1
    iget p0, p0, Lc3/b;->requestCase_:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final i(Landroidx/glance/appwidget/protobuf/x$f;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object p0, Lc3/a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p0, p0, p1

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :pswitch_0
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :pswitch_1
    const/4 p0, 0x1

    .line 21
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :pswitch_2
    sget-object p0, Lc3/b;->PARSER:Landroidx/glance/appwidget/protobuf/a0;

    .line 27
    .line 28
    if-nez p0, :cond_1

    .line 29
    .line 30
    const-class p1, Lc3/b;

    .line 31
    .line 32
    monitor-enter p1

    .line 33
    :try_start_0
    sget-object p0, Lc3/b;->PARSER:Landroidx/glance/appwidget/protobuf/a0;

    .line 34
    .line 35
    if-nez p0, :cond_0

    .line 36
    .line 37
    new-instance p0, Landroidx/glance/appwidget/protobuf/x$b;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 40
    .line 41
    .line 42
    sput-object p0, Lc3/b;->PARSER:Landroidx/glance/appwidget/protobuf/a0;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    move-object p0, v0

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    :goto_0
    monitor-exit p1

    .line 49
    return-object p0

    .line 50
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    throw p0

    .line 52
    :cond_1
    return-object p0

    .line 53
    :pswitch_3
    sget-object p0, Lc3/b;->DEFAULT_INSTANCE:Lc3/b;

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_4
    const-string v0, "request_"

    .line 57
    .line 58
    const-string v1, "requestCase_"

    .line 59
    .line 60
    const-class v2, Lc3/b$g;

    .line 61
    .line 62
    const-class v3, Lc3/b$e;

    .line 63
    .line 64
    const-class v4, Lc3/b$b;

    .line 65
    .line 66
    const-class v5, Lc3/b$c;

    .line 67
    .line 68
    const-class v6, Lc3/b$f;

    .line 69
    .line 70
    const-class v7, Lc3/b$d;

    .line 71
    .line 72
    filled-new-array/range {v0 .. v7}, [Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    const-string p1, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000"

    .line 77
    .line 78
    sget-object v0, Lc3/b;->DEFAULT_INSTANCE:Lc3/b;

    .line 79
    .line 80
    new-instance v1, Landroidx/glance/appwidget/protobuf/f0;

    .line 81
    .line 82
    invoke-direct {v1, v0, p1, p0}, Landroidx/glance/appwidget/protobuf/f0;-><init>(Landroidx/glance/appwidget/protobuf/S;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    return-object v1

    .line 86
    :pswitch_5
    new-instance p0, Lc3/b$a;

    .line 87
    .line 88
    invoke-direct {p0}, Lc3/b$a;-><init>()V

    .line 89
    .line 90
    .line 91
    return-object p0

    .line 92
    :pswitch_6
    new-instance p0, Lc3/b;

    .line 93
    .line 94
    invoke-direct {p0}, Lc3/b;-><init>()V

    .line 95
    .line 96
    .line 97
    return-object p0

    .line 98
    nop

    .line 99
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final x()Lc3/b$b;
    .locals 2

    .line 1
    iget v0, p0, Lc3/b;->requestCase_:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lc3/b;->request_:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lc3/b$b;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-static {}, Lc3/b$b;->u()Lc3/b$b;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final y()Lc3/b$c;
    .locals 2

    .line 1
    iget v0, p0, Lc3/b;->requestCase_:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lc3/b;->request_:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lc3/b$c;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-static {}, Lc3/b$c;->w()Lc3/b$c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final z()Lc3/b$e;
    .locals 2

    .line 1
    iget v0, p0, Lc3/b;->requestCase_:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lc3/b;->request_:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lc3/b$e;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-static {}, Lc3/b$e;->w()Lc3/b$e;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
