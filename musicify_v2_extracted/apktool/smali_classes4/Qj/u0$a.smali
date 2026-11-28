.class public final LQj/u0$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQj/u0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LE5/c;

.field public static final b:LQj/v0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LE5/c;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, LE5/c;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LQj/u0$a;->a:LE5/c;

    .line 8
    .line 9
    new-instance v0, LQj/v0;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, LQj/u0$a;->b:LQj/v0;

    .line 15
    .line 16
    return-void
.end method

.method public static a(I)LQj/w0;
    .locals 2

    .line 1
    and-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-wide/16 v0, 0x1388

    .line 9
    .line 10
    :goto_0
    new-instance p0, LQj/w0;

    .line 11
    .line 12
    invoke-direct {p0, v0, v1}, LQj/w0;-><init>(J)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method
