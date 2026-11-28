.class public final Lfd/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lfd/a$b;,
        Lfd/a$e;,
        Lfd/a$c;,
        Lfd/a$d;
    }
.end annotation


# static fields
.field public static final a:Lfd/a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lfd/a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfd/a;->a:Lfd/a$a;

    .line 7
    .line 8
    return-void
.end method

.method public static a(ILfd/a$b;)Lfd/a$c;
    .locals 2

    .line 1
    new-instance v0, Lw2/d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lw2/d;-><init>(I)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lfd/a;->a:Lfd/a$a;

    .line 7
    .line 8
    new-instance v1, Lfd/a$c;

    .line 9
    .line 10
    invoke-direct {v1, v0, p1, p0}, Lfd/a$c;-><init>(Lw2/d;Lfd/a$b;Lfd/a$e;)V

    .line 11
    .line 12
    .line 13
    return-object v1
.end method
