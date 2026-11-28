.class public final enum LO4/e$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LO4/e$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:LO4/e$a;

.field public static final enum c:LO4/e$a;

.field public static final synthetic d:[LO4/e$a;


# instance fields
.field public a:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LO4/e$a;

    .line 2
    .line 3
    const-string v1, "HORIZONTAL"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, LO4/e$a;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LO4/e$a;->b:LO4/e$a;

    .line 10
    .line 11
    new-instance v0, LO4/e$a;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    const/16 v2, 0x5a

    .line 15
    .line 16
    const-string v3, "VERTICAL"

    .line 17
    .line 18
    invoke-direct {v0, v3, v1, v2}, LO4/e$a;-><init>(Ljava/lang/String;II)V

    .line 19
    .line 20
    .line 21
    sput-object v0, LO4/e$a;->c:LO4/e$a;

    .line 22
    .line 23
    invoke-static {}, LO4/e$a;->a()[LO4/e$a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, LO4/e$a;->d:[LO4/e$a;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, LO4/e$a;->a:I

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a()[LO4/e$a;
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [LO4/e$a;

    .line 3
    .line 4
    sget-object v1, LO4/e$a;->b:LO4/e$a;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, LO4/e$a;->c:LO4/e$a;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LO4/e$a;
    .locals 1

    .line 1
    const-class v0, LO4/e$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LO4/e$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LO4/e$a;
    .locals 1

    .line 1
    sget-object v0, LO4/e$a;->d:[LO4/e$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [LO4/e$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LO4/e$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public b()I
    .locals 1

    .line 1
    iget v0, p0, LO4/e$a;->a:I

    .line 2
    .line 3
    return v0
.end method
