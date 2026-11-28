.class public interface abstract LG5/p;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG5/p$a;
    }
.end annotation


# static fields
.field public static final a:LG5/p$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LG5/p$a;->a:LG5/p$a;

    .line 2
    .line 3
    sput-object v0, LG5/p;->a:LG5/p$a;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;)LG5/o;
    .locals 0

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    const-string p1, "Must override computeCurrentWindowMetrics(context) and provide an implementation."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method
