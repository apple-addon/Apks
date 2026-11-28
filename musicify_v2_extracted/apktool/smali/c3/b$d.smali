.class public final Lc3/b$d;
.super Landroidx/glance/appwidget/protobuf/x;
.source "MusicApp"

# interfaces
.implements Landroidx/glance/appwidget/protobuf/T;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc3/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc3/b$d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/glance/appwidget/protobuf/x<",
        "Lc3/b$d;",
        "Lc3/b$d$a;",
        ">;",
        "Landroidx/glance/appwidget/protobuf/T;"
    }
.end annotation


# static fields
.field private static final DEFAULT_INSTANCE:Lc3/b$d;

.field private static volatile PARSER:Landroidx/glance/appwidget/protobuf/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/a0<",
            "Lc3/b$d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lc3/b$d;

    .line 2
    .line 3
    invoke-direct {v0}, Lc3/b$d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lc3/b$d;->DEFAULT_INSTANCE:Lc3/b$d;

    .line 7
    .line 8
    const-class v1, Lc3/b$d;

    .line 9
    .line 10
    invoke-static {v1, v0}, Landroidx/glance/appwidget/protobuf/x;->p(Ljava/lang/Class;Landroidx/glance/appwidget/protobuf/x;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/glance/appwidget/protobuf/x;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic q()Lc3/b$d;
    .locals 1

    .line 1
    sget-object v0, Lc3/b$d;->DEFAULT_INSTANCE:Lc3/b$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static r()Lc3/b$d$a;
    .locals 1

    .line 1
    sget-object v0, Lc3/b$d;->DEFAULT_INSTANCE:Lc3/b$d;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x;->h()Landroidx/glance/appwidget/protobuf/x$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lc3/b$d$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final i(Landroidx/glance/appwidget/protobuf/x$f;)Ljava/lang/Object;
    .locals 2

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
    const/4 p1, 0x0

    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 16
    .line 17
    .line 18
    throw p0

    .line 19
    :pswitch_0
    return-object p1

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
    sget-object p0, Lc3/b$d;->PARSER:Landroidx/glance/appwidget/protobuf/a0;

    .line 27
    .line 28
    if-nez p0, :cond_1

    .line 29
    .line 30
    const-class p1, Lc3/b$d;

    .line 31
    .line 32
    monitor-enter p1

    .line 33
    :try_start_0
    sget-object p0, Lc3/b$d;->PARSER:Landroidx/glance/appwidget/protobuf/a0;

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
    sput-object p0, Lc3/b$d;->PARSER:Landroidx/glance/appwidget/protobuf/a0;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    :goto_0
    monitor-exit p1

    .line 48
    return-object p0

    .line 49
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    throw p0

    .line 51
    :cond_1
    return-object p0

    .line 52
    :pswitch_3
    sget-object p0, Lc3/b$d;->DEFAULT_INSTANCE:Lc3/b$d;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_4
    const-string p0, "\u0000\u0000"

    .line 56
    .line 57
    sget-object v0, Lc3/b$d;->DEFAULT_INSTANCE:Lc3/b$d;

    .line 58
    .line 59
    new-instance v1, Landroidx/glance/appwidget/protobuf/f0;

    .line 60
    .line 61
    invoke-direct {v1, v0, p0, p1}, Landroidx/glance/appwidget/protobuf/f0;-><init>(Landroidx/glance/appwidget/protobuf/S;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return-object v1

    .line 65
    :pswitch_5
    new-instance p0, Lc3/b$d$a;

    .line 66
    .line 67
    invoke-direct {p0}, Lc3/b$d$a;-><init>()V

    .line 68
    .line 69
    .line 70
    return-object p0

    .line 71
    :pswitch_6
    new-instance p0, Lc3/b$d;

    .line 72
    .line 73
    invoke-direct {p0}, Lc3/b$d;-><init>()V

    .line 74
    .line 75
    .line 76
    return-object p0

    .line 77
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
