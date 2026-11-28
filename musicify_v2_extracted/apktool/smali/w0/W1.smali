.class public final Lw0/W1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lm1/o;

.field public static final b:Lm1/Q0;

.field public static final c:Lz0/E1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lm1/o;

    .line 2
    .line 3
    sget-object v1, Lw0/W1$b;->a:Lw0/W1$b;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lm1/a;-><init>(Loi/p;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lw0/W1;->a:Lm1/o;

    .line 9
    .line 10
    new-instance v0, Lm1/Q0;

    .line 11
    .line 12
    sget-object v1, Lw0/W1$a;->a:Lw0/W1$a;

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lm1/a;-><init>(Loi/p;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lw0/W1;->b:Lm1/Q0;

    .line 18
    .line 19
    new-instance v0, LL0/m;

    .line 20
    .line 21
    const/16 v1, 0x8

    .line 22
    .line 23
    invoke-direct {v0, v1}, LL0/m;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 27
    .line 28
    .line 29
    new-instance v0, LL0/p;

    .line 30
    .line 31
    const/4 v1, 0x6

    .line 32
    invoke-direct {v0, v1}, LL0/p;-><init>(I)V

    .line 33
    .line 34
    .line 35
    new-instance v1, Lz0/E1;

    .line 36
    .line 37
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 38
    .line 39
    .line 40
    sput-object v1, Lw0/W1;->c:Lz0/E1;

    .line 41
    .line 42
    return-void
.end method
