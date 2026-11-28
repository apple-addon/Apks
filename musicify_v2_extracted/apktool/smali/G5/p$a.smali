.class public final LG5/p$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG5/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final synthetic a:LG5/p$a;

.field public static final b:LG5/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LG5/p$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG5/p$a;->a:LG5/p$a;

    .line 7
    .line 8
    new-instance v0, LG5/q;

    .line 9
    .line 10
    invoke-direct {v0}, LG5/q;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LG5/p$a;->b:LG5/q;

    .line 14
    .line 15
    return-void
.end method
