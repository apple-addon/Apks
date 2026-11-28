.class public final Lvc/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LH0/h;

.field public static final b:LH0/h;

.field public static final c:LH0/h;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Lvc/c$a;->a:Lvc/c$a;

    .line 2
    .line 3
    new-instance v1, LH0/h;

    .line 4
    .line 5
    const v2, 0x570b784a

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v1, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lvc/c;->a:LH0/h;

    .line 13
    .line 14
    sget-object v0, Lvc/c$b;->a:Lvc/c$b;

    .line 15
    .line 16
    new-instance v1, LH0/h;

    .line 17
    .line 18
    const v2, -0x4bd1a813    # -1.6237E-7f

    .line 19
    .line 20
    .line 21
    invoke-direct {v1, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    sput-object v1, Lvc/c;->b:LH0/h;

    .line 25
    .line 26
    sget-object v0, Lvc/c$c;->a:Lvc/c$c;

    .line 27
    .line 28
    new-instance v1, LH0/h;

    .line 29
    .line 30
    const v2, -0x2a082ff1

    .line 31
    .line 32
    .line 33
    invoke-direct {v1, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 34
    .line 35
    .line 36
    sput-object v1, Lvc/c;->c:LH0/h;

    .line 37
    .line 38
    return-void
.end method
