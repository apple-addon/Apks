.class public final Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/CollectionItemView;
.implements Lcom/apple/android/music/model/extensions/Delegator;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "Lcom/apple/android/music/model/extensions/Delegator<",
        "Lcom/apple/android/music/model/CollectionItemView;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\t\n\u0002\u0008!\n\u0002\u0018\u0002\n\u0002\u0008?\n\u0002\u0010\u001f\n\u0002\u0010\u001e\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008.\n\u0002\u0010%\n\u0002\u0010$\n\u0002\u0008\'\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u0000 \u0093\u00022\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00010\u0002:\u0002\u0093\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bB\u0011\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\n\u0010\u000cJ\u0019\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J#\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\r\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u00050\u0019\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\u0018\u0010 \u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001\u00a2\u0006\u0004\u0008 \u0010!J\u0010\u0010#\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0004\u0008#\u0010$J\u0018\u0010&\u001a\n \u001f*\u0004\u0018\u00010%0%H\u0096\u0001\u00a2\u0006\u0004\u0008&\u0010\'J\u0018\u0010(\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008(\u0010!J\u0010\u0010*\u001a\u00020)H\u0096\u0001\u00a2\u0006\u0004\u0008*\u0010+J\u0018\u0010,\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001\u00a2\u0006\u0004\u0008,\u0010!J\'\u0010,\u001a\t\u0018\u00010\u0006\u00a2\u0006\u0002\u0008-2\u000e\u0010\u0015\u001a\n \u001f*\u0004\u0018\u00010\u00140\u0014H\u0097\u0001\u00a2\u0006\u0004\u0008,\u0010.J\u0018\u0010/\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008/\u0010!J\'\u0010/\u001a\t\u0018\u00010\u0006\u00a2\u0006\u0002\u0008-2\u000e\u0010\u0015\u001a\n \u001f*\u0004\u0018\u00010\u00140\u0014H\u0097\u0001\u00a2\u0006\u0004\u0008/\u0010.J\u0018\u00100\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u00080\u0010!JR\u00102\u001a\n \u001f*\u0004\u0018\u00010\u00060\u000628\u00101\u001a(\u0012\u000c\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\u0008\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005\"\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u00082\u00103J6\u00104\u001a(\u0012\u000c\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\u0008\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0097\u0001\u00a2\u0006\u0004\u00084\u00105J\u0010\u00106\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0004\u00086\u0010$J\u0018\u00108\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0004\u00088\u00109J\u0010\u0010:\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0004\u0008:\u0010$J\u0018\u0010<\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0004\u0008<\u00109J\u0018\u0010?\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020=H\u0096\u0001\u00a2\u0006\u0004\u0008?\u0010@J\u0010\u0010A\u001a\u00020=H\u0096\u0001\u00a2\u0006\u0004\u0008A\u0010BJ\u0018\u0010C\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008C\u0010!J\u0018\u0010D\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001\u00a2\u0006\u0004\u0008D\u0010!J\u0018\u0010E\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001\u00a2\u0006\u0004\u0008E\u0010!J\u0018\u0010F\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001\u00a2\u0006\u0004\u0008F\u0010!J\u0018\u0010G\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001\u00a2\u0006\u0004\u0008G\u0010!J\u0018\u0010H\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001\u00a2\u0006\u0004\u0008H\u0010!J\u0018\u0010I\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008I\u0010!J \u0010K\u001a\u00020\u000e2\u000e\u0010J\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008K\u0010\u0010J\u0010\u0010L\u001a\u00020\u0008H\u0097\u0001\u00a2\u0006\u0004\u0008L\u0010MJ\u0018\u0010N\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008N\u0010!J\u0010\u0010O\u001a\u00020\u0008H\u0097\u0001\u00a2\u0006\u0004\u0008O\u0010MJ\u0010\u0010P\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0004\u0008P\u0010MJ\u0010\u0010Q\u001a\u00020\u0008H\u0097\u0001\u00a2\u0006\u0004\u0008Q\u0010MJ\u0010\u0010R\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0004\u0008R\u0010$J \u0010T\u001a\u00020\u000e2\u000e\u0010S\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008T\u0010\u0010J0\u0010T\u001a\u00020\u000e2\u000e\u0010S\u001a\n \u001f*\u0004\u0018\u00010\u00060\u00062\u000e\u0010\u0015\u001a\n \u001f*\u0004\u0018\u00010\u00140\u0014H\u0096\u0001\u00a2\u0006\u0004\u0008T\u0010\u0016J\u0010\u0010U\u001a\u00020=H\u0096\u0001\u00a2\u0006\u0004\u0008U\u0010BJ\u0010\u0010V\u001a\u00020=H\u0096\u0001\u00a2\u0006\u0004\u0008V\u0010BJ\u0018\u0010X\u001a\u00020\u000e2\u0006\u0010W\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0004\u0008X\u0010YJ\u0018\u0010[\u001a\u00020\u000e2\u0006\u0010Z\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0004\u0008[\u0010YJ\u0010\u0010\\\u001a\u00020\"H\u0097\u0001\u00a2\u0006\u0004\u0008\\\u0010$J\u0010\u0010]\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0004\u0008]\u0010$J\u0010\u0010^\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0004\u0008^\u0010MJ\u0017\u0010`\u001a\t\u0018\u00010_\u00a2\u0006\u0002\u0008-H\u0097\u0001\u00a2\u0006\u0004\u0008`\u0010aJ!\u0010c\u001a\u00020\u000e2\u000f\u0008\u0001\u0010b\u001a\t\u0018\u00010\u0006\u00a2\u0006\u0002\u0008-H\u0096\u0001\u00a2\u0006\u0004\u0008c\u0010\u0010J\u0010\u0010d\u001a\u00020)H\u0097\u0001\u00a2\u0006\u0004\u0008d\u0010+J\u0018\u0010f\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020)H\u0096\u0001\u00a2\u0006\u0004\u0008f\u0010gJ\u0018\u0010h\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008h\u0010!J\u0018\u0010i\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008i\u0010!J \u0010k\u001a\u00020\u000e2\u000e\u0010j\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008k\u0010\u0010J\u0010\u0010l\u001a\u00020\u0008H\u0097\u0001\u00a2\u0006\u0004\u0008l\u0010MJ\u0010\u0010m\u001a\u00020\u0008H\u0097\u0001\u00a2\u0006\u0004\u0008m\u0010MJ\u0018\u0010o\u001a\u00020\u000e2\u0006\u0010n\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0004\u0008o\u0010YJ \u0010q\u001a\u00020\u000e2\u000e\u0010p\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008q\u0010\u0010J \u0010s\u001a\u00020\u000e2\u000e\u0010r\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008s\u0010\u0010J\u0010\u0010t\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0004\u0008t\u0010MJ\u0010\u0010u\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0004\u0008u\u0010MJ\u0010\u0010v\u001a\u00020=H\u0096\u0001\u00a2\u0006\u0004\u0008v\u0010BJ\u0010\u0010w\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0004\u0008w\u0010MJ\u0010\u0010x\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0004\u0008x\u0010MJ\u0018\u0010y\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008y\u0010!J \u0010{\u001a\u00020\u000e2\u000e\u0010z\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0004\u0008{\u0010\u0010J\u0010\u0010|\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0004\u0008|\u0010MJ\u0010\u0010}\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0004\u0008}\u0010MJ\u0018\u0010~\u001a\u00020\u000e2\u0006\u0010}\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0004\u0008~\u0010YJ\u0010\u0010\u007f\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0004\u0008\u007f\u0010MJ\u001b\u0010\u0081\u0001\u001a\u00020\u000e2\u0007\u0010\u0080\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u0081\u0001\u0010YJ\u0012\u0010\u0082\u0001\u001a\u00020\u0008H\u0097\u0001\u00a2\u0006\u0005\u0008\u0082\u0001\u0010MJ\u0012\u0010\u0083\u0001\u001a\u00020)H\u0096\u0001\u00a2\u0006\u0005\u0008\u0083\u0001\u0010+J\u001b\u0010\u0085\u0001\u001a\u00020\u000e2\u0007\u0010\u0084\u0001\u001a\u00020)H\u0096\u0001\u00a2\u0006\u0005\u0008\u0085\u0001\u0010gJ\u001a\u0010\u0086\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u0086\u0001\u0010!J#\u0010\u0088\u0001\u001a\u00020\u000e2\u000f\u0010\u0087\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u0088\u0001\u0010\u0010J\u001a\u0010\u0089\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u0089\u0001\u0010!J#\u0010\u008b\u0001\u001a\u00020\u000e2\u000f\u0010\u008a\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u008b\u0001\u0010\u0010J\u001a\u0010\u008c\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u008c\u0001\u0010!J#\u0010\u008e\u0001\u001a\u00020\u000e2\u000f\u0010\u008d\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u008e\u0001\u0010\u0010J\u0012\u0010\u008f\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u008f\u0001\u0010$J\u001b\u0010\u0091\u0001\u001a\u00020\u000e2\u0007\u0010\u0090\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u0091\u0001\u00109J\u001b\u0010\u0093\u0001\u001a\u00020\u000e2\u0007\u0010\u0092\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u0093\u0001\u00109J\u0012\u0010\u0094\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u0094\u0001\u0010MJ\u001b\u0010\u0096\u0001\u001a\u00020\u000e2\u0007\u0010\u0095\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u0096\u0001\u0010YJ\u0012\u0010\u0097\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u0097\u0001\u0010$J\u001a\u0010\u0098\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u0098\u0001\u0010!J#\u0010\u009a\u0001\u001a\u00020\u000e2\u000f\u0010\u0099\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u009a\u0001\u0010\u0010J\u0012\u0010\u009b\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u009b\u0001\u0010$J\u0012\u0010\u009c\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u009c\u0001\u0010MJ#\u0010\u009e\u0001\u001a\u00020\u000e2\u000f\u0010\u009d\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00010\u0001H\u0096\u0001\u00a2\u0006\u0005\u0008\u009e\u0001\u0010\u000cJ9\u0010\u00a1\u0001\u001a(\u0012\u000c\u0012\n \u001f*\u0004\u0018\u00010\u00010\u0001 \u001f*\u0013\u0012\u000c\u0012\n \u001f*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00a0\u00010\u009f\u0001H\u0096\u0001\u00a2\u0006\u0006\u0008\u00a1\u0001\u0010\u00a2\u0001J\u001b\u0010\u00a4\u0001\u001a\u00020\u000e2\u0007\u0010\u00a3\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u00a4\u0001\u00109J\u0012\u0010\u00a5\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u00a5\u0001\u0010$J#\u0010\u00a6\u0001\u001a\u00020\u000e2\u000f\u0010\u00a3\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00a6\u0001\u0010\u0010J\u0019\u0010\u00a7\u0001\u001a\t\u0018\u00010\u0006\u00a2\u0006\u0002\u0008-H\u0097\u0001\u00a2\u0006\u0005\u0008\u00a7\u0001\u0010!J8\u0010\u00a8\u0001\u001a(\u0012\u000c\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\u0008\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0096\u0001\u00a2\u0006\u0005\u0008\u00a8\u0001\u00105JA\u0010\u00aa\u0001\u001a\u00020\u000e2-\u0010\u00a9\u0001\u001a(\u0012\u000c\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\u0008\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0096\u0001\u00a2\u0006\u0005\u0008\u00aa\u0001\u0010\u0013J\u001d\u0010\u00ac\u0001\u001a\u000c \u001f*\u0005\u0018\u00010\u00ab\u00010\u00ab\u0001H\u0096\u0001\u00a2\u0006\u0006\u0008\u00ac\u0001\u0010\u00ad\u0001J&\u0010\u00af\u0001\u001a\u00020\u000e2\u0011\u0010\u00ae\u0001\u001a\u000c \u001f*\u0005\u0018\u00010\u00ab\u00010\u00ab\u0001H\u0096\u0001\u00a2\u0006\u0006\u0008\u00af\u0001\u0010\u00b0\u0001J\u001d\u0010\u00b2\u0001\u001a\u000c \u001f*\u0005\u0018\u00010\u00b1\u00010\u00b1\u0001H\u0096\u0001\u00a2\u0006\u0006\u0008\u00b2\u0001\u0010\u00b3\u0001J&\u0010\u00b5\u0001\u001a\u00020\u000e2\u0011\u0010\u00b4\u0001\u001a\u000c \u001f*\u0005\u0018\u00010\u00b1\u00010\u00b1\u0001H\u0096\u0001\u00a2\u0006\u0006\u0008\u00b5\u0001\u0010\u00b6\u0001J\u0012\u0010\u00b7\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00b7\u0001\u0010MJ\u001b\u0010\u00b9\u0001\u001a\u00020\u000e2\u0007\u0010\u00b8\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00b9\u0001\u0010YJ\u001b\u0010\u00bb\u0001\u001a\u00020\u000e2\u0007\u0010\u00ba\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00bb\u0001\u0010YJ\u0012\u0010\u00bc\u0001\u001a\u00020\u0008H\u0097\u0001\u00a2\u0006\u0005\u0008\u00bc\u0001\u0010MJ\u0012\u0010\u00bd\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00bd\u0001\u0010MJ\u001b\u0010\u00bf\u0001\u001a\u00020\u000e2\u0007\u0010\u00be\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00bf\u0001\u0010YJ#\u0010\u00c1\u0001\u001a\u00020\u000e2\u000f\u0010\u00c0\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00c1\u0001\u0010\u0010J\u001a\u0010\u00c2\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00c2\u0001\u0010!J\u0012\u0010\u00c3\u0001\u001a\u00020=H\u0096\u0001\u00a2\u0006\u0005\u0008\u00c3\u0001\u0010BJ\u001b\u0010\u00c5\u0001\u001a\u00020\u000e2\u0007\u0010\u00c4\u0001\u001a\u00020=H\u0096\u0001\u00a2\u0006\u0005\u0008\u00c5\u0001\u0010@J\u001a\u0010\u00c6\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00c6\u0001\u0010!J#\u0010\u00c8\u0001\u001a\u00020\u000e2\u000f\u0010\u00c7\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00c8\u0001\u0010\u0010J\u001a\u0010\u00c9\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00c9\u0001\u0010!J\u001a\u0010\u00ca\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00ca\u0001\u0010!J\u001a\u0010\u00cb\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00cb\u0001\u0010!J\u001a\u0010\u00cc\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00cc\u0001\u0010!J\u001a\u0010\u00cd\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00cd\u0001\u0010!J\u001a\u0010\u00ce\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00ce\u0001\u0010!J\u001a\u0010\u00cf\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00cf\u0001\u0010!J#\u0010\u00d1\u0001\u001a\u00020\u000e2\u000f\u0010\u00d0\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00d1\u0001\u0010\u0010J\u001a\u0010\u00d2\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00d2\u0001\u0010!J#\u0010\u00d4\u0001\u001a\u00020\u000e2\u000f\u0010\u00d3\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00d4\u0001\u0010\u0010J8\u0010\u00d5\u0001\u001a(\u0012\u000c\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\u0008\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0096\u0001\u00a2\u0006\u0005\u0008\u00d5\u0001\u00105JA\u0010\u00d7\u0001\u001a\u00020\u000e2-\u0010\u00d6\u0001\u001a(\u0012\u000c\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\u0008\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0096\u0001\u00a2\u0006\u0005\u0008\u00d7\u0001\u0010\u0013J\u0012\u0010\u00d8\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00d8\u0001\u0010MJ\u001a\u0010\u00d9\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00d9\u0001\u0010!J#\u0010\u00db\u0001\u001a\u00020\u000e2\u000f\u0010\u00da\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00db\u0001\u0010\u0010J3\u0010\u00db\u0001\u001a\u00020\u000e2\u000e\u0008\u0001\u0010\u00dc\u0001\u001a\u00070\u0014\u00a2\u0006\u0002\u0008-2\u000e\u0008\u0001\u0010\u00dd\u0001\u001a\u00070\u0006\u00a2\u0006\u0002\u0008-H\u0096\u0001\u00a2\u0006\u0006\u0008\u00db\u0001\u0010\u00de\u0001J\u001a\u0010\u00df\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00df\u0001\u0010!J]\u0010\u00e2\u0001\u001aL\u0012\u000c\u0012\n \u001f*\u0004\u0018\u00010\u00140\u0014\u0012\u000c\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*$\u0012\u000c\u0012\n \u001f*\u0004\u0018\u00010\u00140\u0014\u0012\u000c\u0012\n \u001f*\u0004\u0018\u00010\u00060\u00060\u00e1\u0001\u00a2\u0006\u0002\u0008-0\u00e0\u0001\u00a2\u0006\u0002\u0008-H\u0097\u0001\u00a2\u0006\u0006\u0008\u00e2\u0001\u0010\u00e3\u0001J\u0012\u0010\u00e4\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00e4\u0001\u0010MJ\u001b\u0010\u00e5\u0001\u001a\u00020\u000e2\u0007\u0010\u00e4\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00e5\u0001\u0010YJ\u001b\u0010\u00e7\u0001\u001a\u00020\u000e2\u0007\u0010\u00e6\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00e7\u0001\u0010YJ\u0012\u0010\u00e8\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00e8\u0001\u0010MJ\u001a\u0010\u00e9\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001\u00a2\u0006\u0005\u0008\u00e9\u0001\u0010!J\u001b\u0010\u00eb\u0001\u001a\u00020\u000e2\u0007\u0010\u00ea\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u00eb\u0001\u00109J\u0012\u0010\u00ec\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u00ec\u0001\u0010$J\u001b\u0010\u00ee\u0001\u001a\u00020\u000e2\u0007\u0010\u00ed\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u00ee\u0001\u00109J\u0012\u0010\u00ef\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u00ef\u0001\u0010$J\u001b\u0010\u00f1\u0001\u001a\u00020\u000e2\u0007\u0010\u00f0\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00f1\u0001\u0010YJ\u0012\u0010\u00f2\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00f2\u0001\u0010MJ\u0012\u0010\u00f3\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00f3\u0001\u0010MJ\u001b\u0010\u00f5\u0001\u001a\u00020\u000e2\u0007\u0010\u00f4\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00f5\u0001\u0010YJ\u0012\u0010\u00f6\u0001\u001a\u00020=H\u0096\u0001\u00a2\u0006\u0005\u0008\u00f6\u0001\u0010BJ\u001b\u0010\u00f8\u0001\u001a\u00020\u000e2\u0007\u0010\u00f7\u0001\u001a\u00020=H\u0096\u0001\u00a2\u0006\u0005\u0008\u00f8\u0001\u0010@J\u001b\u0010\u00f9\u0001\u001a\u00020\u000e2\u0007\u0010\u00ed\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u00f9\u0001\u00109J\u0012\u0010\u00fa\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u00fa\u0001\u0010$J\u001b\u0010\u00fc\u0001\u001a\u00020\u000e2\u0007\u0010\u00fb\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u00fc\u0001\u00109J\u0012\u0010\u00fd\u0001\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u00fd\u0001\u0010$J\u0012\u0010\u00fe\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00fe\u0001\u0010MJ\u001b\u0010\u0080\u0002\u001a\u00020\u000e2\u0007\u0010\u00ff\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u0080\u0002\u0010YJ\u0012\u0010\u00ff\u0001\u001a\u00020\u0008H\u0096\u0001\u00a2\u0006\u0005\u0008\u00ff\u0001\u0010MJ\u0012\u0010\u0081\u0002\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u0081\u0002\u0010$J\u001b\u0010\u0083\u0002\u001a\u00020\u000e2\u0007\u0010\u0082\u0002\u001a\u00020\"H\u0096\u0001\u00a2\u0006\u0005\u0008\u0083\u0002\u00109J\u0012\u0010\u0084\u0002\u001a\u00020=H\u0096\u0001\u00a2\u0006\u0005\u0008\u0084\u0002\u0010BJ\u001b\u0010\u0085\u0002\u001a\u00020\u000e2\u0007\u0010\u0084\u0002\u001a\u00020=H\u0096\u0001\u00a2\u0006\u0005\u0008\u0085\u0002\u0010@J\u0012\u0010\u0086\u0002\u001a\u00020=H\u0096\u0001\u00a2\u0006\u0005\u0008\u0086\u0002\u0010BJ\u001b\u0010\u0088\u0002\u001a\u00020\u000e2\u0007\u0010\u0087\u0002\u001a\u00020=H\u0096\u0001\u00a2\u0006\u0005\u0008\u0088\u0002\u0010@J&\u0010\u008b\u0002\u001a\u00020\u000e2\u0011\u0010\u008a\u0002\u001a\u000c \u001f*\u0005\u0018\u00010\u0089\u00020\u0089\u0002H\u0096\u0001\u00a2\u0006\u0006\u0008\u008b\u0002\u0010\u008c\u0002J&\u0010\u008d\u0002\u001a\u00020\u000e2\u0011\u0010\u008a\u0002\u001a\u000c \u001f*\u0005\u0018\u00010\u0089\u00020\u0089\u0002H\u0096\u0001\u00a2\u0006\u0006\u0008\u008d\u0002\u0010\u008c\u0002J\u001b\u0010\u008e\u0002\u001a\u00020\u000e2\u0008\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0005\u0008\u008e\u0002\u0010\u0010J \u0010\u008e\u0002\u001a\u00020\u000e2\r\u0010\u008f\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005H\u0002\u00a2\u0006\u0005\u0008\u008e\u0002\u0010\u0013R\u0015\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0003\u0010\u0090\u0002R!\u0010\u0007\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0007\u0010\u0091\u0002R\u0015\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\t\u0010\u0092\u0002\u00a8\u0006\u0094\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "Lcom/apple/android/music/model/extensions/Delegator;",
        "item",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "",
        "liveImageUrls",
        "",
        "alwaysPostImageUrls",
        "<init>",
        "(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;Z)V",
        "(Lcom/apple/android/music/model/CollectionItemView;)V",
        "imageUrl",
        "",
        "setImageUrl",
        "(Ljava/lang/String;)V",
        "urls",
        "setImageUrls",
        "([Ljava/lang/String;)V",
        "Lcom/apple/android/music/model/ArtworkVariantType;",
        "variantType",
        "(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V",
        "getDelegate",
        "()Lcom/apple/android/music/model/CollectionItemView;",
        "Landroidx/lifecycle/H;",
        "getLiveImageUrls",
        "()Landroidx/lifecycle/H;",
        "notifyInitialImageUrl",
        "()V",
        "notifyWithoutArtworkToken",
        "kotlin.jvm.PlatformType",
        "getCaption",
        "()Ljava/lang/String;",
        "",
        "getContentType",
        "()I",
        "Landroid/graphics/drawable/Drawable;",
        "getIconDrawable",
        "()Landroid/graphics/drawable/Drawable;",
        "getId",
        "",
        "getImageAspectRatio",
        "()F",
        "getImageUrl",
        "Lkotlin/jvm/internal/EnhancedNullability;",
        "(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;",
        "getImageUrlCacheKey",
        "getSecondaryImageUrl",
        "types",
        "getImageUrlWithEditorialType",
        "([Ljava/lang/String;)Ljava/lang/String;",
        "getImageUrls",
        "()[Ljava/lang/String;",
        "getPosition",
        "position",
        "setPosition",
        "(I)V",
        "getPositionInPlaylist",
        "positionInPlaylist",
        "setPositionInPlaylist",
        "",
        "playlistItemPersistentId",
        "setPlaylistItemPersistentId",
        "(J)V",
        "getPlaylistItemPersistentId",
        "()J",
        "getShortUrl",
        "getSubTitle",
        "getSecondarySubTitle",
        "getStationProviderName",
        "getTitle",
        "getDescription",
        "getUrl",
        "url",
        "setUrl",
        "isDownloaded",
        "()Z",
        "getLabel",
        "isExplicit",
        "isPlayableContent",
        "isInLibrary",
        "getLibraryContainerState",
        "cacheKey",
        "setImageUrlCacheKey",
        "getPersistentId",
        "getCollectionPersistentId",
        "inLibrary",
        "setInLibrary",
        "(Z)V",
        "downloaded",
        "setDownloaded",
        "getLikeState",
        "getPinAction",
        "isPinned",
        "Lcom/apple/android/music/model/ArtworkVariantsInfo;",
        "getArtworkVariantsInfo",
        "()Lcom/apple/android/music/model/ArtworkVariantsInfo;",
        "artworkVariantsInfo",
        "setArtworkVariantsInfo",
        "getProgress",
        "progress",
        "setProgress",
        "(F)V",
        "getRoomUrl",
        "getShortDescription",
        "subTitle",
        "setSubTitle",
        "isFollowing",
        "isLoading",
        "following",
        "setFollowing",
        "description",
        "setDescription",
        "title",
        "setTitle",
        "isAvailable",
        "isFolder",
        "getParentPersistentId",
        "isLinkExternal",
        "isSmart",
        "getRecommendationId",
        "recommendationId",
        "setRecommendationId",
        "isCompact",
        "isSmartGenius",
        "setIsSmartGenius",
        "isDividerVisible",
        "visible",
        "setDividerVisible",
        "isPopular",
        "getPopularity",
        "popularity",
        "setPopularity",
        "getWorkName",
        "workName",
        "setWorkName",
        "getMovementName",
        "movementName",
        "setMovementName",
        "getPieceId",
        "pieceId",
        "setPieceId",
        "getShowWorkAsDisplayName",
        "showWorkAsDisplayName",
        "setShowWorkAsDisplayName",
        "number",
        "setMovementNumber",
        "isImpressionEnabled",
        "enabled",
        "setImpressionEnabled",
        "getKind",
        "getWorkArtistName",
        "workArtist",
        "setWorkArtist",
        "getMovementNumber",
        "isGroupedCollection",
        "profile",
        "addSocialProfile",
        "",
        "",
        "getSocialProfiles",
        "()Ljava/util/Collection;",
        "color",
        "setBackgroundColor",
        "getBackgroundColor",
        "setArtworkBGColor",
        "getArtworkBGColor",
        "getArtworkJoeColors",
        "joeColors",
        "setArtworkJoeColors",
        "Lcom/apple/android/music/model/CoverArtworkRecipe;",
        "getCoverArtworkRecipe",
        "()Lcom/apple/android/music/model/CoverArtworkRecipe;",
        "recipe",
        "setCoverArtworkRecipe",
        "(Lcom/apple/android/music/model/CoverArtworkRecipe;)V",
        "Lcom/apple/android/music/model/SocialProfileStatus;",
        "getSocialProfileFollowStatus",
        "()Lcom/apple/android/music/model/SocialProfileStatus;",
        "status",
        "setSocialProfileFollowStatus",
        "(Lcom/apple/android/music/model/SocialProfileStatus;)V",
        "isSharedPlaylist",
        "isPublic",
        "setSharedPlaylist",
        "editable",
        "setEditable",
        "isEditable",
        "isHiddenOnSocialProfile",
        "isHidden",
        "setHiddenOnSocialProfile",
        "reason",
        "setReason",
        "getReason",
        "getFileSize",
        "fileSize",
        "setFileSize",
        "getCropCode",
        "cropCode",
        "setCropCode",
        "getContentTitle1",
        "getContentBody1",
        "getContentTitle2",
        "getContentBody2",
        "getContentTitle3",
        "getContentBody3",
        "getSectionName",
        "sectionName",
        "setSectionName",
        "getSectionTitle",
        "sectionTitle",
        "setSectionTitle",
        "getFormerIds",
        "formerIds",
        "setFormerIds",
        "isPreOrder",
        "getCollectionId",
        "artworkToken",
        "setArtworkToken",
        "type",
        "token",
        "(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V",
        "getArtworkToken",
        "",
        "",
        "getAllArtworkTokens",
        "()Ljava/util/Map;",
        "isPlaying",
        "setPlaying",
        "hasExtraBackgroundColor",
        "setHasExtraBackgroundColor",
        "getHasExtraBackgroundColor",
        "getNameRaw",
        "searchWeight",
        "setSearchWeight",
        "getSearchWeight",
        "audioTraits",
        "setAudioTraits",
        "getAudioTraits",
        "IsMediaKindVideo",
        "setIsMediaKindVideo",
        "getIsMediaKindVideo",
        "getIsMasteredForItunes",
        "isMasteredForItunes",
        "setIsMasteredForItunes",
        "getReportingAdamId",
        "reportingAdamId",
        "setReportingAdamId",
        "setCachedAudioTraits",
        "getCachedAudioTraits",
        "audioTrait",
        "setDownloadedAudioTrait",
        "getDownloadedAudioTrait",
        "isArtistUploadedContent",
        "isFromCollaborativeContainer",
        "setIsFromCollaborativeContainer",
        "containerCollaboratorStatus",
        "collaboratorStatus",
        "setContainerCollaboratorStatus",
        "reactionCount",
        "setReactionCount",
        "getAssetAdamId",
        "assetAdamId",
        "setAssetAdamId",
        "Landroidx/databinding/h$a;",
        "callback",
        "addOnPropertyChangedCallback",
        "(Landroidx/databinding/h$a;)V",
        "removeOnPropertyChangedCallback",
        "post",
        "imageUrls",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "Landroidx/lifecycle/MutableLiveData;",
        "Z",
        "Companion",
        "SV_DataModel_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final alwaysPostImageUrls:Z

