.class public final Lp0/E$a$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp0/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp0/E$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final a:Lp0/E$a$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lp0/E$a$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lp0/E$a$b;->a:Lp0/E$a$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lp0/B;I)J
    .locals 0

    .line 1
    iget-object p0, p1, Lp0/B;->d:Lz1/Q;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lz1/Q;->k(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method
