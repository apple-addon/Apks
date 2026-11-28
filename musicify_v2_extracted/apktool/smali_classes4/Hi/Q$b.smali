.class public final LHi/Q$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LHi/Q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LHi/Q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final b:LHi/Q$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LHi/Q$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LHi/Q$b;->b:LHi/Q$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LHi/N;Ldj/c;Ltj/c;)LHi/H;
    .locals 0

    .line 1
    const-string p0, "module"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "fqName"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "storageManager"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance p0, LHi/H;

    .line 17
    .line 18
    invoke-direct {p0, p1, p2, p3}, LHi/H;-><init>(LHi/N;Ldj/c;Ltj/c;)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method
