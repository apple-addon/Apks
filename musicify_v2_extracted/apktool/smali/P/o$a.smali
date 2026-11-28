.class public final LP/o$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LP/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LP/o$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LP/o$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LP/o$a;->a:LP/o$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Start"

    .line 2
    .line 3
    return-object p0
.end method
