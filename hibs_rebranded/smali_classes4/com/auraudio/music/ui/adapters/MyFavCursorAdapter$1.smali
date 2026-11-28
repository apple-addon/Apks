.class Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

.field final synthetic val$exitAppDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->val$exitAppDialog:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$000(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 13
    .line 14
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$000(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-ge v0, v1, :cond_0

    .line 23
    .line 24
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 25
    .line 26
    new-instance v2, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v3, "paixu   --"

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 37
    .line 38
    invoke-static {v3}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$000(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 57
    .line 58
    iget-object v2, v1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 59
    .line 60
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$000(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Ljava/lang/Integer;

    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    sub-int/2addr v1, v0

    .line 75
    invoke-virtual {v2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 76
    .line 77
    .line 78
    add-int/lit8 v0, v0, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 82
    .line 83
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 87
    .line 88
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->cancelSelect()V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 92
    .line 93
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$100(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)LP6/s1;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    if-nez v0, :cond_1

    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 100
    .line 101
    new-instance v1, LP6/s1;

    .line 102
    .line 103
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 104
    .line 105
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 106
    .line 107
    const v3, 0x7f140154

    .line 108
    .line 109
    .line 110
    invoke-direct {v1, v2, v3}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 111
    .line 112
    .line 113
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$102(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;LP6/s1;)LP6/s1;

    .line 114
    .line 115
    .line 116
    :cond_1
    new-instance v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1$1;

    .line 117
    .line 118
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1$1;-><init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;)V

    .line 119
    .line 120
    .line 121
    new-array p1, p1, [Ljava/lang/Void;

    .line 122
    .line 123
    invoke-virtual {v0, p1}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->val$exitAppDialog:LP6/A;

    .line 127
    .line 128
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 129
    .line 130
    .line 131
    return-void
.end method
