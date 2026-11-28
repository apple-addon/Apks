.class public final Lud/i$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lud/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Lud/D;

.field public b:Ljava/lang/reflect/Method;

.field public c:Lud/m;


# direct methods
.method public constructor <init>(Lud/D;Ljava/lang/reflect/Method;Lud/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lud/i$a;->a:Lud/D;

    .line 5
    .line 6
    iput-object p2, p0, Lud/i$a;->b:Ljava/lang/reflect/Method;

    .line 7
    .line 8
    iput-object p3, p0, Lud/i$a;->c:Lud/m;

    .line 9
    .line 10
    return-void
.end method
