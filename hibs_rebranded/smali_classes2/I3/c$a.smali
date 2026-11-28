.class public final LI3/c$a;
.super LI3/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final i:LI3/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LI3/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, LI3/c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LI3/c$a;->i:LI3/c$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LI3/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
