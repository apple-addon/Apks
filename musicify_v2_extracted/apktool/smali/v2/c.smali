.class public final Lv2/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv2/c$c;,
        Lv2/c$a;,
        Lv2/c$b;
    }
.end annotation


# static fields
.field public static final a:Lv2/c$c;

.field public static final b:Lv2/c$c;

.field public static final c:Lv2/c$c;

.field public static final d:Lv2/c$c;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lv2/c$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, Lv2/c$c;-><init>(Lv2/c$a;Z)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lv2/c;->a:Lv2/c$c;

    .line 9
    .line 10
    new-instance v0, Lv2/c$c;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-direct {v0, v1, v3}, Lv2/c$c;-><init>(Lv2/c$a;Z)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lv2/c;->b:Lv2/c$c;

    .line 17
    .line 18
    new-instance v0, Lv2/c$c;

    .line 19
    .line 20
    sget-object v1, Lv2/c$a;->a:Lv2/c$a;

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, Lv2/c$c;-><init>(Lv2/c$a;Z)V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lv2/c;->c:Lv2/c$c;

    .line 26
    .line 27
    new-instance v0, Lv2/c$c;

    .line 28
    .line 29
    invoke-direct {v0, v1, v3}, Lv2/c$c;-><init>(Lv2/c$a;Z)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lv2/c;->d:Lv2/c$c;

    .line 33
    .line 34
    return-void
.end method
