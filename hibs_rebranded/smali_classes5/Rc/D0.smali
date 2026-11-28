.class public final LRc/D0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LRc/T;


# annotations
.annotation build LRc/g0;
.end annotation


# static fields
.field public static final a:LRc/D0;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LRc/D0;

    .line 2
    .line 3
    invoke-direct {v0}, LRc/D0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LRc/D0;->a:LRc/D0;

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
.method public G()Ljc/g;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    sget-object v0, Ljc/i;->a:Ljc/i;

    .line 2
    .line 3
    return-object v0
.end method
