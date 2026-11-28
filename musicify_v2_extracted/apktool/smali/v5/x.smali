.class public final Lv5/x;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lv5/x$a;

.field public static final b:Lv5/x$b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lv5/x$a;

    .line 2
    .line 3
    const-class v1, Ljava/lang/Float;

    .line 4
    .line 5
    const-string v2, "translationAlpha"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lv5/x;->a:Lv5/x$a;

    .line 11
    .line 12
    new-instance v0, Lv5/x$b;

    .line 13
    .line 14
    const-class v1, Landroid/graphics/Rect;

    .line 15
    .line 16
    const-string v2, "clipBounds"

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lv5/x;->b:Lv5/x$b;

    .line 22
    .line 23
    return-void
.end method