.field private final item:Lcom/apple/android/music/model/CollectionItemView;

.field private final liveImageUrls:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->Companion:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView$Companion;

    .line 8
    .line 9
    const-string v0, "DelegatingCollectionItemView"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 7

    const-string v0, "item"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v3, Landroidx/lifecycle/MutableLiveData;

    invoke-direct {v3}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;ZILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    const-string v0, "item"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "liveImageUrls"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    iput-object p2, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 3
    iput-boolean p3, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->alwaysPostImageUrls:Z

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;ZILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 4
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;Z)V

    return-void
.end method

.method private final post(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    invoke-virtual {v0}, Landroidx/lifecycle/H;->hasObservers()Z

    move-result v0

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->alwaysPostImageUrls:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    return-void

    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void

    .line 4
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method

.method private final post([Ljava/lang/String;)V
    .locals 6

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    invoke-virtual {v0}, Landroidx/lifecycle/H;->hasObservers()Z

    move-result v0

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->alwaysPostImageUrls:Z

    if-eqz v0, :cond_1

    :cond_0
    move-object v0, p1

    goto :goto_0

    .line 6
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/16 v5, 0x3f

    move-object v0, p1

    invoke-static/range {v0 .. v5}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    return-void

    .line 7
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public addOnPropertyChangedCallback(Landroidx/databinding/h$a;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->addOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addSocialProfile(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->addSocialProfile(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public containerCollaboratorStatus()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->containerCollaboratorStatus()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getAllArtworkTokens()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/apple/android/music/model/ArtworkVariantType;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getAllArtworkTokens()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getAllArtworkTokens(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public getArtworkBGColor()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getArtworkJoeColors()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkJoeColors()[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getArtworkToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkToken()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getArtworkVariantsInfo()Lcom/apple/android/music/model/ArtworkVariantsInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkVariantsInfo()Lcom/apple/android/music/model/ArtworkVariantsInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getAssetAdamId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getAssetAdamId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getAudioTraits()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getAudioTraits()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getBackgroundColor()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getBackgroundColor()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCachedAudioTraits()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCachedAudioTraits()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCaption()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCaption()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getCollectionId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getCollectionPersistentId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionPersistentId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getContentBody1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentBody1()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getContentBody2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentBody2()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getContentBody3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentBody3()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getContentTitle1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentTitle1()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getContentTitle2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentTitle2()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getContentTitle3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentTitle3()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getContentType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCoverArtworkRecipe()Lcom/apple/android/music/model/CoverArtworkRecipe;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCoverArtworkRecipe()Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getCropCode()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCropCode()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getDelegate()Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    return-object p0
.end method

.method public bridge synthetic getDelegate()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getDelegate()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    return-object p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getDownloadedAudioTrait()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getDownloadedAudioTrait()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getFileSize()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getFileSize()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getFormerIds()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getFormerIds()[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getHasExtraBackgroundColor()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getHasExtraBackgroundColor()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getIconDrawable()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getIconDrawable()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getImageAspectRatio()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getImageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public getImageUrl(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public getImageUrlCacheKey()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlCacheKey()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public getImageUrlCacheKey(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlCacheKey(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public varargs getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getImageUrls()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getIsMasteredForItunes()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getIsMasteredForItunes()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getIsMediaKindVideo()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getIsMediaKindVideo()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getKind()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getKind()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getLabel()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getLabel()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getLibraryContainerState()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getLibraryContainerState()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getLikeState()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getLiveImageUrls()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMovementName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getMovementName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getMovementNumber()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getMovementNumber()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getNameRaw()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getNameRaw()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getParentPersistentId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getParentPersistentId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getPersistentId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getPieceId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPieceId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getPinAction()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPinAction()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPlaylistItemPersistentId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPlaylistItemPersistentId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getPopularity()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPopularity()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPosition()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPosition()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPositionInPlaylist()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPositionInPlaylist()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getProgress()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getProgress()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getReason()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getReason()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getRecommendationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getReportingAdamId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getReportingAdamId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getRoomUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getRoomUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getSearchWeight()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSearchWeight()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getSecondaryImageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSecondaryImageUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getSecondarySubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getSectionName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSectionName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getSectionTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSectionTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getShortDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getShortDescription()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getShortUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getShowWorkAsDisplayName()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getShowWorkAsDisplayName()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getSocialProfiles()Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfiles()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getStationProviderName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getStationProviderName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getWorkArtistName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getWorkArtistName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getWorkName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getWorkName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public isArtistUploadedContent()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isArtistUploadedContent()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isAvailable()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isAvailable()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isCompact()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isCompact()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isDividerVisible()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isDividerVisible()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isDownloaded()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isEditable()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isEditable()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isExplicit()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isFolder()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isFolder()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isFollowing()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isFollowing()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isFromCollaborativeContainer()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isFromCollaborativeContainer()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isGroupedCollection()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isGroupedCollection()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isHiddenOnSocialProfile()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isHiddenOnSocialProfile()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isImpressionEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isImpressionEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isInLibrary()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isLinkExternal()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isLinkExternal()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isLoading()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isLoading()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isPinned()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPinned()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isPlayableContent()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPlayableContent()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isPlaying()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPlaying()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isPopular()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPopular()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isPreOrder()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPreOrder()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isSharedPlaylist()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isSharedPlaylist()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isSmart()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isSmart()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isSmartGenius()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isSmartGenius()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final notifyInitialImageUrl()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkToken()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    new-array v0, v0, [Ljava/lang/String;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 32
    .line 33
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const/4 v2, 0x0

    .line 38
    aput-object v1, v0, v2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 42
    .line 43
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 48
    .line 49
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final notifyWithoutArtworkToken()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkToken()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 31
    .line 32
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->post(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public reactionCount()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->reactionCount()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public removeOnPropertyChangedCallback(Landroidx/databinding/h$a;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->removeOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setArtworkBGColor(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setArtworkBGColor(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setArtworkJoeColors([Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setArtworkJoeColors([Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "type"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "token"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/model/CollectionItemView;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    return-void
.end method

.method public setArtworkToken(Ljava/lang/String;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setArtworkToken(Ljava/lang/String;)V

    return-void
.end method

.method public setArtworkVariantsInfo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setArtworkVariantsInfo(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setAssetAdamId(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/model/CollectionItemView;->setAssetAdamId(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setAudioTraits(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setAudioTraits(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setBackgroundColor(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setBackgroundColor(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setCachedAudioTraits(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setCachedAudioTraits(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setContainerCollaboratorStatus(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setContainerCollaboratorStatus(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setCoverArtworkRecipe(Lcom/apple/android/music/model/CoverArtworkRecipe;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setCoverArtworkRecipe(Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setCropCode(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setCropCode(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setDescription(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setDescription(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setDividerVisible(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setDividerVisible(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setDownloaded(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setDownloaded(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setDownloadedAudioTrait(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setDownloadedAudioTrait(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setEditable(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setEditable(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setFileSize(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/model/CollectionItemView;->setFileSize(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setFollowing(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setFollowing(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setFormerIds([Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setFormerIds([Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setHasExtraBackgroundColor(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setHasExtraBackgroundColor(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setHiddenOnSocialProfile(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setHiddenOnSocialProfile(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setImageUrl(Ljava/lang/String;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {v0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->post(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->post(Ljava/lang/String;)V

    return-void
.end method

.method public setImageUrlCacheKey(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrlCacheKey(Ljava/lang/String;)V

    return-void
.end method

.method public setImageUrlCacheKey(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrlCacheKey(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    return-void
.end method

.method public setImageUrls([Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "urls"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrls([Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->post([Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setImpressionEnabled(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setImpressionEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setInLibrary(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setInLibrary(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setIsFromCollaborativeContainer(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setIsFromCollaborativeContainer(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setIsMasteredForItunes(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setIsMasteredForItunes(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setIsMediaKindVideo(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setIsMediaKindVideo(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setIsSmartGenius(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setIsSmartGenius(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setMovementName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setMovementName(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setMovementNumber(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setMovementNumber(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPieceId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setPieceId(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPlaying(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setPlaying(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPlaylistItemPersistentId(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/model/CollectionItemView;->setPlaylistItemPersistentId(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPopularity(F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setPopularity(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPosition(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setPosition(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPositionInPlaylist(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setPositionInPlaylist(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setProgress(F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setProgress(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setReactionCount(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/model/CollectionItemView;->setReactionCount(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setReason(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setReason(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setRecommendationId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setReportingAdamId(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/model/CollectionItemView;->setReportingAdamId(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSearchWeight(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setSearchWeight(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSectionName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setSectionName(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSectionTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setSectionTitle(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSharedPlaylist(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setSharedPlaylist(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setShowWorkAsDisplayName(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setShowWorkAsDisplayName(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setSubTitle(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setTitle(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setUrl(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setWorkArtist(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setWorkArtist(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setWorkName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setWorkName(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
