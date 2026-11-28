.class public final Lc3/h;
.super Landroidx/glance/appwidget/protobuf/x;
.source "MusicApp"

# interfaces
.implements Landroidx/glance/appwidget/protobuf/T;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc3/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/glance/appwidget/protobuf/x<",
        "Lc3/h;",
        "Lc3/h$a;",
        ">;",
        "Landroidx/glance/appwidget/protobuf/T;"
    }
.end annotation


# static fields
.field public static final CHILDREN_FIELD_NUMBER:I = 0x7

.field private static final DEFAULT_INSTANCE:Lc3/h;

.field public static final HASACTION_FIELD_NUMBER:I = 0x9

.field public static final HAS_IMAGE_ALPHA_FIELD_NUMBER:I = 0xc

.field public static final HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER:I = 0xb

.field public static final HAS_IMAGE_DESCRIPTION_FIELD_NUMBER:I = 0xa

.field public static final HEIGHT_FIELD_NUMBER:I = 0x3

.field public static final HORIZONTAL_ALIGNMENT_FIELD_NUMBER:I = 0x4

.field public static final IDENTITY_FIELD_NUMBER:I = 0x8

.field public static final IMAGE_SCALE_FIELD_NUMBER:I = 0x6

.field private static volatile PARSER:Landroidx/glance/appwidget/protobuf/a0; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/a0<",
            "Lc3/h;",
            ">;"
        }
    .end annotation
.end field

.field public static final TYPE_FIELD_NUMBER:I = 0x1

.field public static final VERTICAL_ALIGNMENT_FIELD_NUMBER:I = 0x5

.field public static final WIDTH_FIELD_NUMBER:I = 0x2


# instance fields
.field private children_:Landroidx/glance/appwidget/protobuf/z$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/z$e<",
            "Lc3/h;",
            ">;"
        }
    .end annotation
.end field

.field private hasAction_:Z

.field private hasImageAlpha_:Z

.field private hasImageColorFilter_:Z

.field private hasImageDescription_:Z

.field private height_:I

.field private horizontalAlignment_:I

.field private identity_:I

.field private imageScale_:I

.field private type_:I

.field private verticalAlignment_:I

.field private width_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lc3/h;

    .line 2
    .line 3
    invoke-direct {v0}, Lc3/h;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lc3/h;->DEFAULT_INSTANCE:Lc3/h;

    .line 7
    .line 8
    const-class v1, Lc3/h;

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
    sget-object v0, Landroidx/glance/appwidget/protobuf/e0;->d:Landroidx/glance/appwidget/protobuf/e0;

    .line 5
    .line 6
    iput-object v0, p0, Lc3/h;->children_:Landroidx/glance/appwidget/protobuf/z$e;

    .line 7
    .line 8
    return-void
.end method

