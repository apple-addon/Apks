.class public final LQ5/b$a;
.super LQ5/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQ5/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LQ5/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LQ5/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, LQ5/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LQ5/b$a;->a:LQ5/b$a;

    .line 7
    .line 8
    return-void
.end method
