.class public final LF4/f$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF4/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final c:LF4/e;


# instance fields
.field public final a:LF4/f$b;

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LF4/e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LF4/f$a;->c:LF4/e;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LF4/f$b;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF4/f$a;->a:LF4/f$b;

    .line 5
    .line 6
    iput p2, p0, LF4/f$a;->b:I

    .line 7
    .line 8
    return-void
.end method
