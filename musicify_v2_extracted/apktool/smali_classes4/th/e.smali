.class public final Lth/e;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lth/j;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lth/j;

    .line 2
    .line 3
    new-instance v1, Lth/b;

    .line 4
    .line 5
    sget-object v2, Lth/a;->i:Lth/a;

    .line 6
    .line 7
    invoke-direct {v1, v2}, LEe/f;-><init>(Lth/a;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1}, Lth/j;-><init>(Lth/b;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lth/e;->a:Lth/j;

    .line 14
    .line 15
    sget-object v0, Lth/a;->j:Lth/a;

    .line 16
    .line 17
    const-string v1, "Base64 argument cannot be null"

    .line 18
    .line 19
    invoke-static {v0, v1}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
