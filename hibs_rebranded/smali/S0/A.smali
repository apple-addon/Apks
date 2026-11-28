.class public interface abstract annotation LS0/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Lbc/e;
    value = .enum Lbc/a;->b:Lbc/a;
.end annotation

.annotation runtime Lbc/f;
    allowedTargets = {}
.end annotation

.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation LS0/A;
        deferred = false
        onDelete = 0x1
        onUpdate = 0x1
    .end subannotation
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS0/A$a;,
        LS0/A$b;
    }
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->CLASS:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {}
.end annotation


# static fields
.field public static final r:LS0/A$b;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final s:I = 0x1

.field public static final t:I = 0x2

.field public static final u:I = 0x3

.field public static final v:I = 0x4

.field public static final w:I = 0x5


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LS0/A$b;->a:LS0/A$b;

    .line 2
    .line 3
    sput-object v0, LS0/A;->r:LS0/A$b;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract childColumns()[Ljava/lang/String;
.end method

.method public abstract deferred()Z
.end method

.method public abstract entity()Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract onDelete()I
    .annotation build LS0/A$a;
    .end annotation
.end method

.method public abstract onUpdate()I
    .annotation build LS0/A$a;
    .end annotation
.end method

.method public abstract parentColumns()[Ljava/lang/String;
.end method
