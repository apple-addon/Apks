.class public final synthetic LZ2/q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Landroid/os/Parcelable;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILandroid/os/Parcelable;I)V
    .locals 0

    .line 1
    iput p4, p0, LZ2/q0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LZ2/q0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput p2, p0, LZ2/q0;->b:I

    .line 6
    .line 7
    iput-object p3, p0, LZ2/q0;->d:Landroid/os/Parcelable;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LZ2/q0;->b:I

    .line 2
    .line 3
    iget-object v1, p0, LZ2/q0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, LZ2/q0;->d:Landroid/os/Parcelable;

    .line 6
    .line 7
    iget p0, p0, LZ2/q0;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    check-cast v2, Lz0/C0;

    .line 18
    .line 19
    invoke-virtual {v2, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    check-cast v1, Lq7/k;

    .line 23
    .line 24
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iget-object v0, v1, Lq7/k;->f:Loi/p;

    .line 29
    .line 30
    invoke-interface {v0, p0, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_0
    check-cast p1, Lc3/b$a;

    .line 37
    .line 38
    sget p0, Landroidx/glance/appwidget/a;->b:I

    .line 39
    .line 40
    invoke-static {}, Lc3/b$e;->y()Lc3/b$e$a;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast v1, Landroidx/glance/appwidget/a;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 55
    .line 56
    .line 57
    iget-object v3, p0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 58
    .line 59
    check-cast v3, Lc3/b$e;

    .line 60
    .line 61
    invoke-static {v3, v1}, Lc3/b$e;->r(Lc3/b$e;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 65
    .line 66
    .line 67
    iget-object v1, p0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 68
    .line 69
    check-cast v1, Lc3/b$e;

    .line 70
    .line 71
    invoke-static {v1, v0}, Lc3/b$e;->s(Lc3/b$e;I)V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v2, Landroid/os/Bundle;

    .line 79
    .line 80
    const/4 v1, 0x0

    .line 81
    invoke-virtual {v2, v0, v1}, Landroid/os/Bundle;->writeToParcel(Landroid/os/Parcel;I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0}, Landroid/os/Parcel;->marshall()[B

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 89
    .line 90
    .line 91
    sget-object v0, Landroidx/glance/appwidget/protobuf/i;->b:Landroidx/glance/appwidget/protobuf/i$f;

    .line 92
    .line 93
    array-length v0, v2

    .line 94
    invoke-static {v2, v1, v0}, Landroidx/glance/appwidget/protobuf/i;->f([BII)Landroidx/glance/appwidget/protobuf/i$f;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 99
    .line 100
    .line 101
    iget-object v1, p0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 102
    .line 103
    check-cast v1, Lc3/b$e;

    .line 104
    .line 105
    invoke-static {v1, v0}, Lc3/b$e;->t(Lc3/b$e;Landroidx/glance/appwidget/protobuf/i$f;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->c()Landroidx/glance/appwidget/protobuf/x;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    check-cast p0, Lc3/b$e;

    .line 113
    .line 114
    invoke-virtual {p1}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 115
    .line 116
    .line 117
    iget-object p1, p1, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 118
    .line 119
    check-cast p1, Lc3/b;

    .line 120
    .line 121
    invoke-static {p1, p0}, Lc3/b;->s(Lc3/b;Lc3/b$e;)V

    .line 122
    .line 123
    .line 124
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0

    .line 127
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
