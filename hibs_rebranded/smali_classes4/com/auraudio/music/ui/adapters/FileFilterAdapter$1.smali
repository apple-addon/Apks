.class Lcom/auraudio/music/ui/adapters/FileFilterAdapter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/FileFilterAdapter;->getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

.field final synthetic val$isChecked:Z

.field final synthetic val$position:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/FileFilterAdapter;ZI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileFilterAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/ui/adapters/FileFilterAdapter$1;->val$isChecked:Z

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/ui/adapters/FileFilterAdapter$1;->val$position:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-boolean p1, p0, Lcom/auraudio/music/ui/adapters/FileFilterAdapter$1;->val$isChecked:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileFilterAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

    .line 6
    .line 7
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileFilterAdapter;->maps:Ljava/util/HashMap;

    .line 8
    .line 9
    iget v0, p0, Lcom/auraudio/music/ui/adapters/FileFilterAdapter$1;->val$position:I

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileFilterAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

    .line 21
    .line 22
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/FileFilterAdapter;->set:Ljava/util/Set;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileFilterAdapter;->access$000(Lcom/auraudio/music/ui/adapters/FileFilterAdapter;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget v1, p0, Lcom/auraudio/music/ui/adapters/FileFilterAdapter$1;->val$position:I

    .line 29
    .line 30
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ljava/io/File;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileFilterAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 46
    .line 47
    .line 48
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileFilterAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

    .line 49
    .line 50
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/FileFilterAdapter;->set:Ljava/util/Set;

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    new-array v1, v1, [Ljava/lang/String;

    .line 54
    .line 55
    invoke-interface {v0, v1}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, [Ljava/lang/String;

    .line 60
    .line 61
    iput-object v0, p1, Lcom/auraudio/music/ui/adapters/FileFilterAdapter;->result:[Ljava/lang/String;

    .line 62
    .line 63
    return-void
.end method
