.class public final LZ5/j;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final c:LZ5/j;


# instance fields
.field public final a:Z

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LZ5/j;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1}, LZ5/j;-><init>(ZI)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LZ5/j;->c:LZ5/j;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LZ5/j;->a:Z

    .line 5
    .line 6
    iput p2, p0, LZ5/j;->b:I

    .line 7
    .line 8
    return-void
.end method
