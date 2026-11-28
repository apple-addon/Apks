.class public final La1/f$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements La1/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = La1/f$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final c:La1/f$a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, La1/f$a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, La1/f$a$a;->c:La1/f$a$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d(LV0/f0;JLO1/n;LX0/e;La1/j;)La1/e;
    .locals 0

    .line 1
    new-instance p0, La1/e;

    .line 2
    .line 3
    invoke-interface {p1, p2, p3, p4, p5}, LV0/f0;->a(JLO1/n;LO1/c;)LV0/U;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p6, p1}, La1/e;-><init>(La1/j;LV0/U;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method
