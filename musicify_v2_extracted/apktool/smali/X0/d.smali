.class public final LX0/d;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LO1/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LO1/d;

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    invoke-direct {v0, v1, v1}, LO1/d;-><init>(FF)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LX0/d;->a:LO1/d;

    .line 9
    .line 10
    return-void
.end method
