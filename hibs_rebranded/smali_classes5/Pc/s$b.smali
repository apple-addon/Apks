.class public final LPc/s$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPc/s$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LPc/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LPc/s$b$a;
    }
.end annotation


# static fields
.field public static final b:LPc/s$b;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LPc/s$b;

    .line 2
    .line 3
    invoke-direct {v0}, LPc/s$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LPc/s$b;->b:LPc/s$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a()LPc/d;
    .locals 2

    .line 1
    invoke-virtual {p0}, LPc/s$b;->b()J

    move-result-wide v0

    invoke-static {v0, v1}, LPc/s$b$a;->d(J)LPc/s$b$a;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LPc/r;
    .locals 2

    .line 2
    invoke-virtual {p0}, LPc/s$b;->b()J

    move-result-wide v0

    invoke-static {v0, v1}, LPc/s$b$a;->d(J)LPc/s$b$a;

    move-result-object v0

    return-object v0
.end method

.method public b()J
    .locals 2

    .line 1
    sget-object v0, LPc/p;->b:LPc/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LPc/p;->e()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    sget-object v0, LPc/p;->b:LPc/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LPc/p;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
