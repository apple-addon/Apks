.class public final Ly1/u$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly1/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final synthetic a:Ly1/u$a;

.field public static final b:Ljava/lang/String; = "openapi.alipan.com"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final c:Ljava/lang/String; = "https"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ly1/u$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ly1/u$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ly1/u$a;->a:Ly1/u$a;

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
.method public final a()Ly1/u;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, Ly1/u$a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ly1/u$a$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
