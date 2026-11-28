.class public final LJe/Q;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final b:LJe/Q;


# instance fields
.field public final a:LJe/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJe/Q;

    .line 2
    .line 3
    invoke-direct {v0}, LJe/Q;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJe/Q;->b:LJe/Q;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LJe/T;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v1, LJe/m;

    .line 10
    .line 11
    invoke-direct {v1, v0}, LJe/m;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, LJe/Q;->a:LJe/m;

    .line 15
    .line 16
    return-void
.end method
