.class public final Ljavax/mail/Flags$Flag;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljavax/mail/Flags;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Flag"
.end annotation


# static fields
.field public static final ANSWERED:Ljavax/mail/Flags$Flag;

.field public static final DELETED:Ljavax/mail/Flags$Flag;

.field public static final DRAFT:Ljavax/mail/Flags$Flag;

.field public static final FLAGGED:Ljavax/mail/Flags$Flag;

.field public static final RECENT:Ljavax/mail/Flags$Flag;

.field public static final SEEN:Ljavax/mail/Flags$Flag;

.field public static final USER:Ljavax/mail/Flags$Flag;


# instance fields
.field private bit:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljavax/mail/Flags$Flag;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljavax/mail/Flags$Flag;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ljavax/mail/Flags$Flag;->ANSWERED:Ljavax/mail/Flags$Flag;

    .line 8
    .line 9
    new-instance v0, Ljavax/mail/Flags$Flag;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, v1}, Ljavax/mail/Flags$Flag;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ljavax/mail/Flags$Flag;->DELETED:Ljavax/mail/Flags$Flag;

    .line 16
    .line 17
    new-instance v0, Ljavax/mail/Flags$Flag;

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    invoke-direct {v0, v1}, Ljavax/mail/Flags$Flag;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Ljavax/mail/Flags$Flag;->DRAFT:Ljavax/mail/Flags$Flag;

    .line 24
    .line 25
    new-instance v0, Ljavax/mail/Flags$Flag;

    .line 26
    .line 27
    const/16 v1, 0x8

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljavax/mail/Flags$Flag;-><init>(I)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Ljavax/mail/Flags$Flag;->FLAGGED:Ljavax/mail/Flags$Flag;

    .line 33
    .line 34
    new-instance v0, Ljavax/mail/Flags$Flag;

    .line 35
    .line 36
    const/16 v1, 0x10

    .line 37
    .line 38
    invoke-direct {v0, v1}, Ljavax/mail/Flags$Flag;-><init>(I)V

    .line 39
    .line 40
    .line 41
    sput-object v0, Ljavax/mail/Flags$Flag;->RECENT:Ljavax/mail/Flags$Flag;

    .line 42
    .line 43
    new-instance v0, Ljavax/mail/Flags$Flag;

    .line 44
    .line 45
    const/16 v1, 0x20

    .line 46
    .line 47
    invoke-direct {v0, v1}, Ljavax/mail/Flags$Flag;-><init>(I)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Ljavax/mail/Flags$Flag;->SEEN:Ljavax/mail/Flags$Flag;

    .line 51
    .line 52
    new-instance v0, Ljavax/mail/Flags$Flag;

    .line 53
    .line 54
    const/high16 v1, -0x80000000

    .line 55
    .line 56
    invoke-direct {v0, v1}, Ljavax/mail/Flags$Flag;-><init>(I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Ljavax/mail/Flags$Flag;->USER:Ljavax/mail/Flags$Flag;

    .line 60
    .line 61
    return-void
.end method

.method private constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Ljavax/mail/Flags$Flag;->bit:I

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic access$0(Ljavax/mail/Flags$Flag;)I
    .locals 0

    .line 1
    iget p0, p0, Ljavax/mail/Flags$Flag;->bit:I

    .line 2
    .line 3
    return p0
.end method
