.class public Lv4/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Lv4/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lv4/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lv4/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lv4/e;->a:Lv4/b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a()Lv4/b;
    .locals 1

    .line 1
    sget-object v0, Lv4/e;->a:Lv4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static b(Lv4/b;)V
    .locals 0

    .line 1
    sput-object p0, Lv4/e;->a:Lv4/b;

    .line 2
    .line 3
    return-void
.end method