.method public static A(Lc3/h;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lc3/h;->hasImageDescription_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static B(Lc3/h;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lc3/h;->hasImageColorFilter_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static C(Lc3/h;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lc3/h;->hasImageAlpha_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static D()Lc3/h;
    .locals 1

    .line 1
    sget-object v0, Lc3/h;->DEFAULT_INSTANCE:Lc3/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static E()Lc3/h$a;
    .locals 1

    .line 1
    sget-object v0, Lc3/h;->DEFAULT_INSTANCE:Lc3/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x;->h()Landroidx/glance/appwidget/protobuf/x$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lc3/h$a;

    .line 8
    .line 9
    return-object v0
.end method

.method public static synthetic q()Lc3/h;
    .locals 1

    .line 1
    sget-object v0, Lc3/h;->DEFAULT_INSTANCE:Lc3/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static r(Lc3/h;Lc3/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lc3/i;->getNumber()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iput p1, p0, Lc3/h;->type_:I

    .line 9
    .line 10
    return-void
.end method

.method public static s(Lc3/h;Lc3/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lc3/d;->getNumber()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iput p1, p0, Lc3/h;->width_:I

    .line 9
    .line 10
    return-void
.end method

.method public static t(Lc3/h;Lc3/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lc3/d;->getNumber()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iput p1, p0, Lc3/h;->height_:I

    .line 9
    .line 10
    return-void
.end method

.method public static u(Lc3/h;Lc3/e;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lc3/e;->getNumber()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iput p1, p0, Lc3/h;->horizontalAlignment_:I

    .line 9
    .line 10
    return-void
.end method

.method public static v(Lc3/h;Lc3/k;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lc3/k;->getNumber()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iput p1, p0, Lc3/h;->verticalAlignment_:I

    .line 9
    .line 10
    return-void
.end method

.method public static w(Lc3/h;Lc3/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lc3/c;->getNumber()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iput p1, p0, Lc3/h;->imageScale_:I

    .line 9
    .line 10
    return-void
.end method

.method public static x(Lc3/h;Lc3/j;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lc3/j;->getNumber()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iput p1, p0, Lc3/h;->identity_:I

    .line 9
    .line 10
    return-void
.end method

.method public static y(Lc3/h;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lc3/h;->hasAction_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static z(Lc3/h;Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc3/h;->children_:Landroidx/glance/appwidget/protobuf/z$e;

    .line 2
    .line 3
    invoke-interface {v0}, Landroidx/glance/appwidget/protobuf/z$e;->j()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    const/16 v1, 0xa

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    mul-int/lit8 v1, v1, 0x2

    .line 19
    .line 20
    :goto_0
    invoke-interface {v0, v1}, Landroidx/glance/appwidget/protobuf/z$e;->k(I)Landroidx/glance/appwidget/protobuf/z$e;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lc3/h;->children_:Landroidx/glance/appwidget/protobuf/z$e;

    .line 25
    .line 26
    :cond_1
    iget-object p0, p0, Lc3/h;->children_:Landroidx/glance/appwidget/protobuf/z$e;

    .line 27
    .line 28
    invoke-static {p1, p0}, Landroidx/glance/appwidget/protobuf/a;->c(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final i(Landroidx/glance/appwidget/protobuf/x$f;)Ljava/lang/Object;
    .locals 13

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
    sget-object p0, Lc3/h;->PARSER:Landroidx/glance/appwidget/protobuf/a0;

    .line 27
    .line 28
    if-nez p0, :cond_1

    .line 29
    .line 30
    const-class p1, Lc3/h;

    .line 31
    .line 32
    monitor-enter p1

    .line 33
    :try_start_0
    sget-object p0, Lc3/h;->PARSER:Landroidx/glance/appwidget/protobuf/a0;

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
    sput-object p0, Lc3/h;->PARSER:Landroidx/glance/appwidget/protobuf/a0;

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
    sget-object p0, Lc3/h;->DEFAULT_INSTANCE:Lc3/h;

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_4
    const-string v0, "type_"

    .line 57
    .line 58
    const-string v1, "width_"

    .line 59
    .line 60
    const-string v2, "height_"

    .line 61
    .line 62
    const-string v3, "horizontalAlignment_"

    .line 63
    .line 64
    const-string v4, "verticalAlignment_"

    .line 65
    .line 66
    const-string v5, "imageScale_"

    .line 67
    .line 68
    const-string v6, "children_"

    .line 69
    .line 70
    const-class v7, Lc3/h;

    .line 71
    .line 72
    const-string v8, "identity_"

    .line 73
    .line 74
    const-string v9, "hasAction_"

    .line 75
    .line 76
    const-string v10, "hasImageDescription_"

    .line 77
    .line 78
    const-string v11, "hasImageColorFilter_"

    .line 79
    .line 80
    const-string v12, "hasImageAlpha_"

    .line 81
    .line 82
    filled-new-array/range {v0 .. v12}, [Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    const-string p1, "\u0000\u000c\u0000\u0000\u0001\u000c\u000c\u0000\u0001\u0000\u0001\u000c\u0002\u000c\u0003\u000c\u0004\u000c\u0005\u000c\u0006\u000c\u0007\u001b\u0008\u000c\t\u0007\n\u0007\u000b\u0007\u000c\u0007"

    .line 87
    .line 88
    sget-object v0, Lc3/h;->DEFAULT_INSTANCE:Lc3/h;

    .line 89
    .line 90
    new-instance v1, Landroidx/glance/appwidget/protobuf/f0;

    .line 91
    .line 92
    invoke-direct {v1, v0, p1, p0}, Landroidx/glance/appwidget/protobuf/f0;-><init>(Landroidx/glance/appwidget/protobuf/S;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    return-object v1

    .line 96
    :pswitch_5
    new-instance p0, Lc3/h$a;

    .line 97
    .line 98
    invoke-direct {p0}, Lc3/h$a;-><init>()V

    .line 99
    .line 100
    .line 101
    return-object p0

    .line 102
    :pswitch_6
    new-instance p0, Lc3/h;

    .line 103
    .line 104
    invoke-direct {p0}, Lc3/h;-><init>()V

    .line 105
    .line 106
    .line 107
    return-object p0

    .line 108
    nop

    .line 109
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
