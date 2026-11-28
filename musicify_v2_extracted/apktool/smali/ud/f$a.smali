.class public final Lud/f$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lud/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Lud/D;

.field public final b:Ljava/lang/reflect/Field;

.field public c:Lud/m;


# direct methods
.method public constructor <init>(Lud/D;Ljava/lang/reflect/Field;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lud/f$a;->a:Lud/D;

    .line 5
    .line 6
    iput-object p2, p0, Lud/f$a;->b:Ljava/lang/reflect/Field;

    .line 7
    .line 8
    sget-object p1, Lud/m$a;->b:Lud/m$a;

    .line 9
    .line 10
    iput-object p1, p0, Lud/f$a;->c:Lud/m;

    .line 11
    .line 12
    return-void
.end method
