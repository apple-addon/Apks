.class public final Lc3/b$e;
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
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc3/b$e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/glance/appwidget/protobuf/x<",
        "Lc3/b$e;",
        "Lc3/b$e$a;",
        ">;",
        "Landroidx/glance/appwidget/protobuf/T;"
    }
.end annotation


# static fields
.field public static final APP_WIDGET_ID_FIELD_NUMBER:I = 0x2

.field public static final BUNDLE_FIELD_NUMBER:I = 0x3

.field private static final DEFAULT_INSTANCE:Lc3/b$e;

.field private static volatile PARSER:Landroidx/glance/appwidget/protobuf/a0; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/a0<",
            "Lc3/b$e;",
            ">;"
        }
    .end annotation
.end field

.field public static final RECEIVER_FIELD_NUMBER:I = 0x1


# instance fields
.field private appWidgetId_:I

.field private bundle_:Landroidx/glance/appwidget/protobuf/i;

.field private receiver_:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lc3/b$e;

    .line 2
    .line 3
    invoke-direct {v0}, Lc3/b$e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lc3/b$e;->DEFAULT_INSTANCE:Lc3/b$e;

    .line 7
    .line 8
    const-class v1, Lc3/b$e;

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
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lc3/b$e;->receiver_:Ljava/lang/String;

    .line 7
    .line 8
    sget-object v0, Landroidx/glance/appwidget/protobuf/i;->b:Landroidx/glance/appwidget/protobuf/i$f;

    .line 9
    .line 10
    iput-object v0, p0, Lc3/b$e;->bundle_:Landroidx/glance/appwidget/protobuf/i;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic q()Lc3/b$e;
    .locals 1

    .line 1
    sget-object v0, Lc3/b$e;->DEFAULT_INSTANCE:Lc3/b$e;

    .line 2
    .line 3
    return-object v0
.end method

.method public static r(Lc3/b$e;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lc3/b$e;->receiver_:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public static s(Lc3/b$e;I)V
    .locals 0

    .line 1
    iput p1, p0, Lc3/b$e;->appWidgetId_:I

    .line 2
    .line 3
    return-void
.end method

.method public static t(Lc3/b$e;Landroidx/glance/appwidget/protobuf/i$f;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc3/b$e;->bundle_:Landroidx/glance/appwidget/protobuf/i;

    .line 5
    .line 6
    return-void
.end method

.method public static w()Lc3/b$e;
    .locals 1

    .line 1
    sget-object v0, Lc3/b$e;->DEFAULT_INSTANCE:Lc3/b$e;

    .line 2
    .line 3
    return-object v0
.end method

.method public static y()Lc3/b$e$a;
    .locals 1

    .line 1
    sget-object v0, Lc3/b$e;->DEFAULT_INSTANCE:Lc3/b$e;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x;->h()Landroidx/glance/appwidget/protobuf/x$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lc3/b$e$a;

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
    sget-object p0, Lc3/b$e;->PARSER:Landroidx/glance/appwidget/protobuf/a0;

    .line 27
    .line 28
    if-nez p0, :cond_1

    .line 29
    .line 30
    const-class p1, Lc3/b$e;

    .line 31
    .line 32
    monitor-enter p1

    .line 33
    :try_start_0
    sget-object p0, Lc3/b$e;->PARSER:Landroidx/glance/appwidget/protobuf/a0;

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
    sput-object p0, Lc3/b$e;->PARSER:Landroidx/glance/appwidget/protobuf/a0;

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
    sget-object p0, Lc3/b$e;->DEFAULT_INSTANCE:Lc3/b$e;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_4
    const-string p0, "receiver_"

    .line 56
    .line 57
    const-string p1, "appWidgetId_"

    .line 58
    .line 59
    const-string v0, "bundle_"

    .line 60
    .line 61
    filled-new-array {p0, p1, v0}, [Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    const-string p1, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0208\u0002\u0004\u0003\n"

    .line 66
    .line 67
    sget-object v0, Lc3/b$e;->DEFAULT_INSTANCE:Lc3/b$e;

    .line 68
    .line 69
    new-instance v1, Landroidx/glance/appwidget/protobuf/f0;

    .line 70
    .line 71
    invoke-direct {v1, v0, p1, p0}, Landroidx/glance/appwidget/protobuf/f0;-><init>(Landroidx/glance/appwidget/protobuf/S;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-object v1

    .line 75
    :pswitch_5
    new-instance p0, Lc3/b$e$a;

    .line 76
    .line 77
    invoke-direct {p0}, Lc3/b$e$a;-><init>()V

    .line 78
    .line 79
    .line 80
    return-object p0

    .line 81
    :pswitch_6
    new-instance p0, Lc3/b$e;

    .line 82
    .line 83
    invoke-direct {p0}, Lc3/b$e;-><init>()V

    .line 84
    .line 85
    .line 86
    return-object p0

    .line 87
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

.method public final u()I
    .locals 0

    .line 1
    iget p0, p0, Lc3/b$e;->appWidgetId_:I

    .line 2
    .line 3
    return p0
.end method

.method public final v()Landroidx/glance/appwidget/protobuf/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lc3/b$e;->bundle_:Landroidx/glance/appwidget/protobuf/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public final x()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lc3/b$e;->receiver_:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
