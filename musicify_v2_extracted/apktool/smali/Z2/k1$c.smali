.class public final LZ2/k1$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ2/k1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ2/k1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final a:LZ2/k1$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LZ2/k1$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LZ2/k1$c;->a:LZ2/k1$c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "SizeMode.Single"

    .line 2
    .line 3
    return-object p0
.end method
