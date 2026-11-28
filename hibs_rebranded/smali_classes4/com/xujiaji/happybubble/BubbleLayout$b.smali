.class public final enum Lcom/xujiaji/happybubble/BubbleLayout$b;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/xujiaji/happybubble/BubbleLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/xujiaji/happybubble/BubbleLayout$b;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lcom/xujiaji/happybubble/BubbleLayout$b;

.field public static final enum c:Lcom/xujiaji/happybubble/BubbleLayout$b;

.field public static final enum d:Lcom/xujiaji/happybubble/BubbleLayout$b;

.field public static final enum e:Lcom/xujiaji/happybubble/BubbleLayout$b;

.field public static final synthetic f:[Lcom/xujiaji/happybubble/BubbleLayout$b;


# instance fields
.field public a:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 2
    .line 3
    const-string v1, "LEFT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/xujiaji/happybubble/BubbleLayout$b;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/xujiaji/happybubble/BubbleLayout$b;->b:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 11
    .line 12
    new-instance v1, Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 13
    .line 14
    const-string v4, "TOP"

    .line 15
    .line 16
    const/4 v5, 0x2

    .line 17
    invoke-direct {v1, v4, v3, v5}, Lcom/xujiaji/happybubble/BubbleLayout$b;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v1, Lcom/xujiaji/happybubble/BubbleLayout$b;->c:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 21
    .line 22
    new-instance v4, Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 23
    .line 24
    const-string v6, "RIGHT"

    .line 25
    .line 26
    const/4 v7, 0x3

    .line 27
    invoke-direct {v4, v6, v5, v7}, Lcom/xujiaji/happybubble/BubbleLayout$b;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v4, Lcom/xujiaji/happybubble/BubbleLayout$b;->d:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 31
    .line 32
    new-instance v6, Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 33
    .line 34
    const-string v8, "BOTTOM"

    .line 35
    .line 36
    const/4 v9, 0x4

    .line 37
    invoke-direct {v6, v8, v7, v9}, Lcom/xujiaji/happybubble/BubbleLayout$b;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v6, Lcom/xujiaji/happybubble/BubbleLayout$b;->e:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 41
    .line 42
    new-array v8, v9, [Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 43
    .line 44
    aput-object v0, v8, v2

    .line 45
    .line 46
    aput-object v1, v8, v3

    .line 47
    .line 48
    aput-object v4, v8, v5

    .line 49
    .line 50
    aput-object v6, v8, v7

    .line 51
    .line 52
    sput-object v8, Lcom/xujiaji/happybubble/BubbleLayout$b;->f:[Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 53
    .line 54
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
    iput p3, p0, Lcom/xujiaji/happybubble/BubbleLayout$b;->a:I

    .line 5
    .line 6
    return-void
.end method

.method public static a(I)Lcom/xujiaji/happybubble/BubbleLayout$b;
    .locals 2

    .line 1
    sget-object v0, Lcom/xujiaji/happybubble/BubbleLayout$b;->e:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq p0, v1, :cond_2

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p0, v1, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object v0, Lcom/xujiaji/happybubble/BubbleLayout$b;->d:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    sget-object v0, Lcom/xujiaji/happybubble/BubbleLayout$b;->c:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_2
    sget-object v0, Lcom/xujiaji/happybubble/BubbleLayout$b;->b:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 20
    .line 21
    :goto_0
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/xujiaji/happybubble/BubbleLayout$b;
    .locals 1

    .line 1
    const-class v0, Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/xujiaji/happybubble/BubbleLayout$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/xujiaji/happybubble/BubbleLayout$b;->f:[Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/xujiaji/happybubble/BubbleLayout$b;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 8
    .line 9
    return-object v0
.end method
