.class public final enum LJ6/f$b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ6/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ6/f$b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LJ6/f$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LJ6/f$b;

.field public static final enum CREATE_PLIST_SESSION:LJ6/f$b;

.field public static final Companion:LJ6/f$b$a;

.field public static final enum EDIT_PLIST_SESSION:LJ6/f$b;

.field private static final allValues:[LJ6/f$b;


# instance fields
.field private final type:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LJ6/f$b;

    .line 2
    .line 3
    const-string v1, "CREATE_PLIST_SESSION"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, LJ6/f$b;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LJ6/f$b;->CREATE_PLIST_SESSION:LJ6/f$b;

    .line 10
    .line 11
    new-instance v1, LJ6/f$b;

    .line 12
    .line 13
    const-string v2, "EDIT_PLIST_SESSION"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, LJ6/f$b;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LJ6/f$b;->EDIT_PLIST_SESSION:LJ6/f$b;

    .line 20
    .line 21
    filled-new-array {v0, v1}, [LJ6/f$b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, LJ6/f$b;->$VALUES:[LJ6/f$b;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, LJ6/f$b;->$ENTRIES:Lhi/a;

    .line 32
    .line 33
    new-instance v0, LJ6/f$b$a;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 36
    .line 37
    .line 38
    sput-object v0, LJ6/f$b;->Companion:LJ6/f$b$a;

    .line 39
    .line 40
    invoke-static {}, LJ6/f$b;->values()[LJ6/f$b;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sput-object v0, LJ6/f$b;->allValues:[LJ6/f$b;

    .line 45
    .line 46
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
    iput p3, p0, LJ6/f$b;->type:I

    .line 5
    .line 6
    return-void
.end method

.method public static final synthetic a()[LJ6/f$b;
    .locals 1

    .line 1
    sget-object v0, LJ6/f$b;->allValues:[LJ6/f$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LJ6/f$b;
    .locals 1

    .line 1
    const-class v0, LJ6/f$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LJ6/f$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LJ6/f$b;
    .locals 1

    .line 1
    sget-object v0, LJ6/f$b;->$VALUES:[LJ6/f$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LJ6/f$b;

    .line 8
    .line 9
    return-object v0
.end method
