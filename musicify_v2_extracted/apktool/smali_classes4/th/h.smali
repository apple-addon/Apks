.class public final Lth/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lth/k;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, Lth/a;->i:Lth/a;

    .line 2
    .line 3
    const-string v1, "Base64 argument cannot be null"

    .line 4
    .line 5
    invoke-static {v0, v1}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lth/k;

    .line 9
    .line 10
    new-instance v1, Lth/c;

    .line 11
    .line 12
    sget-object v2, Lth/a;->j:Lth/a;

    .line 13
    .line 14
    invoke-direct {v1, v2}, LEe/f;-><init>(Lth/a;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {v0, v1}, Lth/k;-><init>(Lth/c;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lth/h;->a:Lth/k;

    .line 21
    .line 22
    return-void
.end method
