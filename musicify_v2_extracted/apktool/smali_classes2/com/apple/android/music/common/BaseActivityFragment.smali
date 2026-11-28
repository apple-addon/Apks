.class public abstract Lcom/apple/android/music/common/BaseActivityFragment;
.super Lcom/apple/android/music/common/fragment/a;
.source "MusicApp"

# interfaces
.implements LN8/q;
.implements Lh8/b;
.implements Lcom/apple/android/music/common/I0$b;
.implements Lcom/apple/android/music/common/P0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/BaseActivityFragment$a;,
        Lcom/apple/android/music/common/BaseActivityFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u000b\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010$\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\'\u0018\u0000 \u00f4\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002\u00f5\u0002B\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0004\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0008J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\u0019H\u0004\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H\u0014\u00a2\u0006\u0004\u0008!\u0010\u0008J#\u0010$\u001a\u00020\u00112\u0008\u0008\u0001\u0010\"\u001a\u00020\u000c2\u0008\u0010#\u001a\u0004\u0018\u00010\u0003H\u0004\u00a2\u0006\u0004\u0008$\u0010%J5\u0010)\u001a\u0004\u0018\u00018\u0000\"\n\u0008\u0000\u0010&*\u0004\u0018\u00010\u00032\u0008\u0008\u0001\u0010\"\u001a\u00020\u000c2\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00028\u00000\'H\u0004\u00a2\u0006\u0004\u0008)\u0010*J=\u0010)\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010&2\u0008\u0008\u0001\u0010\"\u001a\u00020\u000c2\u0010\u0010(\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\'2\u0008\u0010+\u001a\u0004\u0018\u00018\u0000H\u0004\u00a2\u0006\u0004\u0008)\u0010,J-\u00101\u001a\u0004\u0018\u00010\u00142\u0006\u0010.\u001a\u00020-2\u0008\u00100\u001a\u0004\u0018\u00010/2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017\u00a2\u0006\u0004\u00081\u00102J\u000f\u00103\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u00083\u0010\u0008J\u000f\u00104\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u00084\u0010\u0008J\u000f\u00105\u001a\u00020\u0011H\u0015\u00a2\u0006\u0004\u00085\u0010\u0008J\u000f\u00106\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u00086\u0010 J\u000f\u00107\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u00087\u0010\u0008J\u0017\u0010:\u001a\u00020\u00112\u0006\u00109\u001a\u000208H\u0014\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010<\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008<\u0010\u0008J\u0017\u0010?\u001a\u00020\u00112\u0006\u0010>\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008?\u0010@J\u0017\u0010C\u001a\u00020\u00112\u0006\u0010B\u001a\u00020AH\u0014\u00a2\u0006\u0004\u0008C\u0010DJ\u0017\u0010F\u001a\u00020\u00112\u0006\u0010B\u001a\u00020EH\u0014\u00a2\u0006\u0004\u0008F\u0010GJ\u0017\u0010I\u001a\u00020\u00112\u0006\u0010B\u001a\u00020HH\u0014\u00a2\u0006\u0004\u0008I\u0010JJ\u0017\u0010L\u001a\u00020\u00112\u0006\u0010>\u001a\u00020KH\u0014\u00a2\u0006\u0004\u0008L\u0010MJ\u0017\u0010O\u001a\u00020\u00112\u0006\u0010>\u001a\u00020NH\u0014\u00a2\u0006\u0004\u0008O\u0010PJ\u0017\u0010R\u001a\u00020\u00112\u0006\u0010>\u001a\u00020QH\u0014\u00a2\u0006\u0004\u0008R\u0010SJ\u0017\u0010U\u001a\u00020\u00112\u0006\u0010>\u001a\u00020TH\u0014\u00a2\u0006\u0004\u0008U\u0010VJ\u0017\u0010X\u001a\u00020\u00112\u0006\u0010>\u001a\u00020WH\u0014\u00a2\u0006\u0004\u0008X\u0010YJ\u000f\u0010Z\u001a\u00020\u0011H\u0014\u00a2\u0006\u0004\u0008Z\u0010\u0008J\u000f\u0010[\u001a\u00020\u0011H\u0014\u00a2\u0006\u0004\u0008[\u0010\u0008J\u000f\u0010\\\u001a\u00020\u0011H\u0014\u00a2\u0006\u0004\u0008\\\u0010\u0008J\u0017\u0010_\u001a\u00020\u00112\u0006\u0010^\u001a\u00020]H\u0014\u00a2\u0006\u0004\u0008_\u0010`J!\u0010b\u001a\u00020\u00112\u0008\u0008\u0001\u0010a\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\u0003H\u0014\u00a2\u0006\u0004\u0008b\u0010%J#\u0010c\u001a\u00020\u00112\u0008\u0008\u0001\u0010a\u001a\u00020\u000c2\u0008\u0010#\u001a\u0004\u0018\u00010\u0003H\u0014\u00a2\u0006\u0004\u0008c\u0010%J\u0017\u0010d\u001a\u00020\u00112\u0008\u0008\u0001\u0010a\u001a\u00020\u000c\u00a2\u0006\u0004\u0008d\u0010eJ#\u0010d\u001a\u00020\u00112\u0008\u0008\u0001\u0010a\u001a\u00020\u000c2\u0008\u0010#\u001a\u0004\u0018\u00010\u0003H\u0004\u00a2\u0006\u0004\u0008d\u0010%J\u0019\u0010f\u001a\u00020\u00112\u0008\u0008\u0001\u0010a\u001a\u00020\u000cH\u0004\u00a2\u0006\u0004\u0008f\u0010eJ#\u0010g\u001a\u00020\u00112\u0008\u0008\u0001\u0010a\u001a\u00020\u000c2\u0008\u0010#\u001a\u0004\u0018\u00010\u0003H\u0004\u00a2\u0006\u0004\u0008g\u0010%J\u000f\u0010h\u001a\u00020\u0019H\u0014\u00a2\u0006\u0004\u0008h\u0010 J\u0017\u0010k\u001a\u00020\u00112\u0006\u0010j\u001a\u00020iH\u0007\u00a2\u0006\u0004\u0008k\u0010lJ\u0015\u0010n\u001a\u00020\u00112\u0006\u0010m\u001a\u00020\u0019\u00a2\u0006\u0004\u0008n\u0010\u001cJ\u0017\u0010p\u001a\u00020\u00112\u0008\u0010m\u001a\u0004\u0018\u00010o\u00a2\u0006\u0004\u0008p\u0010qJ\u0011\u0010r\u001a\u0004\u0018\u00010iH\u0016\u00a2\u0006\u0004\u0008r\u0010sJ\u0017\u0010u\u001a\u00020\u00112\u0008\u0010t\u001a\u0004\u0018\u00010i\u00a2\u0006\u0004\u0008u\u0010lJ\r\u0010v\u001a\u00020\u0019\u00a2\u0006\u0004\u0008v\u0010 J\u000f\u0010x\u001a\u0004\u0018\u00010w\u00a2\u0006\u0004\u0008x\u0010yJ\u000f\u0010z\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008z\u0010\u0008J\u000f\u0010{\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008{\u0010\u0008J\u000f\u0010|\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008|\u0010\u0008J\u001a\u0010\u007f\u001a\u00020\u00112\u0008\u0010~\u001a\u0004\u0018\u00010}H\u0016\u00a2\u0006\u0005\u0008\u007f\u0010\u0080\u0001J\u001b\u0010\u0081\u0001\u001a\u00020\u00112\u0008\u0010t\u001a\u0004\u0018\u00010iH\u0016\u00a2\u0006\u0005\u0008\u0081\u0001\u0010lJ\u0013\u0010\u0082\u0001\u001a\u0004\u0018\u00010iH\u0016\u00a2\u0006\u0005\u0008\u0082\u0001\u0010sJ\u0013\u0010\u0083\u0001\u001a\u0004\u0018\u00010iH\u0016\u00a2\u0006\u0005\u0008\u0083\u0001\u0010sJ\u0013\u0010\u0084\u0001\u001a\u0004\u0018\u00010iH\u0016\u00a2\u0006\u0005\u0008\u0084\u0001\u0010sJ\u0013\u0010\u0085\u0001\u001a\u0004\u0018\u00010iH\u0016\u00a2\u0006\u0005\u0008\u0085\u0001\u0010sJ\u0013\u0010\u0086\u0001\u001a\u0004\u0018\u00010iH\u0016\u00a2\u0006\u0005\u0008\u0086\u0001\u0010sJ4\u0010\u0089\u0001\u001a$\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0087\u0001j\u0011\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0088\u0001H\u0016\u00a2\u0006\u0006\u0008\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008b\u0001\u001a\u0004\u0018\u00010iH\u0016\u00a2\u0006\u0005\u0008\u008b\u0001\u0010sJ\u0013\u0010\u008c\u0001\u001a\u0004\u0018\u00010iH\u0016\u00a2\u0006\u0005\u0008\u008c\u0001\u0010sJ\u0013\u0010\u008d\u0001\u001a\u0004\u0018\u00010iH\u0016\u00a2\u0006\u0005\u0008\u008d\u0001\u0010sJ\u0011\u0010\u008e\u0001\u001a\u00020\u0019H\u0016\u00a2\u0006\u0005\u0008\u008e\u0001\u0010 J\u001a\u0010\u0090\u0001\u001a\u00020\u00112\u0007\u0010\u008f\u0001\u001a\u00020\u0019H\u0016\u00a2\u0006\u0005\u0008\u0090\u0001\u0010\u001cJ\u0015\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001H\u0016\u00a2\u0006\u0006\u0008\u0092\u0001\u0010\u0093\u0001J\u0011\u0010\u0094\u0001\u001a\u00020\u0019H\u0016\u00a2\u0006\u0005\u0008\u0094\u0001\u0010 J\u0011\u0010\u0095\u0001\u001a\u00020\u0019H\u0016\u00a2\u0006\u0005\u0008\u0095\u0001\u0010 J\u0013\u0010\u0096\u0001\u001a\u0004\u0018\u00010iH\u0016\u00a2\u0006\u0005\u0008\u0096\u0001\u0010sJ\u001a\u0010\u0098\u0001\u001a\u00020\u00112\u0007\u0010\u0097\u0001\u001a\u00020\u0019H\u0016\u00a2\u0006\u0005\u0008\u0098\u0001\u0010\u001cJ\u001a\u0010\u009a\u0001\u001a\u00020\u00112\u0007\u0010\u0099\u0001\u001a\u00020\u0019H\u0016\u00a2\u0006\u0005\u0008\u009a\u0001\u0010\u001cJ2\u0010\u009a\u0001\u001a\u00020\u00112\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u00012\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u0099\u0001\u001a\u00020\u0019H\u0014\u00a2\u0006\u0006\u0008\u009a\u0001\u0010\u009e\u0001J%\u0010\u00a2\u0001\u001a\u00020\u00112\u0008\u0010\u00a0\u0001\u001a\u00030\u009f\u00012\u0007\u0010.\u001a\u00030\u00a1\u0001H\u0016\u00a2\u0006\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001J\u0011\u0010\u00a4\u0001\u001a\u00020\u000cH\u0014\u00a2\u0006\u0005\u0008\u00a4\u0001\u0010\u000eJ\u0011\u0010\u00a5\u0001\u001a\u00020\u0011H\u0004\u00a2\u0006\u0005\u0008\u00a5\u0001\u0010\u0008J\u001e\u0010\u00a8\u0001\u001a\u00020\u00112\n\u0010\u00a7\u0001\u001a\u0005\u0018\u00010\u00a6\u0001H\u0004\u00a2\u0006\u0006\u0008\u00a8\u0001\u0010\u00a9\u0001J\u0011\u0010\u00aa\u0001\u001a\u00020\u0011H\u0016\u00a2\u0006\u0005\u0008\u00aa\u0001\u0010\u0008J\u0011\u0010\u00ab\u0001\u001a\u00020\u0011H\u0016\u00a2\u0006\u0005\u0008\u00ab\u0001\u0010\u0008J\u001b\u0010\u00ad\u0001\u001a\u00020\u00112\u0007\u0010>\u001a\u00030\u00ac\u0001H\u0014\u00a2\u0006\u0006\u0008\u00ad\u0001\u0010\u00ae\u0001J\u001c\u0010\u00b1\u0001\u001a\u00020\u00112\u0008\u0010\u00b0\u0001\u001a\u00030\u00af\u0001H\u0014\u00a2\u0006\u0006\u0008\u00b1\u0001\u0010\u00b2\u0001J\u001d\u0010\u00b4\u0001\u001a\u00020\u00112\t\u0010B\u001a\u0005\u0018\u00010\u00b3\u0001H\u0014\u00a2\u0006\u0006\u0008\u00b4\u0001\u0010\u00b5\u0001J\u001b\u0010\u00b6\u0001\u001a\u00020\u00112\u0008\u0010j\u001a\u0004\u0018\u00010iH\u0007\u00a2\u0006\u0005\u0008\u00b6\u0001\u0010lJ\u0011\u0010\u00b7\u0001\u001a\u00020\u0011H\u0016\u00a2\u0006\u0005\u0008\u00b7\u0001\u0010\u0008J\u000f\u0010\u00b8\u0001\u001a\u00020\u0011\u00a2\u0006\u0005\u0008\u00b8\u0001\u0010\u0008J\u0015\u0010\u00ba\u0001\u001a\u0005\u0018\u00010\u00b9\u0001H\u0016\u00a2\u0006\u0006\u0008\u00ba\u0001\u0010\u00bb\u0001J\u0014\u0010\u00bc\u0001\u001a\u0004\u0018\u00010\u0005H\u0016\u00a2\u0006\u0006\u0008\u00bc\u0001\u0010\u00bd\u0001J&\u0010\u00c0\u0001\u001a\u00020\u00112\t\u0008\u0001\u0010\u00be\u0001\u001a\u00020\u000c2\u0007\u0010\u00bf\u0001\u001a\u00020]H\u0016\u00a2\u0006\u0006\u0008\u00c0\u0001\u0010\u00c1\u0001J\u001a\u0010\u00c4\u0001\u001a\n\u0012\u0005\u0012\u00030\u00c3\u00010\u00c2\u0001H\u0016\u00a2\u0006\u0006\u0008\u00c4\u0001\u0010\u00c5\u0001J\u001b\u0010\u00c6\u0001\u001a\u00020\u00112\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0006\u0008\u00c6\u0001\u0010\u00c7\u0001J\'\u0010\u00cb\u0001\u001a\u00020\u00112\u0007\u0010\u00c8\u0001\u001a\u00020\u000c2\n\u0010\u00ca\u0001\u001a\u0005\u0018\u00010\u00c9\u0001H\u0016\u00a2\u0006\u0006\u0008\u00cb\u0001\u0010\u00cc\u0001J\u0011\u0010\u00cd\u0001\u001a\u00020\u0019H\u0014\u00a2\u0006\u0005\u0008\u00cd\u0001\u0010 J\u001e\u0010\u00d0\u0001\u001a\u00020\u00112\n\u0010\u00cf\u0001\u001a\u0005\u0018\u00010\u00ce\u0001H\u0014\u00a2\u0006\u0006\u0008\u00d0\u0001\u0010\u00d1\u0001J\u0011\u0010\u00d2\u0001\u001a\u00020\u0011H\u0016\u00a2\u0006\u0005\u0008\u00d2\u0001\u0010\u0008J\u0011\u0010\u00d3\u0001\u001a\u00020\u0019H\u0016\u00a2\u0006\u0005\u0008\u00d3\u0001\u0010 J&\u0010\u00d6\u0001\u001a\u00020\u00112\t\u0010\u00d4\u0001\u001a\u0004\u0018\u00010}2\u0007\u0010\u00d5\u0001\u001a\u00020\u000cH\u0004\u00a2\u0006\u0006\u0008\u00d6\u0001\u0010\u00d7\u0001J\u0011\u0010\u00d8\u0001\u001a\u00020\u0019H\u0014\u00a2\u0006\u0005\u0008\u00d8\u0001\u0010 J\u0018\u0010\u00da\u0001\u001a\u00020\u00112\u0007\u0010\u00d9\u0001\u001a\u00020\u0019\u00a2\u0006\u0005\u0008\u00da\u0001\u0010\u001cJ\u0011\u0010\u00db\u0001\u001a\u00020\u0019H\u0014\u00a2\u0006\u0005\u0008\u00db\u0001\u0010 J\u001a\u0010\u00dd\u0001\u001a\u00020\u00112\u0007\u0010\u00dc\u0001\u001a\u00020\u0019H\u0014\u00a2\u0006\u0005\u0008\u00dd\u0001\u0010\u001cJ\u0015\u0010\u00df\u0001\u001a\u0005\u0018\u00010\u00de\u0001H\u0016\u00a2\u0006\u0006\u0008\u00df\u0001\u0010\u00e0\u0001J\u0011\u0010\u00e1\u0001\u001a\u00020\u0019H\u0016\u00a2\u0006\u0005\u0008\u00e1\u0001\u0010 J\u001a\u0010\u00e3\u0001\u001a\u00020\u00112\u0007\u0010\u00e2\u0001\u001a\u00020\u0019H\u0004\u00a2\u0006\u0005\u0008\u00e3\u0001\u0010\u001cJ\u0013\u0010\u00e5\u0001\u001a\u00030\u00e4\u0001H\u0014\u00a2\u0006\u0006\u0008\u00e5\u0001\u0010\u00e6\u0001J\u000f\u0010\u00e7\u0001\u001a\u00020\u0011\u00a2\u0006\u0005\u0008\u00e7\u0001\u0010\u0008J\u0018\u0010\u00e9\u0001\u001a\u00020\u00112\u0007\u0010\u00e8\u0001\u001a\u00020\u0019\u00a2\u0006\u0005\u0008\u00e9\u0001\u0010\u001cJ\u0011\u0010\u00ea\u0001\u001a\u00020\u0019H\u0016\u00a2\u0006\u0005\u0008\u00ea\u0001\u0010 J\u001c\u0010\u00eb\u0001\u001a\u00020\u00192\u0008\u0010t\u001a\u0004\u0018\u00010iH\u0016\u00a2\u0006\u0006\u0008\u00eb\u0001\u0010\u00ec\u0001J\u001a\u0010\u00ee\u0001\u001a\u00020\u00112\u0007\u0010\u00ed\u0001\u001a\u00020\u000cH\u0014\u00a2\u0006\u0005\u0008\u00ee\u0001\u0010eJ&\u0010\u00f1\u0001\u001a\u00020\u00112\t\u0010\u00ef\u0001\u001a\u0004\u0018\u00010i2\u0007\u0010\u00f0\u0001\u001a\u00020wH\u0014\u00a2\u0006\u0006\u0008\u00f1\u0001\u0010\u00f2\u0001J\u001d\u0010\u00f4\u0001\u001a\u00020\u00112\t\u0010>\u001a\u0005\u0018\u00010\u00f3\u0001H\u0016\u00a2\u0006\u0006\u0008\u00f4\u0001\u0010\u00f5\u0001J\u001b\u0010\u00f7\u0001\u001a\u00020\u00112\u0007\u0010B\u001a\u00030\u00f6\u0001H\u0014\u00a2\u0006\u0006\u0008\u00f7\u0001\u0010\u00f8\u0001J\u0011\u0010\u00f9\u0001\u001a\u00020\u0011H\u0016\u00a2\u0006\u0005\u0008\u00f9\u0001\u0010\u0008J\u001c\u0010\u00fc\u0001\u001a\u00020\u00112\u0008\u0010\u00fb\u0001\u001a\u00030\u00fa\u0001H\u0016\u00a2\u0006\u0006\u0008\u00fc\u0001\u0010\u00fd\u0001J\'\u0010\u0081\u0002\u001a\u00020\u00112\n\u0010\u00ff\u0001\u001a\u0005\u0018\u00010\u00fe\u00012\u0007\u0010\u0080\u0002\u001a\u00020\u000cH\u0004\u00a2\u0006\u0006\u0008\u0081\u0002\u0010\u0082\u0002J\u0011\u0010\u0083\u0002\u001a\u00020\u0011H\u0004\u00a2\u0006\u0005\u0008\u0083\u0002\u0010\u0008JD\u0010\u008a\u0002\u001a\u00020\u00112\n\u0010\u0085\u0002\u001a\u0005\u0018\u00010\u0084\u00022\t\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u00142\u000b\u0008\u0002\u0010\u0087\u0002\u001a\u0004\u0018\u00010\u00142\u000c\u0008\u0002\u0010\u0089\u0002\u001a\u0005\u0018\u00010\u0088\u0002H\u0005\u00a2\u0006\u0006\u0008\u008a\u0002\u0010\u008b\u0002J\u001e\u0010\u008c\u0002\u001a\u00020\u00192\n\u0010\u00ca\u0001\u001a\u0005\u0018\u00010\u00a6\u0001H\u0004\u00a2\u0006\u0006\u0008\u008c\u0002\u0010\u008d\u0002J\u0011\u0010\u008e\u0002\u001a\u00020\u0011H\u0002\u00a2\u0006\u0005\u0008\u008e\u0002\u0010\u0008J\u0011\u0010\u008f\u0002\u001a\u00020\u0011H\u0002\u00a2\u0006\u0005\u0008\u008f\u0002\u0010\u0008J\u0011\u0010\u0090\u0002\u001a\u00020\u0011H\u0002\u00a2\u0006\u0005\u0008\u0090\u0002\u0010\u0008J\u0011\u0010\u0091\u0002\u001a\u00020\u0011H\u0002\u00a2\u0006\u0005\u0008\u0091\u0002\u0010\u0008J\u001b\u0010\u0092\u0002\u001a\u00020\u00112\u0008\u0010#\u001a\u0004\u0018\u000108H\u0002\u00a2\u0006\u0005\u0008\u0092\u0002\u0010;J\u0015\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u0093\u0002H\u0002\u00a2\u0006\u0006\u0008\u0094\u0002\u0010\u0095\u0002R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\n\u0010\u0096\u0002R\u001c\u0010\u0098\u0002\u001a\u0005\u0018\u00010\u0097\u00028\u0004@\u0004X\u0085\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0098\u0002\u0010\u0099\u0002R,\u0010\u009a\u0002\u001a\u0005\u0018\u00010\u0097\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0018\n\u0006\u0008\u009a\u0002\u0010\u0099\u0002\u001a\u0006\u0008\u009b\u0002\u0010\u009c\u0002\"\u0006\u0008\u009d\u0002\u0010\u009e\u0002R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009f\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009c\u0001\u0010\u00a0\u0002R\u001c\u0010\u00a1\u0002\u001a\u0005\u0018\u00010\u009f\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a1\u0002\u0010\u00a0\u0002R,\u0010\u00a2\u0002\u001a\u0005\u0018\u00010\u009b\u00018\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00a2\u0002\u0010\u00a3\u0002\u001a\u0006\u0008\u00a4\u0002\u0010\u00a5\u0002\"\u0006\u0008\u00a6\u0002\u0010\u00a7\u0002R,\u0010\u00a8\u0002\u001a\u0005\u0018\u00010\u009b\u00018\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00a8\u0002\u0010\u00a3\u0002\u001a\u0006\u0008\u00a9\u0002\u0010\u00a5\u0002\"\u0006\u0008\u00aa\u0002\u0010\u00a7\u0002R\u0019\u0010\u00ab\u0002\u001a\u00020\u00198\u0004@\u0004X\u0085\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ab\u0002\u0010\u00ac\u0002R!\u0010\u00b2\u0002\u001a\u00030\u00ad\u00028FX\u0086\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00ae\u0002\u0010\u00af\u0002\u001a\u0006\u0008\u00b0\u0002\u0010\u00b1\u0002R!\u0010\u00b7\u0002\u001a\u00030\u00b3\u00028DX\u0084\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00b4\u0002\u0010\u00af\u0002\u001a\u0006\u0008\u00b5\u0002\u0010\u00b6\u0002R!\u0010\u00bc\u0002\u001a\u00030\u00b8\u00028DX\u0084\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00b9\u0002\u0010\u00af\u0002\u001a\u0006\u0008\u00ba\u0002\u0010\u00bb\u0002R\u0019\u0010t\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0007\n\u0005\u0008t\u0010\u00bd\u0002R\u0018\u0010\u00be\u0002\u001a\u00030\u0091\u00018\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00be\u0002\u0010\u00bf\u0002R\u001b\u0010\u00c0\u0002\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00c0\u0002\u0010\u00bd\u0002R\u0019\u0010\u008e\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008e\u0001\u0010\u00ac\u0002R\'\u0010\u00c1\u0002\u001a\u00020\u00198\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00c1\u0002\u0010\u00ac\u0002\u001a\u0005\u0008\u00c2\u0002\u0010 \"\u0005\u0008\u00c3\u0002\u0010\u001cR\u001b\u0010\u00c4\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00c4\u0002\u0010\u00c5\u0002R\u001b\u0010\u00c6\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00c6\u0002\u0010\u00c5\u0002R\u001b\u0010\u00c7\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00c7\u0002\u0010\u00c5\u0002R%\u0010\u00ca\u0002\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010\u00c9\u0002\u0018\u00010\u00c8\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ca\u0002\u0010\u00cb\u0002R\u001c\u0010\u00cd\u0002\u001a\u0005\u0018\u00010\u00cc\u00028\u0004@\u0004X\u0085\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00cd\u0002\u0010\u00ce\u0002R\u001c\u0010\u00d0\u0002\u001a\u0005\u0018\u00010\u00cf\u00028\u0004@\u0004X\u0085\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d0\u0002\u0010\u00d1\u0002R\u0019\u0010\u00d2\u0002\u001a\u00020\u000c8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d2\u0002\u0010\u00d3\u0002R\u0019\u0010\u00d4\u0002\u001a\u00020\u000c8\u0004@\u0004X\u0085\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d4\u0002\u0010\u00d3\u0002R0\u0010\u00d7\u0002\u001a\u0005\u0018\u00010\u00d5\u00022\n\u0010\u00d6\u0002\u001a\u0005\u0018\u00010\u00d5\u00028\u0004@BX\u0084\u000e\u00a2\u0006\u0010\n\u0006\u0008\u00d7\u0002\u0010\u00d8\u0002\u001a\u0006\u0008\u00d9\u0002\u0010\u00da\u0002R\u001b\u0010\u00db\u0002\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0085\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00db\u0002\u0010\u00dc\u0002R8\u0010\u00de\u0002\u001a\u0011\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00dd\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00de\u0002\u0010\u00df\u0002\u001a\u0006\u0008\u00e0\u0002\u0010\u00e1\u0002\"\u0006\u0008\u00e2\u0002\u0010\u00e3\u0002R\u001c\u0010\u00e5\u0002\u001a\u0005\u0018\u00010\u00e4\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00e5\u0002\u0010\u00e6\u0002R\u0015\u0010\u00e8\u0002\u001a\u0004\u0018\u00010i8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00e7\u0002\u0010sR\u0013\u0010\u00ea\u0002\u001a\u00020\u000c8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00e9\u0002\u0010\u000eR\u0016\u0010\u00ec\u0002\u001a\u00020\u00198DX\u0084\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00eb\u0002\u0010 R\u001e\u0010\u00f0\u0002\u001a\t\u0012\u0002\u0008\u0003\u0018\u00010\u00ed\u00028DX\u0084\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ee\u0002\u0010\u00ef\u0002R\u0017\u0010\u00f3\u0002\u001a\u00020o8BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00f1\u0002\u0010\u00f2\u0002\u00a8\u0006\u00fb\u0002\u00b2\u0006\u000e\u0010\u00f7\u0002\u001a\u00030\u00f6\u00028\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u00f9\u0002\u001a\u00030\u00f8\u00028\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u00f7\u0002\u001a\u00030\u00f6\u00028\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u00f7\u0002\u001a\u00030\u00f6\u00028\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u00b2\u0002\u001a\u00030\u00fa\u00028\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u00b2\u0002\u001a\u00030\u00ad\u00028\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u00f9\u0002\u001a\u00030\u00f8\u00028\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/common/BaseActivityFragment;",
        "Lcom/apple/android/music/common/fragment/a;",
        "LN8/q;",
        "",
        "Lh8/b;",
        "Lcom/apple/android/music/common/I0$b;",
        "Lcom/apple/android/music/common/P0;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "()Lcom/apple/android/music/viewmodel/c;",
        "",
        "getEditPlaylistSessionTrackCount",
        "()I",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "",
        "onCreate",
        "(Landroid/os/Bundle;)V",
        "Landroid/view/View;",
        "view",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "onResume",
        "",
        "hidden",
        "onHiddenChanged",
        "(Z)V",
        "outState",
        "onSaveInstanceState",
        "isCurrentNavigationDestination",
        "()Z",
        "initViewModels",
        "attributeCode",
        "payload",
        "writeAttribute",
        "(ILjava/lang/Object;)V",
        "T",
        "Ljava/lang/Class;",
        "expectedValue",
        "getAttribute",
        "(ILjava/lang/Class;)Ljava/lang/Object;",
        "defaultValue",
        "(ILjava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "onDestroyView",
        "onDestroy",
        "observeChangesForNavigationFragment",
        "isProcessEditPlEvents",
        "onNetworkConnectionStateChangeEvent",
        "Lcom/apple/android/medialibrary/playlist/events/f;",
        "svPlaylistSessionEvent",
        "onSVPlaylistSessionEvent",
        "(Lcom/apple/android/medialibrary/playlist/events/f;)V",
        "onStop",
        "Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;",
        "e",
        "onRemoveOfflineAvailableFailedMLEvent",
        "(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;)V",
        "Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;",
        "event",
        "onUndoRemoveFromLibraryEvent",
        "(Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;)V",
        "Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;",
        "onRemoveItemFromPlaylistSuccessMLEvent",
        "(Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;)V",
        "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;",
        "onAddToLibrarySuccessMLEvent",
        "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V",
        "Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;",
        "onAddToLibraryFailedMLEvent",
        "(Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;)V",
        "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;",
        "onRemoveFromLibrarySuccessMLEvent",
        "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V",
        "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;",
        "onRemoveFromLibraryFailedMLEvent",
        "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V",
        "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;",
        "onRemoveOfflineAvailableSuccessMLEvent",
        "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V",
        "Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;",
        "onSetOfflineAvailableSuccessMLEvent",
        "(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V",
        "autoPlayContent",
        "onBottomSheetExpanded",
        "onBottomSheetCollapsed",
        "",
        "slideOffset",
        "onBottomSheetSlide",
        "(F)V",
        "code",
        "postAndNotifyActivityAttributeChange",
        "setAndNotifyActivityAttributeChange",
        "notifyActivityOfEvent",
        "(I)V",
        "notifyStickyEvent",
        "notifyActivityStickyEvent",
        "shouldNotify",
        "",
        "featureName",
        "setPlayActivityFeatureName",
        "(Ljava/lang/String;)V",
        "isToolbarCollapseViewVisible",
        "setToolbarCollapseViewVisible",
        "Lkc/a;",
        "initializeToolbarCollapseViewVisible",
        "(Lkc/a;)V",
        "getPageUrl",
        "()Ljava/lang/String;",
        "pageUrl",
        "setPageUrl",
        "isAutoPlay",
        "",
        "getCurrentPlaybackPersistentId",
        "()Ljava/lang/Long;",
        "scrollToTop",
        "onSignInSuccessful",
        "onSignInCancelled",
        "Landroid/content/Intent;",
        "newIntent",
        "onNewIntent",
        "(Landroid/content/Intent;)V",
        "onPageContentReady",
        "getMetricPageId",
        "getMetricPage",
        "getMetricPageUrl",
        "getMetricPageContext",
        "getMetricPageType",
        "Ljava/util/HashMap;",
        "Lkotlin/collections/HashMap;",
        "getMetricPageDetails",
        "()Ljava/util/HashMap;",
        "getOpenUrl",
        "getRefApp",
        "getRefUrl",
        "isPageReadyForMetric",
        "isReady",
        "setPageReadyForMetric",
        "LN8/d;",
        "getMetricImpressionLogger",
        "()LN8/d;",
        "isMetricEnabled",
        "isMetricImpressionEnabled",
        "getMetricPageSearchTerm",
        "isHidden",
        "onFragmentHidden",
        "isHiddenStateChange",
        "onFragmentChange",
        "Lcom/apple/android/music/viewmodel/a;",
        "fragmentAttributesReaderWriterInterface",
        "callback",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/common/I0$b;Z)V",
        "Landroid/view/Menu;",
        "menu",
        "Landroid/view/MenuInflater;",
        "onCreateOptionsMenu",
        "(Landroid/view/Menu;Landroid/view/MenuInflater;)V",
        "getOptionsMenuLayout",
        "showUpsell",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entity",
        "showContextualUpsell",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "refreshViews",
        "reloadViews",
        "LI7/b;",
        "onSubscriptionStatusUpdateEvent",
        "(LI7/b;)V",
        "LJ4/x;",
        "mediaBrowser",
        "onBrowserConnected",
        "(LJ4/x;)V",
        "Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;",
        "onStoreFrontUpdateEvent",
        "(Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;)V",
        "pushPlayActivityFeatureName",
        "invalidateOptionsMenu",
        "invalidateSocialProfile",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "getRecyclerView",
        "()Landroidx/recyclerview/widget/RecyclerView;",
        "getCallback",
        "()Lcom/apple/android/music/common/I0$b;",
        "targetViewId",
        "percentage",
        "onTitleViewScrolled",
        "(IF)V",
        "",
        "Lh8/a;",
        "getTitleScrollListenerViewBundles",
        "()Ljava/util/List;",
        "setTitleScrollCallback",
        "(Lcom/apple/android/music/common/I0$b;)V",
        "position",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "item",
        "updateItemAt",
        "(ILcom/apple/android/music/model/CollectionItemView;)V",
        "adapterAllowsExternalRefresh",
        "Lcom/apple/android/music/commerce/fragments/b$c;",
        "builder",
        "showCommonDialog",
        "(Lcom/apple/android/music/commerce/fragments/b$c;)V",
        "onSupportNavigateUp",
        "onBackPressed",
        "intent",
        "resultCode",
        "startActivityOrFragment",
        "(Landroid/content/Intent;I)V",
        "isAddMusicMode",
        "isPlaylistAddToMusicMode",
        "setAddMusicMode",
        "isAddMusicToPlaylistMode",
        "editMode",
        "setIsShowLibrarySectionEditMode",
        "LJ9/a;",
        "getPlaylistSession",
        "()LJ9/a;",
        "isDownloadedMusicMode",
        "downloadedMusicMode",
        "setDownloadedMusicMode",
        "Lcom/apple/android/music/library/model/LibraryState;",
        "getCurrentLibraryState",
        "()Lcom/apple/android/music/library/model/LibraryState;",
        "setEditSessionBannerText",
        "offlineBannerDisplay",
        "setDisplayOfflineBanner",
        "useWidescreenLayout",
        "logPageEvent",
        "(Ljava/lang/String;)Z",
        "newPlaybackState",
        "updatePlaybackState",
        "storeId",
        "persistentId",
        "updatePlaybackTrack",
        "(Ljava/lang/String;J)V",
        "Lcom/apple/android/music/player/bookkeeper/BookKeeperUpdateEvent;",
        "onBookKeeperUpdateEvent",
        "(Lcom/apple/android/music/player/bookkeeper/BookKeeperUpdateEvent;)V",
        "Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;",
        "updateLikedState",
        "(Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;)V",
        "dismissKeyboard",
        "Lcom/apple/android/music/common/v0;",
        "newFavoriteStateItem",
        "reloadFromFavoriteUpdateEvent",
        "(Lcom/apple/android/music/common/v0;)V",
        "Landroid/content/Context;",
        "context",
        "count",
        "popFragmentsInAddToPlaylist",
        "(Landroid/content/Context;I)V",
        "popUntilAddMusicFragment",
        "LBf/n;",
        "tooltipShape",
        "tooltipRootView",
        "anchorView",
        "Lm1/A;",
        "anchorCoordinates",
        "configureTooltipPointer",
        "(LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;)V",
        "shouldAllowPreviewPlayForItem",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z",
        "parseInitialBundleArguments",
        "refreshFloatingElementsState",
        "registerFavoriteUpdateListener",
        "startListeningAppEvents",
        "handleEditSessionEvent",
        "Lcom/apple/android/music/common/z;",
        "findContainingBottomTab",
        "()Lcom/apple/android/music/common/z;",
        "Lcom/apple/android/music/viewmodel/c;",
        "Lcom/apple/android/music/viewmodel/d;",
        "observeChangesFromActivity",
        "Lcom/apple/android/music/viewmodel/d;",
        "observeChangesFromPlayer",
        "getObserveChangesFromPlayer",
        "()Lcom/apple/android/music/viewmodel/d;",
        "setObserveChangesFromPlayer",
        "(Lcom/apple/android/music/viewmodel/d;)V",
        "Lcom/apple/android/music/viewmodel/b;",
        "Lcom/apple/android/music/viewmodel/b;",
        "parentFragmentAttributesReaderWriterInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/viewmodel/a;",
        "getPlayerLevelAttributesReaderInterface",
        "()Lcom/apple/android/music/viewmodel/a;",
        "setPlayerLevelAttributesReaderInterface",
        "(Lcom/apple/android/music/viewmodel/a;)V",
        "activityLevelAttributesReaderInterface",
        "getActivityLevelAttributesReaderInterface",
        "setActivityLevelAttributesReaderInterface",
        "areMusicVideosAllowed",
        "Z",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel$delegate",
        "Lai/k;",
        "getLibraryViewModel",
        "()Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/common/MainActivityViewModel;",
        "mainViewModel$delegate",
        "getMainViewModel",
        "()Lcom/apple/android/music/common/MainActivityViewModel;",
        "mainViewModel",
        "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;",
        "floatingElementsViewModel$delegate",
        "getFloatingElementsViewModel",
        "()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;",
        "floatingElementsViewModel",
        "Ljava/lang/String;",
        "impressionLogger",
        "LN8/d;",
        "openUrl",
        "showOfflineBanner",
        "getShowOfflineBanner",
        "setShowOfflineBanner",
        "mPlayerExpandedSubscriber",
        "Ljava/lang/Object;",
        "mPlayerCollapsedSubscriber",
        "mPlayerSlideSubscriber",
        "Landroidx/lifecycle/K;",
        "Ljava/lang/Runnable;",
        "playOnLaunchObserver",
        "Landroidx/lifecycle/K;",
        "Lcom/apple/android/music/utils/J0;",
        "storeHelper",
        "Lcom/apple/android/music/utils/J0;",
        "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;",
        "metricsPageRenderEvent",
        "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;",
        "editPlaylistSessionTrackCount",
        "I",
        "numOfFragmentsToPop",
        "Lcom/apple/android/music/common/views/l0;",
        "value",
        "scrollStateHolder",
        "Lcom/apple/android/music/common/views/l0;",
        "getScrollStateHolder",
        "()Lcom/apple/android/music/common/views/l0;",
        "titleScrollCallback",
        "Lcom/apple/android/music/common/I0$b;",
        "",
        "pageEventExtraFields",
        "Ljava/util/Map;",
        "getPageEventExtraFields",
        "()Ljava/util/Map;",
        "setPageEventExtraFields",
        "(Ljava/util/Map;)V",
        "LNj/r0;",
        "notificationCenterJob",
        "LNj/r0;",
        "getCurrentPlaybackId",
        "currentPlaybackId",
        "getCurrentPlaybackState",
        "currentPlaybackState",
        "getOfflineBannerVisible",
        "offlineBannerVisible",
        "Landroidx/recyclerview/widget/RecyclerView$f;",
        "getAdapter",
        "()Landroidx/recyclerview/widget/RecyclerView$f;",
        "adapter",
        "getDefaultConfigCollapsingToolbarPayload",
        "()Lkc/a;",
        "defaultConfigCollapsingToolbarPayload",
        "Companion",
        "a",
        "Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;",
        "playerViewModel",
        "Lcom/apple/android/music/common/ActivityViewModel;",
        "activityViewModel",
        "Lcom/apple/android/music/library/model/LibraryViewModel;",
        "app_fuseRelease"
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
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/common/BaseActivityFragment$a;

