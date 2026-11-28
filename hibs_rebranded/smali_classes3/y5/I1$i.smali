.class public Ly5/I1$i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly5/I1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly5/I1$i$a;
    }
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ly5/I1$i$a;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly5/I1$i;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Ly5/I1$i;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Ly5/I1$i;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ly5/I1$i;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Ly5/I1$i;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ly5/I1$i;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Ly5/I1$i;)Ly5/I1$i$a;
    .locals 0

    .line 1
    iget-object p0, p0, Ly5/I1$i;->c:Ly5/I1$i$a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public d(Ly5/I1$i$a;)Ly5/I1$i;
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/I1$i;->c:Ly5/I1$i$a;

    .line 2
    .line 3
    return-object p0
.end method
