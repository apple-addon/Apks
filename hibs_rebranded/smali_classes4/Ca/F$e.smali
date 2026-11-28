.class public final enum LCa/F$e;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LCa/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LCa/F$e;",
        ">;",
        "Lra/o<",
        "Lja/Q;",
        "Lja/B;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:LCa/F$e;

.field public static final synthetic b:[LCa/F$e;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LCa/F$e;

    .line 2
    .line 3
    const-string v1, "INSTANCE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LCa/F$e;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LCa/F$e;->a:LCa/F$e;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    new-array v1, v1, [LCa/F$e;

    .line 13
    .line 14
    aput-object v0, v1, v2

    .line 15
    .line 16
    sput-object v1, LCa/F$e;->b:[LCa/F$e;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LCa/F$e;
    .locals 1

    .line 1
    const-class v0, LCa/F$e;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LCa/F$e;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LCa/F$e;
    .locals 1

    .line 1
    sget-object v0, LCa/F$e;->b:[LCa/F$e;

    .line 2
    .line 3
    invoke-virtual {v0}, [LCa/F$e;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LCa/F$e;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public a(Lja/Q;)Lja/B;
    .locals 1

    .line 1
    new-instance v0, LCa/T;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LCa/T;-><init>(Lja/Q;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lja/Q;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LCa/F$e;->a(Lja/Q;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