.field private static DEFAULT_TITLE_SCROLL_LIST:Ljava/util/List; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lh8/a;",
            ">;"
        }
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String; = "BaseActivityFragment"


# instance fields
.field private activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

.field protected areMusicVideosAllowed:Z

.field public editPlaylistSessionTrackCount:I

.field private final floatingElementsViewModel$delegate:Lai/k;

.field private fragmentAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

.field public final impressionLogger:LN8/d;

.field private isPageReadyForMetric:Z

.field private final libraryViewModel$delegate:Lai/k;

.field private mPlayerCollapsedSubscriber:Ljava/lang/Object;

.field private mPlayerExpandedSubscriber:Ljava/lang/Object;

.field private mPlayerSlideSubscriber:Ljava/lang/Object;

.field private final mainViewModel$delegate:Lai/k;

.field protected metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

.field private notificationCenterJob:LNj/r0;

.field private notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

.field protected numOfFragmentsToPop:I

.field protected observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

.field private observeChangesFromPlayer:Lcom/apple/android/music/viewmodel/d;

.field private openUrl:Ljava/lang/String;

.field private pageEventExtraFields:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public pageUrl:Ljava/lang/String;

.field private parentFragmentAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

.field private playOnLaunchObserver:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field private playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

.field private scrollStateHolder:Lcom/apple/android/music/common/views/l0;

