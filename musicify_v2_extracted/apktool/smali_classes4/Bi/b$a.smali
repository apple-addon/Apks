.class public final LBi/b$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LBi/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final synthetic a:LBi/b$a;

.field public static final b:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LBi/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LBi/b$a;->a:LBi/b$a;

    .line 7
    .line 8
    sget-object v0, Lai/m;->PUBLICATION:Lai/m;

    .line 9
    .line 10
    sget-object v1, LBi/a;->a:LBi/a;

    .line 11
    .line 12
    invoke-static {v0, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, LBi/b$a;->b:Ljava/lang/Object;

    .line 17
    .line 18
    return-void
.end method
