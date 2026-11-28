.class public final Lz1/O$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LJ3/J;

.field public static final b:LJ3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LJ3/J;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, LJ3/J;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lz1/O$a;->a:LJ3/J;

    .line 8
    .line 9
    new-instance v0, LJ3/c;

    .line 10
    .line 11
    const/16 v1, 0x8

    .line 12
    .line 13
    invoke-direct {v0, v1}, LJ3/c;-><init>(I)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lz1/O$a;->b:LJ3/c;

    .line 17
    .line 18
    return-void
.end method