.field private showOfflineBanner:Z

.field protected storeHelper:Lcom/apple/android/music/utils/J0;

.field protected titleScrollCallback:Lcom/apple/android/music/common/I0$b;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/common/BaseActivityFragment$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/BaseActivityFragment;->Companion:Lcom/apple/android/music/common/BaseActivityFragment$a;

    .line 7
    .line 8
    new-instance v0, Lh8/a;

    .line 9
    .line 10
    const v1, 0x7f0a00d2

    .line 11
    .line 12
    .line 13
    const v2, 0x7f0a063b

    .line 14
    .line 15
    .line 16
    const v3, 0x7f0a063c

    .line 17
    .line 18
    .line 19
    invoke-direct {v0, v2, v3, v1}, Lh8/a;-><init>(III)V

    .line 20
    .line 21
    .line 22
    filled-new-array {v0}, [Lh8/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lcom/apple/android/music/common/BaseActivityFragment;->DEFAULT_TITLE_SCROLL_LIST:Ljava/util/List;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/fragment/a;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$B;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment$B;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/common/BaseActivityFragment$C;

    .line 18
    .line 19
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/BaseActivityFragment$C;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 20
    .line 21
    .line 22
    new-instance v4, Lcom/apple/android/music/common/BaseActivityFragment$D;

    .line 23
    .line 24
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/BaseActivityFragment$D;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->libraryViewModel$delegate:Lai/k;

    .line 32
    .line 33
    const-class v1, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$E;

    .line 40
    .line 41
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment$E;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Lcom/apple/android/music/common/BaseActivityFragment$F;

    .line 45
    .line 46
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/BaseActivityFragment$F;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 47
    .line 48
    .line 49
    new-instance v4, Lcom/apple/android/music/common/BaseActivityFragment$G;

    .line 50
    .line 51
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/BaseActivityFragment$G;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 52
    .line 53
    .line 54
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iput-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mainViewModel$delegate:Lai/k;

    .line 59
    .line 60
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$H;

    .line 61
    .line 62
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/BaseActivityFragment$H;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 63
    .line 64
    .line 65
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 66
    .line 67
    new-instance v3, Lcom/apple/android/music/common/BaseActivityFragment$I;

    .line 68
    .line 69
    invoke-direct {v3, v1}, Lcom/apple/android/music/common/BaseActivityFragment$I;-><init>(Lcom/apple/android/music/common/BaseActivityFragment$H;)V

    .line 70
    .line 71
    .line 72
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    const-class v2, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 77
    .line 78
    invoke-virtual {v0, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$J;

    .line 83
    .line 84
    invoke-direct {v2, v1}, Lcom/apple/android/music/common/BaseActivityFragment$J;-><init>(Lai/k;)V

    .line 85
    .line 86
    .line 87
    new-instance v3, Lcom/apple/android/music/common/BaseActivityFragment$K;

    .line 88
    .line 89
    invoke-direct {v3, v1}, Lcom/apple/android/music/common/BaseActivityFragment$K;-><init>(Lai/k;)V

    .line 90
    .line 91
    .line 92
    new-instance v4, Lcom/apple/android/music/common/BaseActivityFragment$L;

    .line 93
    .line 94
    invoke-direct {v4, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$L;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Lai/k;)V

    .line 95
    .line 96
    .line 97
    invoke-static {p0, v0, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->floatingElementsViewModel$delegate:Lai/k;

    .line 102
    .line 103
    new-instance v0, LN8/d;

    .line 104
    .line 105
    invoke-direct {v0}, LN8/d;-><init>()V

    .line 106
    .line 107
    .line 108
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 109
    .line 110
    const/4 v0, 0x1

    .line 111
    iput-boolean v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->isPageReadyForMetric:Z

    .line 112
    .line 113
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/BaseActivityFragment;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$handleEditSessionEvent(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->handleEditSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$isFragmentFinishing(Lcom/apple/android/music/common/BaseActivityFragment;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$parseInitialBundleArguments$lambda$0(Lai/k;)Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->parseInitialBundleArguments$lambda$0(Lai/k;)Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic configureTooltipPointer$default(Lcom/apple/android/music/common/BaseActivityFragment;LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;ILjava/lang/Object;)V
    .locals 1

    .line 1
    if-nez p6, :cond_2

    .line 2
    .line 3
    and-int/lit8 p6, p5, 0x4

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p6, :cond_0

    .line 7
    .line 8
    move-object p3, v0

    .line 9
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 10
    .line 11
    if-eqz p5, :cond_1

    .line 12
    .line 13
    move-object p4, v0

    .line 14
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer(LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 19
    .line 20
    const-string p1, "Super calls with default arguments not supported in this target, function: configureTooltipPointer"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
.end method

.method public static synthetic f1(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/music/common/v0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->registerFavoriteUpdateListener$lambda$11(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/music/common/v0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final findContainingBottomTab()Lcom/apple/android/music/common/z;
    .locals 1

    .line 1
    :goto_0
    if-eqz p0, :cond_1

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->b:Lcom/apple/android/music/common/z;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public static synthetic g1(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Integer;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated$lambda$5(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Integer;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getCurrentLibraryState$lambda$16(Lai/k;)Lcom/apple/android/music/library2/LibraryViewModel;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/k<",
            "Lcom/apple/android/music/library2/LibraryViewModel;",
            ">;)",
            "Lcom/apple/android/music/library2/LibraryViewModel;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 6
    .line 7
    return-object p0
.end method

.method private final getDefaultConfigCollapsingToolbarPayload()Lkc/a;
    .locals 1

    .line 1
    new-instance p0, Lkc/a;

    .line 2
    .line 3
    invoke-direct {p0}, Lkc/a;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lkc/a;->f:Z

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic h1(Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;Lcom/apple/android/music/common/BaseActivityFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onSVPlaylistSessionEvent$lambda$15(Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;Lcom/apple/android/music/common/BaseActivityFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final handleEditSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isProcessEditPlEvents()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    iget-object v1, p1, Lcom/apple/android/medialibrary/playlist/events/f;->a:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move-object v1, v0

    .line 15
    :goto_0
    const/4 v2, -0x1

    .line 16
    if-nez v1, :cond_2

    .line 17
    .line 18
    move v1, v2

    .line 19
    goto :goto_1

    .line 20
    :cond_2
    sget-object v3, Lcom/apple/android/music/common/BaseActivityFragment$b;->a:[I

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    aget v1, v3, v1

    .line 27
    .line 28
    :goto_1
    const/4 v3, 0x1

    .line 29
    if-eq v1, v3, :cond_9

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    if-eq v1, v3, :cond_6

    .line 33
    .line 34
    const/4 v2, 0x3

    .line 35
    if-eq v1, v2, :cond_5

    .line 36
    .line 37
    const/4 v2, 0x4

    .line 38
    if-eq v1, v2, :cond_4

    .line 39
    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    iget-object v0, p1, Lcom/apple/android/medialibrary/playlist/events/f;->a:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 43
    .line 44
    :cond_3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_4
    const-string v0, "null cannot be cast to non-null type com.apple.android.medialibrary.playlist.events.ItemUndoSelectProcessedEvent"

    .line 49
    .line 50
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    check-cast p1, Lcom/apple/android/medialibrary/playlist/events/a;

    .line 54
    .line 55
    iget-object v0, p1, Lcom/apple/android/medialibrary/playlist/events/a;->b:Ljava/lang/String;

    .line 56
    .line 57
    iget p1, p1, Lcom/apple/android/medialibrary/playlist/events/a;->c:I

    .line 58
    .line 59
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/fragment/a;->uncheckCheckboxItemAtPosition(Ljava/lang/String;I)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSVPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_6
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    const-string v4, "store"

    .line 80
    .line 81
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const-string v4, "factory"

    .line 85
    .line 86
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string v4, "defaultCreationExtras"

    .line 90
    .line 91
    invoke-static {v3, v4, v0, v1, v3}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const-class v1, Lcom/apple/android/music/common/PLSkipViewModel;

    .line 96
    .line 97
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    if-eqz v3, :cond_8

    .line 106
    .line 107
    const-string v4, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 108
    .line 109
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    invoke-virtual {v0, v3, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Lcom/apple/android/music/common/PLSkipViewModel;

    .line 118
    .line 119
    invoke-virtual {v0}, Lcom/apple/android/music/common/PLSkipViewModel;->isSkipEvent()Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    if-eqz v1, :cond_7

    .line 124
    .line 125
    const/4 v1, 0x0

    .line 126
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/PLSkipViewModel;->setSkipEvent(Z)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/fragment/a;->refreshAdapter(I)V

    .line 130
    .line 131
    .line 132
    :cond_7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSVPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 137
    .line 138
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 139
    .line 140
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p0

    .line 144
    :cond_9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSVPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 145
    .line 146
    .line 147
    return-void
.end method

.method public static synthetic i1(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesForNavigationFragment$lambda$13(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final initViewModels$lambda$8(Lai/k;)Lcom/apple/android/music/common/ActivityViewModel;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/k<",
            "+",
            "Lcom/apple/android/music/common/ActivityViewModel;",
            ">;)",
            "Lcom/apple/android/music/common/ActivityViewModel;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final initViewModels$lambda$9(Lai/k;)Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/k<",
            "+",
            "Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;",
            ">;)",
            "Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 6
    .line 7
    return-object p0
.end method

.method public static synthetic j1(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Integer;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated$lambda$4(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Integer;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k1(Lcom/apple/android/music/common/BaseActivityFragment;LBa/l0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated$lambda$6(Lcom/apple/android/music/common/BaseActivityFragment;LBa/l0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l1(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Integer;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated$lambda$3(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Integer;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m1(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated$lambda$1(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n1(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated$lambda$2(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o1(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/music/viewmodel/h;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated$lambda$7(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/music/viewmodel/h;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final observeChangesForNavigationFragment$lambda$12(Lai/k;)Lcom/apple/android/music/library/model/LibraryViewModel;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/k<",
            "+",
            "Lcom/apple/android/music/library/model/LibraryViewModel;",
            ">;)",
            "Lcom/apple/android/music/library/model/LibraryViewModel;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final observeChangesForNavigationFragment$lambda$13(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->handleEditSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final onCreateView$lambda$10(Lai/k;)Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/k<",
            "+",
            "Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;",
            ">;)",
            "Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final onSVPlaylistSessionEvent$lambda$14(Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;->d:Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-interface {p0, p1}, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;->a(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private static final onSVPlaylistSessionEvent$lambda$15(Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;Lcom/apple/android/music/common/BaseActivityFragment;Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;->d:Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    invoke-interface {p0, p2}, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;->a(Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-interface {p1}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p1}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-interface {p1}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string v0, "store"

    .line 27
    .line 28
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "factory"

    .line 32
    .line 33
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "defaultCreationExtras"

    .line 37
    .line 38
    invoke-static {p1, v0, p0, p2, p1}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const-class p1, Lcom/apple/android/music/common/PLSkipViewModel;

    .line 43
    .line 44
    invoke-static {p1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {p1}, Lvi/d;->h()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    if-eqz p2, :cond_1

    .line 53
    .line 54
    const-string v0, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 55
    .line 56
    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p0, p2, p1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    check-cast p0, Lcom/apple/android/music/common/PLSkipViewModel;

    .line 65
    .line 66
    const/4 p1, 0x1

    .line 67
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/PLSkipViewModel;->setSkipEvent(Z)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 72
    .line 73
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 74
    .line 75
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p0
.end method

.method private static final onViewCreated$lambda$1(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivityViewModel;->isTopGradientVisible()Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivityViewModel;->isTopGradientVisible()Landroidx/lifecycle/MutableLiveData;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0
.end method

.method private static final onViewCreated$lambda$2(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivityViewModel;->isBottomGradientVisible()Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivityViewModel;->isBottomGradientVisible()Landroidx/lifecycle/MutableLiveData;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0
.end method

.method private static final onViewCreated$lambda$3(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Integer;)Lkotlin/Unit;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivityViewModel;->getMusicContentContainerGradientsBaseColor()Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivityViewModel;->getMusicContentContainerGradientsBaseColor()Landroidx/lifecycle/MutableLiveData;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0
.end method

.method private static final onViewCreated$lambda$4(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Integer;)Lkotlin/Unit;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivityViewModel;->getMusicContentContainerTopGradientOverlayColor()Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivityViewModel;->getMusicContentContainerTopGradientOverlayColor()Landroidx/lifecycle/MutableLiveData;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0
.end method

.method private static final onViewCreated$lambda$5(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Integer;)Lkotlin/Unit;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivityViewModel;->getMusicContentContainerBottomGradientOverlayColor()Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivityViewModel;->getMusicContentContainerBottomGradientOverlayColor()Landroidx/lifecycle/MutableLiveData;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0
.end method

.method private static final onViewCreated$lambda$6(Lcom/apple/android/music/common/BaseActivityFragment;LBa/l0;)Lkotlin/Unit;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivityViewModel;->getFloatingElementColorScheme()Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivityViewModel;->getFloatingElementColorScheme()Landroidx/lifecycle/MutableLiveData;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0
.end method

.method private static final onViewCreated$lambda$7(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/music/viewmodel/h;)Lkotlin/Unit;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivityViewModel;->getSystemBarAppearance()Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eq p1, v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivityViewModel;->getSystemBarAppearance()Landroidx/lifecycle/MutableLiveData;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0
.end method

.method public static synthetic p1(Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSVPlaylistSessionEvent$lambda$14(Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final parseInitialBundleArguments()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "url"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v2

    .line 16
    :goto_0
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object v0, v2

    .line 30
    :goto_1
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 31
    .line 32
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    const-string v1, "com.android.apple.music.INTENT_KEY_INSTALL_REFERRER_URI"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    goto :goto_2

    .line 45
    :cond_3
    move-object v0, v2

    .line 46
    :goto_2
    const-string v1, "*/lyrics/*"

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_6

    .line 53
    .line 54
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v1, "metrics_page_url"

    .line 59
    .line 60
    if-eqz v0, :cond_4

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    goto :goto_3

    .line 67
    :cond_4
    move-object v0, v2

    .line 68
    :goto_3
    if-eqz v0, :cond_6

    .line 69
    .line 70
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    goto :goto_4

    .line 81
    :cond_5
    move-object v0, v2

    .line 82
    :goto_4
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 83
    .line 84
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->playOnLaunchObserver:Landroidx/lifecycle/K;

    .line 85
    .line 86
    if-nez v0, :cond_6

    .line 87
    .line 88
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 89
    .line 90
    const-class v1, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$v;

    .line 97
    .line 98
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/BaseActivityFragment$v;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 99
    .line 100
    .line 101
    new-instance v3, Lcom/apple/android/music/common/BaseActivityFragment$w;

    .line 102
    .line 103
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/BaseActivityFragment$w;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 104
    .line 105
    .line 106
    new-instance v4, Lcom/apple/android/music/common/BaseActivityFragment$x;

    .line 107
    .line 108
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/BaseActivityFragment$x;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 109
    .line 110
    .line 111
    invoke-static {p0, v0, v1, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$parseInitialBundleArguments$1;

    .line 116
    .line 117
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment$parseInitialBundleArguments$1;-><init>(Lai/k;)V

    .line 118
    .line 119
    .line 120
    iput-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->playOnLaunchObserver:Landroidx/lifecycle/K;

    .line 121
    .line 122
    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    const-string v1, "content_uri"

    .line 127
    .line 128
    if-eqz v0, :cond_7

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    goto :goto_5

    .line 135
    :cond_7
    move-object v0, v2

    .line 136
    :goto_5
    if-eqz v0, :cond_9

    .line 137
    .line 138
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    if-eqz v0, :cond_8

    .line 143
    .line 144
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    :cond_8
    iput-object v2, p0, Lcom/apple/android/music/common/BaseActivityFragment;->openUrl:Ljava/lang/String;

    .line 149
    .line 150
    goto :goto_7

    .line 151
    :cond_9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    const-string v1, "original_url"

    .line 156
    .line 157
    if-eqz v0, :cond_a

    .line 158
    .line 159
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    goto :goto_6

    .line 164
    :cond_a
    move-object v0, v2

    .line 165
    :goto_6
    if-eqz v0, :cond_c

    .line 166
    .line 167
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    if-eqz v0, :cond_b

    .line 172
    .line 173
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    :cond_b
    iput-object v2, p0, Lcom/apple/android/music/common/BaseActivityFragment;->openUrl:Ljava/lang/String;

    .line 178
    .line 179
    :cond_c
    :goto_7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    const/4 v1, 0x0

    .line 184
    if-eqz v0, :cond_d

    .line 185
    .line 186
    const-string v2, "intent_key_playlist_track_count"

    .line 187
    .line 188
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    goto :goto_8

    .line 193
    :cond_d
    move v0, v1

    .line 194
    :goto_8
    iput v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->editPlaylistSessionTrackCount:I

    .line 195
    .line 196
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    if-eqz v0, :cond_e

    .line 201
    .line 202
    const-string v2, "intent_key_show_offline_banner"

    .line 203
    .line 204
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    const/4 v2, 0x1

    .line 209
    if-ne v0, v2, :cond_e

    .line 210
    .line 211
    move v1, v2

    .line 212
    :cond_e
    iput-boolean v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->showOfflineBanner:Z

    .line 213
    .line 214
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->setDisplayOfflineBanner(Z)V

    .line 215
    .line 216
    .line 217
    return-void
.end method

.method private static final parseInitialBundleArguments$lambda$0(Lai/k;)Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/k<",
            "+",
            "Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;",
            ">;)",
            "Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 6
    .line 7
    return-object p0
.end method

.method public static synthetic q1(Lcom/apple/android/music/common/BaseActivityFragment;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->setDisplayOfflineBanner$lambda$17(Lcom/apple/android/music/common/BaseActivityFragment;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final refreshFloatingElementsState()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->isTopGradientVisible()Landroidx/lifecycle/H;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {v0, v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setTopGradientVisible(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->isBottomGradientVisible()Landroidx/lifecycle/H;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-virtual {v0, v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setBottomGradientVisible(Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerGradientsBaseColor()Landroidx/lifecycle/H;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Ljava/lang/Integer;

    .line 66
    .line 67
    if-eqz v1, :cond_0

    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const v2, 0x7f060031

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v2}, Landroid/content/Context;->getColor(I)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    :goto_0
    invoke-virtual {v0, v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setContainerGradientsBaseColor(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerTopGradientOverlayColor()Landroidx/lifecycle/H;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    check-cast v1, Ljava/lang/Integer;

    .line 105
    .line 106
    const/4 v2, 0x0

    .line 107
    if-eqz v1, :cond_1

    .line 108
    .line 109
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    goto :goto_1

    .line 114
    :cond_1
    move v1, v2

    .line 115
    :goto_1
    invoke-virtual {v0, v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setContainerTopGradientOverlayColor(I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    check-cast v1, Ljava/lang/Integer;

    .line 135
    .line 136
    if-eqz v1, :cond_2

    .line 137
    .line 138
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    :cond_2
    invoke-virtual {v0, v2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setContainerBottomGradientOverlayColor(I)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getFloatingElementColorScheme()Landroidx/lifecycle/H;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    check-cast v1, LBa/l0;

    .line 162
    .line 163
    if-nez v1, :cond_3

    .line 164
    .line 165
    sget-object v1, LBa/l0;->c:LBa/l0;

    .line 166
    .line 167
    :cond_3
    invoke-virtual {v0, v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setFloatingElementColorScheme(LBa/l0;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    invoke-virtual {p0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getSystemBarAppearance()Landroidx/lifecycle/H;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    check-cast p0, Lcom/apple/android/music/viewmodel/h;

    .line 187
    .line 188
    if-nez p0, :cond_4

    .line 189
    .line 190
    sget-object p0, Lcom/apple/android/music/viewmodel/h;->AUTO:Lcom/apple/android/music/viewmodel/h;

    .line 191
    .line 192
    :cond_4
    invoke-virtual {v0, p0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setSystemBarAppearance(Lcom/apple/android/music/viewmodel/h;)V

    .line 193
    .line 194
    .line 195
    return-void
.end method

.method private final registerFavoriteUpdateListener()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getViewLifecycleOwner(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, LS/B0;

    .line 15
    .line 16
    const/4 v2, 0x3

    .line 17
    invoke-direct {v1, p0, v2}, LS/B0;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0, v1}, Lcom/apple/android/music/common/activity/H$a;->a(LNj/G;Loi/l;)LNj/J0;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private static final registerFavoriteUpdateListener$lambda$11(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/music/common/v0;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "newEntityLikeState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->reloadFromFavoriteUpdateEvent(Lcom/apple/android/music/common/v0;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method private static final setDisplayOfflineBanner$lambda$17(Lcom/apple/android/music/common/BaseActivityFragment;Z)Lkotlin/Unit;
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x2f

    .line 6
    .line 7
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setAndNotifyActivityAttributeChange(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, v1, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->writeAttribute(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method private static final shouldAllowPreviewPlayForItem$lambda$18(Lai/k;)Lcom/apple/android/music/common/ActivityViewModel;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/k<",
            "+",
            "Lcom/apple/android/music/common/ActivityViewModel;",
            ">;)",
            "Lcom/apple/android/music/common/ActivityViewModel;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 6
    .line 7
    return-object p0
.end method

.method private final startListeningAppEvents()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getViewLifecycleOwner(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$M;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/BaseActivityFragment$M;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    const/4 v3, 0x3

    .line 21
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notificationCenterJob:LNj/r0;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public adapterAllowsExternalRefresh()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public autoPlayContent()V
    .locals 0

    .line 1
    return-void
.end method

.method public final configureTooltipPointer(LBf/n;Landroid/view/View;)V
    .locals 7

    .line 1
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer$default(Lcom/apple/android/music/common/BaseActivityFragment;LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;ILjava/lang/Object;)V

    return-void
.end method

.method public final configureTooltipPointer(LBf/n;Landroid/view/View;Landroid/view/View;)V
    .locals 7

    .line 2
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer$default(Lcom/apple/android/music/common/BaseActivityFragment;LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;ILjava/lang/Object;)V

    return-void
.end method

.method public final configureTooltipPointer(LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;)V
    .locals 7

    if-eqz p1, :cond_6

    if-eqz p2, :cond_6

    if-nez p3, :cond_0

    if-nez p4, :cond_0

    goto/16 :goto_3

    .line 3
    :cond_0
    invoke-interface {p1}, LBf/n;->getShapeAppearanceModel()LBf/j;

    move-result-object p0

    .line 4
    iget-object p0, p0, LBf/j;->i:LBf/f;

    .line 5
    const-string v0, "getTopEdge(...)"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    instance-of v0, p0, LV7/a;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 7
    move-object v2, p0

    check-cast v2, LV7/a;

    .line 8
    iget v2, v2, LV7/a;->b:F

    goto :goto_0

    .line 9
    :cond_1
    instance-of v2, p0, Lcom/apple/android/music/profiles/b;

    if-eqz v2, :cond_2

    .line 10
    move-object v2, p0

    check-cast v2, Lcom/apple/android/music/profiles/b;

    .line 11
    iget v2, v2, Lcom/apple/android/music/profiles/b;->a:F

    goto :goto_0

    :cond_2
    move v2, v1

    :goto_0
    cmpg-float v1, v2, v1

    if-gez v1, :cond_6

    const/high16 v1, 0x40000000    # 2.0f

    const/4 v2, 0x0

    const/4 v3, 0x2

    if-eqz p3, :cond_3

    .line 12
    new-array p4, v3, [I

    .line 13
    invoke-virtual {p3, p4}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 14
    aget p4, p4, v2

    int-to-float p4, p4

    invoke-virtual {p3}, Landroid/view/View;->getPaddingLeft()I

    move-result v4

    int-to-float v4, v4

    add-float/2addr p4, v4

    .line 15
    invoke-virtual {p3}, Landroid/view/View;->getWidth()I

    move-result v4

    invoke-virtual {p3}, Landroid/view/View;->getPaddingStart()I

    move-result v5

    sub-int/2addr v4, v5

    invoke-virtual {p3}, Landroid/view/View;->getPaddingEnd()I

    move-result p3

    sub-int/2addr v4, p3

    int-to-float p3, v4

    div-float/2addr p3, v1

    add-float/2addr p3, p4

    goto :goto_1

    :cond_3
    if-eqz p4, :cond_6

    const-wide/16 v4, 0x0

    .line 16
    invoke-interface {p4, v4, v5}, Lm1/A;->y(J)J

    move-result-wide v4

    const/16 p3, 0x20

    shr-long/2addr v4, p3

    long-to-int v4, v4

    .line 17
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    .line 18
    invoke-interface {p4}, Lm1/A;->a()J

    move-result-wide v5

    shr-long p3, v5, p3

    long-to-int p3, p3

    int-to-float p3, p3

    div-float/2addr p3, v1

    add-float/2addr p3, v4

    .line 19
    :goto_1
    invoke-interface {p1}, LBf/n;->getShapeAppearanceModel()LBf/j;

    move-result-object p4

    .line 20
    iget-object p4, p4, LBf/j;->e:LBf/c;

    .line 21
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    invoke-interface {p4, v1}, LBf/c;->a(Landroid/graphics/RectF;)F

    move-result p4

    .line 22
    invoke-virtual {p2}, Landroid/view/View;->getPaddingLeft()I

    move-result v1

    .line 23
    new-array v3, v3, [I

    .line 24
    invoke-virtual {p2, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 25
    aget p2, v3, v2

    sub-float/2addr p3, p4

    int-to-float p4, v1

    sub-float/2addr p3, p4

    int-to-float p2, p2

    sub-float/2addr p3, p2

    if-eqz v0, :cond_4

    .line 26
    check-cast p0, LV7/a;

    .line 27
    iput p3, p0, LV7/a;->b:F

    goto :goto_2

    .line 28
    :cond_4
    instance-of p2, p0, Lcom/apple/android/music/profiles/b;

    if-eqz p2, :cond_5

    .line 29
    check-cast p0, Lcom/apple/android/music/profiles/b;

    .line 30
    iput p3, p0, Lcom/apple/android/music/profiles/b;->a:F

    .line 31
    :cond_5
    :goto_2
    invoke-interface {p1}, LBf/n;->getShapeAppearanceModel()LBf/j;

    move-result-object p0

    invoke-interface {p1, p0}, LBf/n;->setShapeAppearanceModel(LBf/j;)V

    :cond_6
    :goto_3
    return-void
.end method

.method public dismissKeyboard()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v0, v1

    .line 20
    :goto_0
    if-eqz v0, :cond_3

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    const-string v2, "input_method"

    .line 29
    .line 30
    invoke-virtual {p0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-object p0, v1

    .line 36
    :goto_1
    instance-of v2, p0, Landroid/view/inputmethod/InputMethodManager;

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    move-object v1, p0

    .line 41
    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    .line 42
    .line 43
    :cond_2
    if-eqz v1, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const/4 v0, 0x0

    .line 50
    invoke-virtual {v1, p0, v0}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 51
    .line 52
    .line 53
    :cond_3
    return-void
.end method

.method public bridge synthetic getActivity()Landroid/app/Activity;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getActivityLevelAttributesReaderInterface()Lcom/apple/android/music/viewmodel/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/recyclerview/widget/RecyclerView$f<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public final getAttribute(ILjava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    const-string v0, "expectedValue"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->fragmentAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    if-eqz p0, :cond_1

    .line 2
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_1
    return-object v0
.end method

.method public final getAttribute(ILjava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I",
            "Ljava/lang/Class<",
            "TT;>;TT;)TT;"
        }
    .end annotation

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->fragmentAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1, p2, p3}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    const-class v1, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$c;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/BaseActivityFragment$c;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 24
    .line 25
    .line 26
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$d;

    .line 27
    .line 28
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment$d;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 29
    .line 30
    .line 31
    new-instance v3, Lcom/apple/android/music/common/BaseActivityFragment$e;

    .line 32
    .line 33
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/BaseActivityFragment$e;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState$lambda$16(Lai/k;)Lcom/apple/android/music/library2/LibraryViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-nez p0, :cond_0

    .line 49
    .line 50
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 51
    .line 52
    :cond_0
    return-object p0

    .line 53
    :cond_1
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 54
    .line 55
    return-object p0
.end method

.method public final getCurrentPlaybackId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x29

    .line 6
    .line 7
    const-class v1, Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/String;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final getCurrentPlaybackPersistentId()Ljava/lang/Long;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x27

    .line 6
    .line 7
    sget-object v1, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/Long;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final getCurrentPlaybackState()I
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x28

    .line 6
    .line 7
    const-class v1, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/Integer;

    .line 14
    .line 15
    if-nez p0, :cond_1

    .line 16
    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public getEditPlaylistSessionTrackCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->editPlaylistSessionTrackCount:I

    .line 2
    .line 3
    return p0
.end method

.method public final getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->floatingElementsViewModel$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->libraryViewModel$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mainViewModel$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public getMetricImpressionLogger()LN8/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isMetricEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public getMetricPage()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricPageType()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricPageId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0

    .line 16
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricPageType()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricPageId()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string v1, "_"

    .line 25
    .line 26
    invoke-static {v0, v1, p0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public getMetricPageContext()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->findContainingBottomTab()Lcom/apple/android/music/common/z;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 14
    .line 15
    if-eqz p0, :cond_5

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    sparse-switch v0, :sswitch_data_0

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :sswitch_0
    const-string v0, "LIBRARY"

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-nez p0, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const-string p0, "Library"

    .line 35
    .line 36
    return-object p0

    .line 37
    :sswitch_1
    const-string v0, "RADIO"

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const-string p0, "Radio"

    .line 47
    .line 48
    return-object p0

    .line 49
    :sswitch_2
    const-string v0, "HOME"

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-eqz p0, :cond_5

    .line 56
    .line 57
    const-string p0, "Home"

    .line 58
    .line 59
    return-object p0

    .line 60
    :sswitch_3
    const-string v0, "NEW"

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-nez p0, :cond_3

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    const-string p0, "New"

    .line 70
    .line 71
    return-object p0

    .line 72
    :sswitch_4
    const-string v0, "SEARCH"

    .line 73
    .line 74
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    if-nez p0, :cond_4

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_4
    const-string p0, "Search"

    .line 82
    .line 83
    return-object p0

    .line 84
    :cond_5
    :goto_1
    const-string p0, ""

    .line 85
    .line 86
    return-object p0

    .line 87
    :sswitch_data_0
    .sparse-switch
        -0x6e72a658 -> :sswitch_4
        0x12d80 -> :sswitch_3
        0x21ecdf -> :sswitch_2
        0x4a21bdb -> :sswitch_1
        0x34b3b09b -> :sswitch_0
    .end sparse-switch
.end method

.method public getMetricPageDetails()Ljava/util/HashMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v0, v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string v0, "null cannot be cast to non-null type com.apple.android.music.common.activity.TopNavigationActivity"

    .line 20
    .line 21
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 25
    .line 26
    new-instance p0, Ljava/util/HashMap;

    .line 27
    .line 28
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 29
    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method

.method public getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getMetricPageSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getMetricPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, ""

    .line 7
    .line 8
    return-object p0
.end method

.method public final getObserveChangesFromPlayer()Lcom/apple/android/music/viewmodel/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromPlayer:Lcom/apple/android/music/viewmodel/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOfflineBannerVisible()Z
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->fragmentAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    .line 7
    const/16 v1, 0x2f

    .line 8
    .line 9
    sget-object v2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 10
    .line 11
    invoke-interface {p0, v1, v2, v0}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public getOpenUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->openUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getOptionsMenuLayout()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getPageEventExtraFields()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageEventExtraFields:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlayerLevelAttributesReaderInterface()Lcom/apple/android/music/viewmodel/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaylistSession()LJ9/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x20

    .line 6
    .line 7
    const-class v1, LJ9/a;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, LJ9/a;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getRefApp()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getRefUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getScrollStateHolder()Lcom/apple/android/music/common/views/l0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->scrollStateHolder:Lcom/apple/android/music/common/views/l0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShowOfflineBanner()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->showOfflineBanner:Z

    .line 2
    .line 3
    return p0
.end method

.method public getTitleScrollListenerViewBundles()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh8/a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/common/BaseActivityFragment;->DEFAULT_TITLE_SCROLL_LIST:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public initViewModels()V
    .locals 11

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$f;

    .line 10
    .line 11
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment$f;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 12
    .line 13
    .line 14
    new-instance v3, Lcom/apple/android/music/common/BaseActivityFragment$g;

    .line 15
    .line 16
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/BaseActivityFragment$g;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 17
    .line 18
    .line 19
    new-instance v4, Lcom/apple/android/music/common/BaseActivityFragment$h;

    .line 20
    .line 21
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/BaseActivityFragment$h;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->initViewModels$lambda$8(Lai/k;)Lcom/apple/android/music/common/ActivityViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iput-object v2, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 33
    .line 34
    invoke-static {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->initViewModels$lambda$8(Lai/k;)Lcom/apple/android/music/common/ActivityViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iput-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 39
    .line 40
    const-class v1, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$i;

    .line 47
    .line 48
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/BaseActivityFragment$i;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 49
    .line 50
    .line 51
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$j;

    .line 52
    .line 53
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment$j;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 54
    .line 55
    .line 56
    new-instance v3, Lcom/apple/android/music/common/BaseActivityFragment$k;

    .line 57
    .line 58
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/BaseActivityFragment$k;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 59
    .line 60
    .line 61
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->initViewModels$lambda$9(Lai/k;)Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iput-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 70
    .line 71
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    const-string v4, "store"

    .line 84
    .line 85
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const-string v5, "factory"

    .line 89
    .line 90
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    const-string v6, "defaultCreationExtras"

    .line 94
    .line 95
    invoke-static {v3, v6, v1, v2, v3}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    const-class v2, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 100
    .line 101
    invoke-static {v2}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-interface {v3}, Lvi/d;->h()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    const-string v8, "Local and anonymous classes can not be ViewModels"

    .line 110
    .line 111
    if-eqz v7, :cond_2

    .line 112
    .line 113
    const-string v9, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 114
    .line 115
    invoke-virtual {v9, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    invoke-virtual {v1, v7, v3}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    check-cast v1, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 124
    .line 125
    iput-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->fragmentAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 126
    .line 127
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    instance-of v7, v3, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 132
    .line 133
    if-eqz v7, :cond_1

    .line 134
    .line 135
    const-string v7, "owner"

    .line 136
    .line 137
    invoke-static {v3, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-interface {v3}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    invoke-interface {v3}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    invoke-interface {v3}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-static {v10, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-static {v3, v6, v7, v10, v3}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    invoke-static {v2}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-interface {v2}, Lvi/d;->h()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    if-eqz v4, :cond_0

    .line 171
    .line 172
    invoke-virtual {v9, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-virtual {v3, v4, v2}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    check-cast v2, Lcom/apple/android/music/viewmodel/b;

    .line 181
    .line 182
    iput-object v2, p0, Lcom/apple/android/music/common/BaseActivityFragment;->parentFragmentAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 183
    .line 184
    goto :goto_0

    .line 185
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 186
    .line 187
    invoke-direct {p0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw p0

    .line 191
    :cond_1
    :goto_0
    iput-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 192
    .line 193
    invoke-static {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->initViewModels$lambda$9(Lai/k;)Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromPlayer:Lcom/apple/android/music/viewmodel/d;

    .line 198
    .line 199
    return-void

    .line 200
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 201
    .line 202
    invoke-direct {p0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    throw p0
.end method

.method public final initializeToolbarCollapseViewVisible(Lkc/a;)V
    .locals 1

    .line 1
    const/16 v0, 0x1d

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->setAndNotifyActivityAttributeChange(ILjava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->writeAttribute(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public invalidateOptionsMenu()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x16

    .line 6
    .line 7
    invoke-interface {p0, v0}, Lcom/apple/android/music/viewmodel/c;->notifyEvent(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final invalidateSocialProfile()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x48

    .line 6
    .line 7
    invoke-interface {p0, v0}, Lcom/apple/android/music/viewmodel/c;->notifyEvent(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public isAddMusicMode()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public isAddMusicToPlaylistMode()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final isAutoPlay()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x1e

    .line 6
    .line 7
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final isCurrentNavigationDestination()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v0, v0, Landroidx/fragment/app/G;->y:Landroidx/fragment/app/o;

    .line 12
    .line 13
    if-ne v0, p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public isDownloadedMusicMode()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public isMetricEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isPageReadyForMetric()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->isPageReadyForMetric:Z

    .line 2
    .line 3
    return p0
.end method

.method public isProcessEditPlEvents()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public logPageEvent(Ljava/lang/String;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final notifyActivityOfChanges()Lcom/apple/android/music/viewmodel/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final notifyActivityOfEvent(I)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    return-void
.end method

.method public final notifyActivityOfEvent(ILjava/lang/Object;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/viewmodel/c;->notifyEvent(ILjava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final notifyActivityStickyEvent(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/viewmodel/c;->notifyStickyEvent(ILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final notifyStickyEvent(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityStickyEvent(ILjava/lang/Object;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public observeChangesForNavigationFragment()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->startListeningAppEvents()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$1;

    .line 13
    .line 14
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$1;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$2;

    .line 30
    .line 31
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$2;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 32
    .line 33
    .line 34
    const/4 v1, 0x2

    .line 35
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$3;

    .line 47
    .line 48
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$3;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 49
    .line 50
    .line 51
    const/4 v1, 0x3

    .line 52
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 56
    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$4;

    .line 64
    .line 65
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$4;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 66
    .line 67
    .line 68
    const/4 v1, 0x4

    .line 69
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 70
    .line 71
    .line 72
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 73
    .line 74
    if-eqz v0, :cond_4

    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$5;

    .line 81
    .line 82
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$5;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 83
    .line 84
    .line 85
    const/16 v1, 0x8

    .line 86
    .line 87
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 88
    .line 89
    .line 90
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 91
    .line 92
    if-eqz v0, :cond_5

    .line 93
    .line 94
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$6;

    .line 99
    .line 100
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$6;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 101
    .line 102
    .line 103
    const/16 v1, 0x53

    .line 104
    .line 105
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 109
    .line 110
    if-eqz v0, :cond_6

    .line 111
    .line 112
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$7;

    .line 117
    .line 118
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$7;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 119
    .line 120
    .line 121
    const/16 v1, 0xa

    .line 122
    .line 123
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 124
    .line 125
    .line 126
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 127
    .line 128
    if-eqz v0, :cond_7

    .line 129
    .line 130
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$8;

    .line 135
    .line 136
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$8;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 137
    .line 138
    .line 139
    const/4 v1, 0x7

    .line 140
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 141
    .line 142
    .line 143
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 144
    .line 145
    if-eqz v0, :cond_8

    .line 146
    .line 147
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$9;

    .line 152
    .line 153
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$9;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 154
    .line 155
    .line 156
    const/16 v1, 0xb

    .line 157
    .line 158
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 159
    .line 160
    .line 161
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 162
    .line 163
    if-eqz v0, :cond_9

    .line 164
    .line 165
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$10;

    .line 170
    .line 171
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$10;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 172
    .line 173
    .line 174
    const/16 v1, 0x2e

    .line 175
    .line 176
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 177
    .line 178
    .line 179
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 180
    .line 181
    if-eqz v0, :cond_a

    .line 182
    .line 183
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$11;

    .line 188
    .line 189
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$11;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 190
    .line 191
    .line 192
    const/16 v1, 0x41

    .line 193
    .line 194
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 195
    .line 196
    .line 197
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 198
    .line 199
    if-eqz v0, :cond_b

    .line 200
    .line 201
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$12;

    .line 206
    .line 207
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$12;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 208
    .line 209
    .line 210
    const/16 v1, 0x42

    .line 211
    .line 212
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 213
    .line 214
    .line 215
    :cond_b
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 216
    .line 217
    if-eqz v0, :cond_c

    .line 218
    .line 219
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$13;

    .line 224
    .line 225
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$13;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 226
    .line 227
    .line 228
    const/16 v1, 0x4a

    .line 229
    .line 230
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 231
    .line 232
    .line 233
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 234
    .line 235
    if-eqz v0, :cond_d

    .line 236
    .line 237
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$14;

    .line 242
    .line 243
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$14;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 244
    .line 245
    .line 246
    const/16 v1, 0x40

    .line 247
    .line 248
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 249
    .line 250
    .line 251
    :cond_d
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromPlayer:Lcom/apple/android/music/viewmodel/d;

    .line 252
    .line 253
    if-nez v0, :cond_e

    .line 254
    .line 255
    goto/16 :goto_0

    .line 256
    .line 257
    :cond_e
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$15;

    .line 262
    .line 263
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$15;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 264
    .line 265
    .line 266
    const/16 v1, 0x27

    .line 267
    .line 268
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeAttribute(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 269
    .line 270
    .line 271
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromPlayer:Lcom/apple/android/music/viewmodel/d;

    .line 272
    .line 273
    if-eqz v0, :cond_f

    .line 274
    .line 275
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$16;

    .line 280
    .line 281
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$16;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 282
    .line 283
    .line 284
    const/16 v1, 0x28

    .line 285
    .line 286
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeAttribute(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 287
    .line 288
    .line 289
    :cond_f
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromPlayer:Lcom/apple/android/music/viewmodel/d;

    .line 290
    .line 291
    if-eqz v0, :cond_10

    .line 292
    .line 293
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$17;

    .line 298
    .line 299
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$17;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 300
    .line 301
    .line 302
    const/16 v1, 0x29

    .line 303
    .line 304
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeAttribute(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 305
    .line 306
    .line 307
    :cond_10
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 308
    .line 309
    const-class v1, Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 310
    .line 311
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$l;

    .line 316
    .line 317
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/BaseActivityFragment$l;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 318
    .line 319
    .line 320
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$m;

    .line 321
    .line 322
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment$m;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 323
    .line 324
    .line 325
    new-instance v3, Lcom/apple/android/music/common/BaseActivityFragment$n;

    .line 326
    .line 327
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/BaseActivityFragment$n;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 328
    .line 329
    .line 330
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    invoke-static {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesForNavigationFragment$lambda$12(Lai/k;)Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryViewModel;->getPlaylistSessionEventMutableLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    new-instance v2, Lcom/apple/android/music/common/d;

    .line 347
    .line 348
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/d;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 352
    .line 353
    .line 354
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 355
    .line 356
    if-eqz v0, :cond_11

    .line 357
    .line 358
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$19;

    .line 363
    .line 364
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$19;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 365
    .line 366
    .line 367
    const/16 v1, 0x3a

    .line 368
    .line 369
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 370
    .line 371
    .line 372
    :cond_11
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 373
    .line 374
    if-eqz v0, :cond_12

    .line 375
    .line 376
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$20;

    .line 381
    .line 382
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$20;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V

    .line 383
    .line 384
    .line 385
    const/16 p0, 0x2d

    .line 386
    .line 387
    invoke-interface {v0, p0, v2}, Lcom/apple/android/music/viewmodel/d;->observeAttribute(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 388
    .line 389
    .line 390
    :cond_12
    :goto_0
    return-void
.end method

.method public onAddToLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "event"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onBackPressed()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroidx/fragment/app/G;->H()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    return v1

    .line 31
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/G;->T()V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x1

    .line 39
    return p0
.end method

.method public onBookKeeperUpdateEvent(Lcom/apple/android/music/player/bookkeeper/BookKeeperUpdateEvent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onBottomSheetCollapsed()V
    .locals 0

    .line 1
    return-void
.end method

.method public onBottomSheetExpanded()V
    .locals 0

    .line 1
    return-void
.end method

.method public onBottomSheetSlide(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public onBrowserConnected(LJ4/x;)V
    .locals 0

    .line 1
    const-string p0, "mediaBrowser"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getDefaultGradientBaseColor()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0, v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setContainerGradientsBaseColor(I)V

    .line 17
    .line 18
    .line 19
    new-instance v0, Lcom/apple/android/music/common/BaseActivityFragment$o;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/BaseActivityFragment$o;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mPlayerExpandedSubscriber:Ljava/lang/Object;

    .line 25
    .line 26
    new-instance v0, Lcom/apple/android/music/common/BaseActivityFragment$p;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/BaseActivityFragment$p;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mPlayerCollapsedSubscriber:Ljava/lang/Object;

    .line 32
    .line 33
    new-instance v0, Lcom/apple/android/music/common/BaseActivityFragment$q;

    .line 34
    .line 35
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/BaseActivityFragment$q;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mPlayerSlideSubscriber:Ljava/lang/Object;

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->initViewModels()V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->parseInitialBundleArguments()V

    .line 44
    .line 45
    .line 46
    new-instance v0, Lcom/apple/android/music/utils/J0;

    .line 47
    .line 48
    invoke-direct {v0}, Lcom/apple/android/music/utils/J0;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->storeHelper:Lcom/apple/android/music/utils/J0;

    .line 52
    .line 53
    new-instance v0, Lcom/apple/android/music/common/views/l0;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 56
    .line 57
    .line 58
    new-instance v1, Ljava/util/HashSet;

    .line 59
    .line 60
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object v1, v0, Lcom/apple/android/music/common/views/l0;->a:Ljava/util/HashSet;

    .line 64
    .line 65
    new-instance v1, Ljava/util/HashMap;

    .line 66
    .line 67
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object v1, v0, Lcom/apple/android/music/common/views/l0;->b:Ljava/util/HashMap;

    .line 71
    .line 72
    new-instance v1, Landroid/os/Bundle;

    .line 73
    .line 74
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-object v1, v0, Lcom/apple/android/music/common/views/l0;->c:Landroid/os/Bundle;

    .line 78
    .line 79
    if-eqz p1, :cond_0

    .line 80
    .line 81
    const-string v1, "scroll_state_bundle"

    .line 82
    .line 83
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-eqz p1, :cond_0

    .line 88
    .line 89
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-eqz v2, :cond_0

    .line 102
    .line 103
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    check-cast v2, Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    iget-object v4, v0, Lcom/apple/android/music/common/views/l0;->b:Ljava/util/HashMap;

    .line 114
    .line 115
    invoke-virtual {v4, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_0
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->scrollStateHolder:Lcom/apple/android/music/common/views/l0;

    .line 120
    .line 121
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    iput-boolean p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->areMusicVideosAllowed:Z

    .line 130
    .line 131
    return-void
.end method

.method public onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 1

    .line 1
    const-string v0, "menu"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "inflater"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Landroid/view/Menu;->clear()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getOptionsMenuLayout()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getOptionsMenuLayout()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {p2, v0, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/o;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iget-object p3, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mPlayerExpandedSubscriber:Ljava/lang/Object;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p2, v0, p3, v0}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    iget-object p3, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mPlayerCollapsedSubscriber:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-virtual {p2, v0, p3, v0}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget-object p3, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mPlayerSlideSubscriber:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-virtual {p2, v0, p3, v0}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 36
    .line 37
    .line 38
    iget-object p2, p0, Lcom/apple/android/music/common/BaseActivityFragment;->playOnLaunchObserver:Landroidx/lifecycle/K;

    .line 39
    .line 40
    if-eqz p2, :cond_0

    .line 41
    .line 42
    sget-object p2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 43
    .line 44
    const-class p3, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 45
    .line 46
    invoke-virtual {p2, p3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    new-instance p3, Lcom/apple/android/music/common/BaseActivityFragment$r;

    .line 51
    .line 52
    invoke-direct {p3, p0}, Lcom/apple/android/music/common/BaseActivityFragment$r;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 53
    .line 54
    .line 55
    new-instance v0, Lcom/apple/android/music/common/BaseActivityFragment$s;

    .line 56
    .line 57
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/BaseActivityFragment$s;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 58
    .line 59
    .line 60
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$t;

    .line 61
    .line 62
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/BaseActivityFragment$t;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 63
    .line 64
    .line 65
    invoke-static {p0, p2, p3, v0, v1}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-static {p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView$lambda$10(Lai/k;)Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p2}, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->getLivePlayAction()Landroidx/lifecycle/H;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->playOnLaunchObserver:Landroidx/lifecycle/K;

    .line 82
    .line 83
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 87
    .line 88
    .line 89
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getOptionsMenuLayout()I

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    if-eqz p2, :cond_1

    .line 94
    .line 95
    const/4 p2, 0x1

    .line 96
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 97
    .line 98
    .line 99
    :cond_1
    iget-object p2, p0, Lcom/apple/android/music/common/BaseActivityFragment;->scrollStateHolder:Lcom/apple/android/music/common/views/l0;

    .line 100
    .line 101
    if-eqz p2, :cond_2

    .line 102
    .line 103
    iget-object p3, p2, Lcom/apple/android/music/common/views/l0;->c:Landroid/os/Bundle;

    .line 104
    .line 105
    if-eqz p3, :cond_2

    .line 106
    .line 107
    invoke-virtual {p3}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_2

    .line 120
    .line 121
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    check-cast v1, Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {p3, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    iget-object v3, p2, Lcom/apple/android/music/common/views/l0;->b:Ljava/util/HashMap;

    .line 132
    .line 133
    invoke-virtual {v3, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_2
    new-instance p2, Lcom/apple/android/music/common/BaseActivityFragment$u;

    .line 138
    .line 139
    invoke-direct {p2, p0}, Lcom/apple/android/music/common/BaseActivityFragment$u;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 143
    .line 144
    .line 145
    move-result-object p3

    .line 146
    if-eqz p3, :cond_3

    .line 147
    .line 148
    invoke-virtual {p3}, Le/i;->m0()Le/y;

    .line 149
    .line 150
    .line 151
    move-result-object p3

    .line 152
    if-eqz p3, :cond_3

    .line 153
    .line 154
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    const-string v1, "getViewLifecycleOwner(...)"

    .line 159
    .line 160
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p3, v0, p2}, Le/y;->a(Landroidx/lifecycle/C;Le/t;)V

    .line 164
    .line 165
    .line 166
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->registerFavoriteUpdateListener()V

    .line 167
    .line 168
    .line 169
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->fragmentAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 7
    .line 8
    invoke-super {p0}, Landroidx/fragment/app/o;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notificationCenterJob:LNj/r0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v1, "fragment view destroyed"

    .line 9
    .line 10
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notificationCenterJob:LNj/r0;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mPlayerExpandedSubscriber:Ljava/lang/Object;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mPlayerExpandedSubscriber:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Llh/b;->l(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mPlayerCollapsedSubscriber:Ljava/lang/Object;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mPlayerCollapsedSubscriber:Ljava/lang/Object;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Llh/b;->l(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mPlayerSlideSubscriber:Ljava/lang/Object;

    .line 43
    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->mPlayerSlideSubscriber:Ljava/lang/Object;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Llh/b;->l(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 56
    .line 57
    if-eqz v0, :cond_4

    .line 58
    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    invoke-interface {v0, p0}, Lcom/apple/android/music/viewmodel/d;->clearAllObservers(Landroidx/lifecycle/C;)V

    .line 62
    .line 63
    .line 64
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->scrollStateHolder:Lcom/apple/android/music/common/views/l0;

    .line 65
    .line 66
    if-eqz p0, :cond_5

    .line 67
    .line 68
    if-eqz p0, :cond_5

    .line 69
    .line 70
    new-instance v0, Landroid/os/Bundle;

    .line 71
    .line 72
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object v0, p0, Lcom/apple/android/music/common/views/l0;->c:Landroid/os/Bundle;

    .line 76
    .line 77
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/l0;->b(Landroid/os/Bundle;)V

    .line 78
    .line 79
    .line 80
    :cond_5
    return-void
.end method

.method public onFragmentChange(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/common/I0$b;Z)V
    .locals 3

    if-nez p1, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/16 v0, 0x1c

    .line 6
    const-class v1, Ljava/lang/Boolean;

    invoke-interface {p1, v0, v1, p2}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 7
    const-string v2, "null cannot be cast to non-null type kotlin.Boolean"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setToolbarCollapseViewVisible(Z)V

    const/16 v0, 0x2f

    .line 9
    invoke-interface {p1, v0, v1, p2}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    .line 10
    const-string v0, "getAttributeValue(...)"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Ljava/lang/Boolean;

    .line 11
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    .line 12
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->setDisplayOfflineBanner(Z)V

    .line 13
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getDefaultConfigCollapsingToolbarPayload()Lkc/a;

    move-result-object p2

    const/16 v0, 0x1d

    .line 14
    const-class v1, Lkc/a;

    invoke-interface {p1, v0, v1, p2}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkc/a;

    .line 15
    invoke-static {}, Lja/Y;->f()Z

    move-result p2

    .line 16
    iput-boolean p2, p1, Lkc/a;->f:Z

    .line 17
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->initializeToolbarCollapseViewVisible(Lkc/a;)V

    if-eqz p3, :cond_1

    const/4 p1, 0x0

    .line 18
    invoke-static {p0, p1}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onFragmentChange(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    move-result-object v0

    instance-of v0, v0, Landroidx/navigation/fragment/NavHostFragment;

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->fragmentAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCallback()Lcom/apple/android/music/common/I0$b;

    move-result-object v1

    .line 4
    invoke-virtual {p0, v0, v1, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentChange(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/common/I0$b;Z)V

    return-void
.end method

.method public onFragmentHidden(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isVisible()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->refreshFloatingElementsState()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public onNetworkConnectionStateChangeEvent()V
    .locals 4

    .line 1
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-string v3, "store"

    .line 14
    .line 15
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v3, "factory"

    .line 19
    .line 20
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v3, "defaultCreationExtras"

    .line 24
    .line 25
    invoke-static {v2, v3, v0, v1, v2}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-class v1, Lcom/apple/android/music/common/BaseViewModel;

    .line 30
    .line 31
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    const-string v3, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 42
    .line 43
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v0, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lcom/apple/android/music/common/BaseViewModel;

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseViewModel;->updateNetworkConnectionStatus()V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    .line 57
    .line 58
    if-eqz v0, :cond_0

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const-string v1, "NETWORK_ERROR_TAG"

    .line 65
    .line 66
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_0

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->reload()V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->refreshViews()V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 81
    .line 82
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 83
    .line 84
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p0
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPageContentReady(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageEventExtraFields:Ljava/util/Map;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x6

    .line 15
    invoke-interface {p0, p1}, Lcom/apple/android/music/viewmodel/c;->notifyEvent(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onRemoveItemFromPlaylistSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "event"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onRemoveOfflineAvailableFailedMLEvent(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isVisible()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->refreshFloatingElementsState()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onSVPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 6

    .line 1
    const-string v0, "svPlaylistSessionEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/medialibrary/playlist/events/f$a;->DUPLICATES_DIALOG:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 7
    .line 8
    iget-object v1, p1, Lcom/apple/android/medialibrary/playlist/events/f;->a:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 9
    .line 10
    if-ne v1, v0, :cond_2

    .line 11
    .line 12
    check-cast p1, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;

    .line 13
    .line 14
    iget v0, p1, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;->c:I

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    const v0, 0x7f14048e

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget v0, p1, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;->b:I

    .line 28
    .line 29
    if-ne v0, v1, :cond_1

    .line 30
    .line 31
    const v0, 0x7f14048d

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const v0, 0x7f14048c

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :goto_0
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    new-instance v1, Ljava/util/ArrayList;

    .line 50
    .line 51
    const/4 v2, 0x2

    .line 52
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 53
    .line 54
    .line 55
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 56
    .line 57
    const v3, 0x7f140283

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    new-instance v4, LGf/a;

    .line 65
    .line 66
    const/4 v5, 0x1

    .line 67
    invoke-direct {v4, p1, v5}, LGf/a;-><init>(Ljava/lang/Object;I)V

    .line 68
    .line 69
    .line 70
    invoke-direct {v2, v3, v4}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 77
    .line 78
    const v3, 0x7f140289

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    new-instance v4, Lcom/apple/android/music/common/c;

    .line 86
    .line 87
    invoke-direct {v4, p1, p0}, Lcom/apple/android/music/common/c;-><init>(Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 88
    .line 89
    .line 90
    invoke-direct {v2, v3, v4}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 91
    .line 92
    .line 93
    invoke-static {v1, v2}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    const/4 v2, 0x0

    .line 98
    iput-object v2, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 99
    .line 100
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 101
    .line 102
    iput-object v1, p1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 103
    .line 104
    const/4 v0, 0x0

    .line 105
    iput-boolean v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 106
    .line 107
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 108
    .line 109
    .line 110
    :cond_2
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->scrollStateHolder:Lcom/apple/android/music/common/views/l0;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    new-instance v0, Landroid/os/Bundle;

    .line 16
    .line 17
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/l0;->b(Landroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    const-string p0, "scroll_state_bundle"

    .line 24
    .line 25
    invoke-virtual {p1, p0, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSignInCancelled()V
    .locals 0

    .line 1
    return-void
.end method

.method public onSignInSuccessful()V
    .locals 0

    .line 1
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isMetricEnabled()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricImpressionLogger()LN8/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v0}, LN8/d;->f()Ljava/util/ArrayList;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    new-instance v1, Lcom/apple/android/music/figarometrics/events/ImpressionEvent;

    .line 30
    .line 31
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/figarometrics/events/ImpressionEvent;-><init>(LN8/q;Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0, v1}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    :goto_0
    return-void
.end method

.method public onStoreFrontUpdateEvent(Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSubscriptionStatusUpdateEvent(LI7/b;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSupportNavigateUp()V
    .locals 0

    .line 1
    return-void
.end method

.method public onTitleViewScrolled(IF)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->titleScrollCallback:Lcom/apple/android/music/common/I0$b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/common/I0$b;->onTitleViewScrolled(IF)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public onUndoRemoveFromLibraryEvent(Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;)V
    .locals 0

    .line 1
    const-string p0, "event"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/fragment/a;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesForNavigationFragment()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->isTopGradientVisible()Landroidx/lifecycle/H;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    new-instance v0, LF7/r;

    .line 25
    .line 26
    const/4 v1, 0x6

    .line 27
    invoke-direct {v0, p0, v1}, LF7/r;-><init>(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;

    .line 31
    .line 32
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->isBottomGradientVisible()Landroidx/lifecycle/H;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    new-instance v0, LO/g1;

    .line 51
    .line 52
    const/4 v1, 0x5

    .line 53
    invoke-direct {v0, p0, v1}, LO/g1;-><init>(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;

    .line 57
    .line 58
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerGradientsBaseColor()Landroidx/lifecycle/H;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    new-instance v0, LSa/L;

    .line 77
    .line 78
    const/4 v1, 0x4

    .line 79
    invoke-direct {v0, p0, v1}, LSa/L;-><init>(Ljava/lang/Object;I)V

    .line 80
    .line 81
    .line 82
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;

    .line 83
    .line 84
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerTopGradientOverlayColor()Landroidx/lifecycle/H;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    new-instance v0, LAa/a;

    .line 103
    .line 104
    const/4 v1, 0x7

    .line 105
    invoke-direct {v0, p0, v1}, LAa/a;-><init>(Ljava/lang/Object;I)V

    .line 106
    .line 107
    .line 108
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;

    .line 109
    .line 110
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    new-instance v0, LS/M0;

    .line 129
    .line 130
    const/4 v1, 0x7

    .line 131
    invoke-direct {v0, p0, v1}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 132
    .line 133
    .line 134
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;

    .line 135
    .line 136
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getFloatingElementColorScheme()Landroidx/lifecycle/H;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    new-instance v0, LO4/D;

    .line 155
    .line 156
    const/4 v1, 0x4

    .line 157
    invoke-direct {v0, p0, v1}, LO4/D;-><init>(Ljava/lang/Object;I)V

    .line 158
    .line 159
    .line 160
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;

    .line 161
    .line 162
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getSystemBarAppearance()Landroidx/lifecycle/H;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    new-instance v0, LU5/N;

    .line 181
    .line 182
    const/4 v1, 0x3

    .line 183
    invoke-direct {v0, p0, v1}, LU5/N;-><init>(Ljava/lang/Object;I)V

    .line 184
    .line 185
    .line 186
    new-instance p0, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;

    .line 187
    .line 188
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1, p2, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 192
    .line 193
    .line 194
    return-void
.end method

.method public final popFragmentsInAddToPlaylist(Landroid/content/Context;I)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    :goto_0
    if-ge p1, p2, :cond_0

    .line 3
    .line 4
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LO4/w;->f()Z

    .line 9
    .line 10
    .line 11
    add-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void
.end method

.method public final popUntilAddMusicFragment()V
    .locals 2

    .line 1
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f0a0057

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, v0, v1}, LO4/w;->g(IZ)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public postAndNotifyActivityAttributeChange(ILjava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "payload"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->shouldNotify()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/viewmodel/c;->setAndPostAttributeChange(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method public final pushPlayActivityFeatureName(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const-string p1, "playActivityFeatureName"

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public refreshViews()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->adapterAllowsExternalRefresh()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public reloadFromFavoriteUpdateEvent(Lcom/apple/android/music/common/v0;)V
    .locals 0

    .line 1
    const-string p0, "newFavoriteStateItem"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public reloadViews()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->adapterAllowsExternalRefresh()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public scrollToTop()V
    .locals 0

    .line 1
    return-void
.end method

.method public final setActivityLevelAttributesReaderInterface(Lcom/apple/android/music/viewmodel/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setAddMusicMode(Z)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/16 v0, 0x45

    .line 6
    .line 7
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setAndNotifyActivityAttributeChange(ILjava/lang/Object;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->shouldNotify()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/viewmodel/c;->setAndNotifyAttributeChange(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    :goto_0
    return-void
.end method

.method public final setDisplayOfflineBanner(Z)V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/common/e;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/common/e;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Z)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroidx/lifecycle/C;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/common/e;->invoke()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$setDisplayOfflineBanner$1;

    .line 27
    .line 28
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment$setDisplayOfflineBanner$1;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Loi/a;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, p0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final setDownloadedMusicMode(Z)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/16 v0, 0x46

    .line 6
    .line 7
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setEditSessionBannerText()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, LJ9/a;->z()LK9/i;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LK9/i;->a()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v0, v1

    .line 28
    :goto_0
    const/16 v2, 0x2e

    .line 29
    .line 30
    invoke-virtual {p0, v2, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setAndNotifyActivityAttributeChange(ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-interface {v0}, LJ9/a;->z()LK9/i;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, LK9/i;->a()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    :cond_1
    invoke-virtual {p0, v2, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->writeAttribute(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method public setIsShowLibrarySectionEditMode(Z)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/16 v0, 0x47

    .line 6
    .line 7
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setObserveChangesFromPlayer(Lcom/apple/android/music/viewmodel/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromPlayer:Lcom/apple/android/music/viewmodel/d;

    .line 2
    .line 3
    return-void
.end method

.method public final setPageEventExtraFields(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageEventExtraFields:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public setPageReadyForMetric(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->isPageReadyForMetric:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setPageUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPlayActivityFeatureName(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    const-string p0, "featureName"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setPlayerLevelAttributesReaderInterface(Lcom/apple/android/music/viewmodel/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setShowOfflineBanner(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->showOfflineBanner:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setTitleScrollCallback(Lcom/apple/android/music/common/I0$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->titleScrollCallback:Lcom/apple/android/music/common/I0$b;

    .line 2
    .line 3
    return-void
.end method

.method public final setToolbarCollapseViewVisible(Z)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x1c

    .line 6
    .line 7
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setAndNotifyActivityAttributeChange(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, v1, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->writeAttribute(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final shouldAllowPreviewPlayForItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, Lgc/d;->i(Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    return v0

    .line 32
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    invoke-static {}, Lja/U;->c()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_3

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_2

    .line 61
    .line 62
    sget-object p1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 63
    .line 64
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 65
    .line 66
    invoke-virtual {p1, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance v1, Lcom/apple/android/music/common/BaseActivityFragment$y;

    .line 71
    .line 72
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/BaseActivityFragment$y;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 73
    .line 74
    .line 75
    new-instance v2, Lcom/apple/android/music/common/BaseActivityFragment$z;

    .line 76
    .line 77
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment$z;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 78
    .line 79
    .line 80
    new-instance v3, Lcom/apple/android/music/common/BaseActivityFragment$A;

    .line 81
    .line 82
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/BaseActivityFragment$A;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;)V

    .line 83
    .line 84
    .line 85
    invoke-static {p0, p1, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-static {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->shouldAllowPreviewPlayForItem$lambda$18(Lai/k;)Lcom/apple/android/music/common/ActivityViewModel;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 94
    .line 95
    const/16 v1, 0xe

    .line 96
    .line 97
    invoke-virtual {p0, v1, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->notifyEvent(ILjava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :cond_2
    :goto_0
    return v0

    .line 101
    :cond_3
    const/4 p0, 0x1

    .line 102
    return p0
.end method

.method public shouldNotify()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v0, v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    return v1

    .line 18
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    instance-of v2, v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    move-object v0, v3

    .line 31
    :goto_0
    if-eqz v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Z0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_1

    .line 38
    :cond_3
    move-object v0, v3

    .line 39
    :goto_1
    if-eq v0, p0, :cond_6

    .line 40
    .line 41
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    instance-of v2, v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 46
    .line 47
    if-eqz v2, :cond_4

    .line 48
    .line 49
    check-cast v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_4
    move-object v0, v3

    .line 53
    :goto_2
    if-eqz v0, :cond_5

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    :cond_5
    if-eq v3, p0, :cond_6

    .line 60
    .line 61
    return v1

    .line 62
    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    const/4 v0, 0x1

    .line 67
    if-eqz p0, :cond_7

    .line 68
    .line 69
    invoke-static {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-ne p0, v0, :cond_7

    .line 74
    .line 75
    return v1

    .line 76
    :cond_7
    return v0
.end method

.method public showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x11

    .line 6
    .line 7
    invoke-interface {p0, v0, p1}, Lcom/apple/android/music/viewmodel/c;->notifyEvent(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final showContextualUpsell(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "contextualUpsell"

    .line 7
    .line 8
    iput-object v1, v0, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;->a:Ljava/lang/String;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-object v1, v0, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;->b:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v1, v0, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;->c:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 16
    .line 17
    const/16 p1, 0xf

    .line 18
    .line 19
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final showUpsell()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 2
    .line 3
    const-string v1, "subscribe"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const/16 v1, 0xf

    .line 10
    .line 11
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final startActivityOrFragment(Landroid/content/Intent;I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lkc/b;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput p2, v0, Lkc/b;->a:I

    .line 11
    .line 12
    iput-object p1, v0, Lkc/b;->b:Landroid/content/Intent;

    .line 13
    .line 14
    const/16 p1, 0x34

    .line 15
    .line 16
    invoke-interface {p0, p1, v0}, Lcom/apple/android/music/viewmodel/c;->notifyEvent(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public updateItemAt(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    instance-of p0, p2, LM9/t;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    check-cast p2, LM9/t;

    .line 9
    .line 10
    iget-object p0, p2, LM9/t;->a:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getProfileImage()Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public updateLikedState(Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "event"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updatePlaybackState(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public updatePlaybackTrack(Ljava/lang/String;J)V
    .locals 0

    .line 1
    return-void
.end method

.method public useWidescreenLayout()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f050015

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public v0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final writeAttribute(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->fragmentAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/viewmodel/b;->setAttributeValue(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
