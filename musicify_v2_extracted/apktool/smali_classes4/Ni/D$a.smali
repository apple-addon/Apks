.class public final LNi/D$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LNi/D;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final synthetic a:LNi/D$a;

.field public static final b:LNi/E;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LNi/D$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LNi/D$a;->a:LNi/D$a;

    .line 7
    .line 8
    new-instance v0, LNi/E;

    .line 9
    .line 10
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 11
    .line 12
    invoke-direct {v0, v1}, LNi/E;-><init>(Ljava/util/Map;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LNi/D$a;->b:LNi/E;

    .line 16
    .line 17
    return-void
.end method
