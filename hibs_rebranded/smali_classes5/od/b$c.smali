.class public Lod/b$c;
.super Ljavax/el/FunctionMapper;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lod/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lod/b;


# direct methods
.method public constructor <init>(Lod/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lod/b$c;->a:Lod/b;

    invoke-direct {p0}, Ljavax/el/FunctionMapper;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lod/b;Lod/b$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lod/b$c;-><init>(Lod/b;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method
