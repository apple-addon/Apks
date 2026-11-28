.class public final LU4/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Landroidx/paging/y;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroidx/paging/x$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Landroidx/paging/x;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Landroidx/paging/y;

    .line 8
    .line 9
    sget-object v2, Landroidx/paging/x$b;->b:Landroidx/paging/x$b;

    .line 10
    .line 11
    invoke-direct {v1, v2, v0, v0}, Landroidx/paging/y;-><init>(Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/x;)V

    .line 12
    .line 13
    .line 14
    sput-object v1, LU4/h;->a:Landroidx/paging/y;

    .line 15
    .line 16
    return-void
.end method
