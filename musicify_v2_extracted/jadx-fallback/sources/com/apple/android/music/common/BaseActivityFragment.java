package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0088\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000 ô\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002õ\u0002B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\bJ\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\u0019H\u0004¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H\u0014¢\u0006\u0004\b!\u0010\bJ#\u0010$\u001a\u00020\u00112\b\b\u0001\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0004¢\u0006\u0004\b$\u0010%J5\u0010)\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010&*\u0004\u0018\u00010\u00032\b\b\u0001\u0010\"\u001a\u00020\f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000'H\u0004¢\u0006\u0004\b)\u0010*J=\u0010)\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010&2\b\b\u0001\u0010\"\u001a\u00020\f2\u0010\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010'2\b\u0010+\u001a\u0004\u0018\u00018\u0000H\u0004¢\u0006\u0004\b)\u0010,J-\u00101\u001a\u0004\u0018\u00010\u00142\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0011H\u0016¢\u0006\u0004\b3\u0010\bJ\u000f\u00104\u001a\u00020\u0011H\u0016¢\u0006\u0004\b4\u0010\bJ\u000f\u00105\u001a\u00020\u0011H\u0015¢\u0006\u0004\b5\u0010\bJ\u000f\u00106\u001a\u00020\u0019H\u0016¢\u0006\u0004\b6\u0010 J\u000f\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b7\u0010\bJ\u0017\u0010:\u001a\u00020\u00112\u0006\u00109\u001a\u000208H\u0014¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0011H\u0016¢\u0006\u0004\b<\u0010\bJ\u0017\u0010?\u001a\u00020\u00112\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00112\u0006\u0010B\u001a\u00020AH\u0014¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00112\u0006\u0010B\u001a\u00020EH\u0014¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00112\u0006\u0010B\u001a\u00020HH\u0014¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00112\u0006\u0010>\u001a\u00020KH\u0014¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u00112\u0006\u0010>\u001a\u00020NH\u0014¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\u00112\u0006\u0010>\u001a\u00020QH\u0014¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u00112\u0006\u0010>\u001a\u00020TH\u0014¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020\u00112\u0006\u0010>\u001a\u00020WH\u0014¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0011H\u0014¢\u0006\u0004\bZ\u0010\bJ\u000f\u0010[\u001a\u00020\u0011H\u0014¢\u0006\u0004\b[\u0010\bJ\u000f\u0010\\\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\\\u0010\bJ\u0017\u0010_\u001a\u00020\u00112\u0006\u0010^\u001a\u00020]H\u0014¢\u0006\u0004\b_\u0010`J!\u0010b\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0003H\u0014¢\u0006\u0004\bb\u0010%J#\u0010c\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\bc\u0010%J\u0017\u0010d\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f¢\u0006\u0004\bd\u0010eJ#\u0010d\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0004¢\u0006\u0004\bd\u0010%J\u0019\u0010f\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\fH\u0004¢\u0006\u0004\bf\u0010eJ#\u0010g\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0004¢\u0006\u0004\bg\u0010%J\u000f\u0010h\u001a\u00020\u0019H\u0014¢\u0006\u0004\bh\u0010 J\u0017\u0010k\u001a\u00020\u00112\u0006\u0010j\u001a\u00020iH\u0007¢\u0006\u0004\bk\u0010lJ\u0015\u0010n\u001a\u00020\u00112\u0006\u0010m\u001a\u00020\u0019¢\u0006\u0004\bn\u0010\u001cJ\u0017\u0010p\u001a\u00020\u00112\b\u0010m\u001a\u0004\u0018\u00010o¢\u0006\u0004\bp\u0010qJ\u0011\u0010r\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u00020\u00112\b\u0010t\u001a\u0004\u0018\u00010i¢\u0006\u0004\bu\u0010lJ\r\u0010v\u001a\u00020\u0019¢\u0006\u0004\bv\u0010 J\u000f\u0010x\u001a\u0004\u0018\u00010w¢\u0006\u0004\bx\u0010yJ\u000f\u0010z\u001a\u00020\u0011H\u0016¢\u0006\u0004\bz\u0010\bJ\u000f\u0010{\u001a\u00020\u0011H\u0016¢\u0006\u0004\b{\u0010\bJ\u000f\u0010|\u001a\u00020\u0011H\u0016¢\u0006\u0004\b|\u0010\bJ\u001a\u0010\u007f\u001a\u00020\u00112\b\u0010~\u001a\u0004\u0018\u00010}H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001b\u0010\u0081\u0001\u001a\u00020\u00112\b\u0010t\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0081\u0001\u0010lJ\u0013\u0010\u0082\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0082\u0001\u0010sJ\u0013\u0010\u0083\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0083\u0001\u0010sJ\u0013\u0010\u0084\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0084\u0001\u0010sJ\u0013\u0010\u0085\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0085\u0001\u0010sJ\u0013\u0010\u0086\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0086\u0001\u0010sJ4\u0010\u0089\u0001\u001a$\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0087\u0001j\u0011\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0088\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008b\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u008b\u0001\u0010sJ\u0013\u0010\u008c\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u008c\u0001\u0010sJ\u0013\u0010\u008d\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u008d\u0001\u0010sJ\u0011\u0010\u008e\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u008e\u0001\u0010 J\u001a\u0010\u0090\u0001\u001a\u00020\u00112\u0007\u0010\u008f\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u0090\u0001\u0010\u001cJ\u0015\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0011\u0010\u0094\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u0094\u0001\u0010 J\u0011\u0010\u0095\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u0095\u0001\u0010 J\u0013\u0010\u0096\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0096\u0001\u0010sJ\u001a\u0010\u0098\u0001\u001a\u00020\u00112\u0007\u0010\u0097\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u0098\u0001\u0010\u001cJ\u001a\u0010\u009a\u0001\u001a\u00020\u00112\u0007\u0010\u0099\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u009a\u0001\u0010\u001cJ2\u0010\u009a\u0001\u001a\u00020\u00112\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u00012\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u0099\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0006\b\u009a\u0001\u0010\u009e\u0001J%\u0010¢\u0001\u001a\u00020\u00112\b\u0010 \u0001\u001a\u00030\u009f\u00012\u0007\u0010.\u001a\u00030¡\u0001H\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0011\u0010¤\u0001\u001a\u00020\fH\u0014¢\u0006\u0005\b¤\u0001\u0010\u000eJ\u0011\u0010¥\u0001\u001a\u00020\u0011H\u0004¢\u0006\u0005\b¥\u0001\u0010\bJ\u001e\u0010¨\u0001\u001a\u00020\u00112\n\u0010§\u0001\u001a\u0005\u0018\u00010¦\u0001H\u0004¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0011\u0010ª\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\bª\u0001\u0010\bJ\u0011\u0010«\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b«\u0001\u0010\bJ\u001b\u0010\u00ad\u0001\u001a\u00020\u00112\u0007\u0010>\u001a\u00030¬\u0001H\u0014¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001c\u0010±\u0001\u001a\u00020\u00112\b\u0010°\u0001\u001a\u00030¯\u0001H\u0014¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001d\u0010´\u0001\u001a\u00020\u00112\t\u0010B\u001a\u0005\u0018\u00010³\u0001H\u0014¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u001b\u0010¶\u0001\u001a\u00020\u00112\b\u0010j\u001a\u0004\u0018\u00010iH\u0007¢\u0006\u0005\b¶\u0001\u0010lJ\u0011\u0010·\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b·\u0001\u0010\bJ\u000f\u0010¸\u0001\u001a\u00020\u0011¢\u0006\u0005\b¸\u0001\u0010\bJ\u0015\u0010º\u0001\u001a\u0005\u0018\u00010¹\u0001H\u0016¢\u0006\u0006\bº\u0001\u0010»\u0001J\u0014\u0010¼\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0006\b¼\u0001\u0010½\u0001J&\u0010À\u0001\u001a\u00020\u00112\t\b\u0001\u0010¾\u0001\u001a\u00020\f2\u0007\u0010¿\u0001\u001a\u00020]H\u0016¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u001a\u0010Ä\u0001\u001a\n\u0012\u0005\u0012\u00030Ã\u00010Â\u0001H\u0016¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u001b\u0010Æ\u0001\u001a\u00020\u00112\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0005¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J'\u0010Ë\u0001\u001a\u00020\u00112\u0007\u0010È\u0001\u001a\u00020\f2\n\u0010Ê\u0001\u001a\u0005\u0018\u00010É\u0001H\u0016¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u0011\u0010Í\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0005\bÍ\u0001\u0010 J\u001e\u0010Ð\u0001\u001a\u00020\u00112\n\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u0001H\u0014¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J\u0011\u0010Ò\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\bÒ\u0001\u0010\bJ\u0011\u0010Ó\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\bÓ\u0001\u0010 J&\u0010Ö\u0001\u001a\u00020\u00112\t\u0010Ô\u0001\u001a\u0004\u0018\u00010}2\u0007\u0010Õ\u0001\u001a\u00020\fH\u0004¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\u0011\u0010Ø\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0005\bØ\u0001\u0010 J\u0018\u0010Ú\u0001\u001a\u00020\u00112\u0007\u0010Ù\u0001\u001a\u00020\u0019¢\u0006\u0005\bÚ\u0001\u0010\u001cJ\u0011\u0010Û\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0005\bÛ\u0001\u0010 J\u001a\u0010Ý\u0001\u001a\u00020\u00112\u0007\u0010Ü\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0005\bÝ\u0001\u0010\u001cJ\u0015\u0010ß\u0001\u001a\u0005\u0018\u00010Þ\u0001H\u0016¢\u0006\u0006\bß\u0001\u0010à\u0001J\u0011\u0010á\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\bá\u0001\u0010 J\u001a\u0010ã\u0001\u001a\u00020\u00112\u0007\u0010â\u0001\u001a\u00020\u0019H\u0004¢\u0006\u0005\bã\u0001\u0010\u001cJ\u0013\u0010å\u0001\u001a\u00030ä\u0001H\u0014¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u000f\u0010ç\u0001\u001a\u00020\u0011¢\u0006\u0005\bç\u0001\u0010\bJ\u0018\u0010é\u0001\u001a\u00020\u00112\u0007\u0010è\u0001\u001a\u00020\u0019¢\u0006\u0005\bé\u0001\u0010\u001cJ\u0011\u0010ê\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\bê\u0001\u0010 J\u001c\u0010ë\u0001\u001a\u00020\u00192\b\u0010t\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u001a\u0010î\u0001\u001a\u00020\u00112\u0007\u0010í\u0001\u001a\u00020\fH\u0014¢\u0006\u0005\bî\u0001\u0010eJ&\u0010ñ\u0001\u001a\u00020\u00112\t\u0010ï\u0001\u001a\u0004\u0018\u00010i2\u0007\u0010ð\u0001\u001a\u00020wH\u0014¢\u0006\u0006\bñ\u0001\u0010ò\u0001J\u001d\u0010ô\u0001\u001a\u00020\u00112\t\u0010>\u001a\u0005\u0018\u00010ó\u0001H\u0016¢\u0006\u0006\bô\u0001\u0010õ\u0001J\u001b\u0010÷\u0001\u001a\u00020\u00112\u0007\u0010B\u001a\u00030ö\u0001H\u0014¢\u0006\u0006\b÷\u0001\u0010ø\u0001J\u0011\u0010ù\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\bù\u0001\u0010\bJ\u001c\u0010ü\u0001\u001a\u00020\u00112\b\u0010û\u0001\u001a\u00030ú\u0001H\u0016¢\u0006\u0006\bü\u0001\u0010ý\u0001J'\u0010\u0081\u0002\u001a\u00020\u00112\n\u0010ÿ\u0001\u001a\u0005\u0018\u00010þ\u00012\u0007\u0010\u0080\u0002\u001a\u00020\fH\u0004¢\u0006\u0006\b\u0081\u0002\u0010\u0082\u0002J\u0011\u0010\u0083\u0002\u001a\u00020\u0011H\u0004¢\u0006\u0005\b\u0083\u0002\u0010\bJD\u0010\u008a\u0002\u001a\u00020\u00112\n\u0010\u0085\u0002\u001a\u0005\u0018\u00010\u0084\u00022\t\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u00142\u000b\b\u0002\u0010\u0087\u0002\u001a\u0004\u0018\u00010\u00142\f\b\u0002\u0010\u0089\u0002\u001a\u0005\u0018\u00010\u0088\u0002H\u0005¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002J\u001e\u0010\u008c\u0002\u001a\u00020\u00192\n\u0010Ê\u0001\u001a\u0005\u0018\u00010¦\u0001H\u0004¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002J\u0011\u0010\u008e\u0002\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u008e\u0002\u0010\bJ\u0011\u0010\u008f\u0002\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u008f\u0002\u0010\bJ\u0011\u0010\u0090\u0002\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0090\u0002\u0010\bJ\u0011\u0010\u0091\u0002\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0091\u0002\u0010\bJ\u001b\u0010\u0092\u0002\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0005\b\u0092\u0002\u0010;J\u0015\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u0093\u0002H\u0002¢\u0006\u0006\b\u0094\u0002\u0010\u0095\u0002R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\n\u0010\u0096\u0002R\u001c\u0010\u0098\u0002\u001a\u0005\u0018\u00010\u0097\u00028\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R,\u0010\u009a\u0002\u001a\u0005\u0018\u00010\u0097\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009a\u0002\u0010\u0099\u0002\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002\"\u0006\b\u009d\u0002\u0010\u009e\u0002R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010 \u0002R\u001c\u0010¡\u0002\u001a\u0005\u0018\u00010\u009f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010 \u0002R,\u0010¢\u0002\u001a\u0005\u0018\u00010\u009b\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¢\u0002\u0010£\u0002\u001a\u0006\b¤\u0002\u0010¥\u0002\"\u0006\b¦\u0002\u0010§\u0002R,\u0010¨\u0002\u001a\u0005\u0018\u00010\u009b\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¨\u0002\u0010£\u0002\u001a\u0006\b©\u0002\u0010¥\u0002\"\u0006\bª\u0002\u0010§\u0002R\u0019\u0010«\u0002\u001a\u00020\u00198\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\b«\u0002\u0010¬\u0002R!\u0010²\u0002\u001a\u00030\u00ad\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b®\u0002\u0010¯\u0002\u001a\u0006\b°\u0002\u0010±\u0002R!\u0010·\u0002\u001a\u00030³\u00028DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b´\u0002\u0010¯\u0002\u001a\u0006\bµ\u0002\u0010¶\u0002R!\u0010¼\u0002\u001a\u00030¸\u00028DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b¹\u0002\u0010¯\u0002\u001a\u0006\bº\u0002\u0010»\u0002R\u0019\u0010t\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bt\u0010½\u0002R\u0018\u0010¾\u0002\u001a\u00030\u0091\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0002R\u001b\u0010À\u0002\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0002\u0010½\u0002R\u0019\u0010\u008e\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010¬\u0002R'\u0010Á\u0002\u001a\u00020\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\bÁ\u0002\u0010¬\u0002\u001a\u0005\bÂ\u0002\u0010 \"\u0005\bÃ\u0002\u0010\u001cR\u001b\u0010Ä\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010Å\u0002R\u001b\u0010Æ\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0002\u0010Å\u0002R\u001b\u0010Ç\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0002\u0010Å\u0002R%\u0010Ê\u0002\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010É\u0002\u0018\u00010È\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010Ë\u0002R\u001c\u0010Í\u0002\u001a\u0005\u0018\u00010Ì\u00028\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\bÍ\u0002\u0010Î\u0002R\u001c\u0010Ð\u0002\u001a\u0005\u0018\u00010Ï\u00028\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\bÐ\u0002\u0010Ñ\u0002R\u0019\u0010Ò\u0002\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\bÒ\u0002\u0010Ó\u0002R\u0019\u0010Ô\u0002\u001a\u00020\f8\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\bÔ\u0002\u0010Ó\u0002R0\u0010×\u0002\u001a\u0005\u0018\u00010Õ\u00022\n\u0010Ö\u0002\u001a\u0005\u0018\u00010Õ\u00028\u0004@BX\u0084\u000e¢\u0006\u0010\n\u0006\b×\u0002\u0010Ø\u0002\u001a\u0006\bÙ\u0002\u0010Ú\u0002R\u001b\u0010Û\u0002\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\bÛ\u0002\u0010Ü\u0002R8\u0010Þ\u0002\u001a\u0011\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u0003\u0018\u00010Ý\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÞ\u0002\u0010ß\u0002\u001a\u0006\bà\u0002\u0010á\u0002\"\u0006\bâ\u0002\u0010ã\u0002R\u001c\u0010å\u0002\u001a\u0005\u0018\u00010ä\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0002\u0010æ\u0002R\u0015\u0010è\u0002\u001a\u0004\u0018\u00010i8F¢\u0006\u0007\u001a\u0005\bç\u0002\u0010sR\u0013\u0010ê\u0002\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\bé\u0002\u0010\u000eR\u0016\u0010ì\u0002\u001a\u00020\u00198DX\u0084\u0004¢\u0006\u0007\u001a\u0005\bë\u0002\u0010 R\u001e\u0010ð\u0002\u001a\t\u0012\u0002\b\u0003\u0018\u00010í\u00028DX\u0084\u0004¢\u0006\b\u001a\u0006\bî\u0002\u0010ï\u0002R\u0017\u0010ó\u0002\u001a\u00020o8BX\u0082\u0004¢\u0006\b\u001a\u0006\bñ\u0002\u0010ò\u0002¨\u0006û\u0002²\u0006\u000e\u0010÷\u0002\u001a\u00030ö\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010ù\u0002\u001a\u00030ø\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010÷\u0002\u001a\u00030ö\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010÷\u0002\u001a\u00030ö\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010²\u0002\u001a\u00030ú\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010²\u0002\u001a\u00030\u00ad\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010ù\u0002\u001a\u00030ø\u00028\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/common/fragment/a;", "LN8/q;", "", "Lh8/b;", "Lcom/apple/android/music/common/I0$b;", "Lcom/apple/android/music/common/P0;", "<init>", "()V", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "()Lcom/apple/android/music/viewmodel/c;", "", "getEditPlaylistSessionTrackCount", "()I", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "hidden", "onHiddenChanged", "(Z)V", "outState", "onSaveInstanceState", "isCurrentNavigationDestination", "()Z", "initViewModels", "attributeCode", "payload", "writeAttribute", "(ILjava/lang/Object;)V", "T", "Ljava/lang/Class;", "expectedValue", "getAttribute", "(ILjava/lang/Class;)Ljava/lang/Object;", "defaultValue", "(ILjava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "onDestroy", "observeChangesForNavigationFragment", "isProcessEditPlEvents", "onNetworkConnectionStateChangeEvent", "Lcom/apple/android/medialibrary/playlist/events/f;", "svPlaylistSessionEvent", "onSVPlaylistSessionEvent", "(Lcom/apple/android/medialibrary/playlist/events/f;)V", "onStop", "Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;", "e", "onRemoveOfflineAvailableFailedMLEvent", "(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;", "event", "onUndoRemoveFromLibraryEvent", "(Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;", "onRemoveItemFromPlaylistSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;", "onAddToLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;", "onSetOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V", "autoPlayContent", "onBottomSheetExpanded", "onBottomSheetCollapsed", "", "slideOffset", "onBottomSheetSlide", "(F)V", "code", "postAndNotifyActivityAttributeChange", "setAndNotifyActivityAttributeChange", "notifyActivityOfEvent", "(I)V", "notifyStickyEvent", "notifyActivityStickyEvent", "shouldNotify", "", "featureName", "setPlayActivityFeatureName", "(Ljava/lang/String;)V", "isToolbarCollapseViewVisible", "setToolbarCollapseViewVisible", "Lkc/a;", "initializeToolbarCollapseViewVisible", "(Lkc/a;)V", "getPageUrl", "()Ljava/lang/String;", "pageUrl", "setPageUrl", "isAutoPlay", "", "getCurrentPlaybackPersistentId", "()Ljava/lang/Long;", "scrollToTop", "onSignInSuccessful", "onSignInCancelled", "Landroid/content/Intent;", "newIntent", "onNewIntent", "(Landroid/content/Intent;)V", "onPageContentReady", "getMetricPageId", "getMetricPage", "getMetricPageUrl", "getMetricPageContext", "getMetricPageType", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getMetricPageDetails", "()Ljava/util/HashMap;", "getOpenUrl", "getRefApp", "getRefUrl", "isPageReadyForMetric", "isReady", "setPageReadyForMetric", "LN8/d;", "getMetricImpressionLogger", "()LN8/d;", "isMetricEnabled", "isMetricImpressionEnabled", "getMetricPageSearchTerm", "isHidden", "onFragmentHidden", "isHiddenStateChange", "onFragmentChange", "Lcom/apple/android/music/viewmodel/a;", "fragmentAttributesReaderWriterInterface", "callback", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/common/I0$b;Z)V", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "getOptionsMenuLayout", "showUpsell", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "showContextualUpsell", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "refreshViews", "reloadViews", "LI7/b;", "onSubscriptionStatusUpdateEvent", "(LI7/b;)V", "LJ4/x;", "mediaBrowser", "onBrowserConnected", "(LJ4/x;)V", "Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;", "onStoreFrontUpdateEvent", "(Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;)V", "pushPlayActivityFeatureName", "invalidateOptionsMenu", "invalidateSocialProfile", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "getCallback", "()Lcom/apple/android/music/common/I0$b;", "targetViewId", "percentage", "onTitleViewScrolled", "(IF)V", "", "Lh8/a;", "getTitleScrollListenerViewBundles", "()Ljava/util/List;", "setTitleScrollCallback", "(Lcom/apple/android/music/common/I0$b;)V", "position", "Lcom/apple/android/music/model/CollectionItemView;", "item", "updateItemAt", "(ILcom/apple/android/music/model/CollectionItemView;)V", "adapterAllowsExternalRefresh", "Lcom/apple/android/music/commerce/fragments/b$c;", "builder", "showCommonDialog", "(Lcom/apple/android/music/commerce/fragments/b$c;)V", "onSupportNavigateUp", "onBackPressed", "intent", "resultCode", "startActivityOrFragment", "(Landroid/content/Intent;I)V", "isAddMusicMode", "isPlaylistAddToMusicMode", "setAddMusicMode", "isAddMusicToPlaylistMode", "editMode", "setIsShowLibrarySectionEditMode", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "isDownloadedMusicMode", "downloadedMusicMode", "setDownloadedMusicMode", "Lcom/apple/android/music/library/model/LibraryState;", "getCurrentLibraryState", "()Lcom/apple/android/music/library/model/LibraryState;", "setEditSessionBannerText", "offlineBannerDisplay", "setDisplayOfflineBanner", "useWidescreenLayout", "logPageEvent", "(Ljava/lang/String;)Z", "newPlaybackState", "updatePlaybackState", "storeId", "persistentId", "updatePlaybackTrack", "(Ljava/lang/String;J)V", "Lcom/apple/android/music/player/bookkeeper/BookKeeperUpdateEvent;", "onBookKeeperUpdateEvent", "(Lcom/apple/android/music/player/bookkeeper/BookKeeperUpdateEvent;)V", "Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;", "updateLikedState", "(Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;)V", "dismissKeyboard", "Lcom/apple/android/music/common/v0;", "newFavoriteStateItem", "reloadFromFavoriteUpdateEvent", "(Lcom/apple/android/music/common/v0;)V", "Landroid/content/Context;", "context", "count", "popFragmentsInAddToPlaylist", "(Landroid/content/Context;I)V", "popUntilAddMusicFragment", "LBf/n;", "tooltipShape", "tooltipRootView", "anchorView", "Lm1/A;", "anchorCoordinates", "configureTooltipPointer", "(LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;)V", "shouldAllowPreviewPlayForItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "parseInitialBundleArguments", "refreshFloatingElementsState", "registerFavoriteUpdateListener", "startListeningAppEvents", "handleEditSessionEvent", "Lcom/apple/android/music/common/z;", "findContainingBottomTab", "()Lcom/apple/android/music/common/z;", "Lcom/apple/android/music/viewmodel/c;", "Lcom/apple/android/music/viewmodel/d;", "observeChangesFromActivity", "Lcom/apple/android/music/viewmodel/d;", "observeChangesFromPlayer", "getObserveChangesFromPlayer", "()Lcom/apple/android/music/viewmodel/d;", "setObserveChangesFromPlayer", "(Lcom/apple/android/music/viewmodel/d;)V", "Lcom/apple/android/music/viewmodel/b;", "Lcom/apple/android/music/viewmodel/b;", "parentFragmentAttributesReaderWriterInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/viewmodel/a;", "getPlayerLevelAttributesReaderInterface", "()Lcom/apple/android/music/viewmodel/a;", "setPlayerLevelAttributesReaderInterface", "(Lcom/apple/android/music/viewmodel/a;)V", "activityLevelAttributesReaderInterface", "getActivityLevelAttributesReaderInterface", "setActivityLevelAttributesReaderInterface", "areMusicVideosAllowed", "Z", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel$delegate", "Lai/k;", "getLibraryViewModel", "()Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel$delegate", "getMainViewModel", "()Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel$delegate", "getFloatingElementsViewModel", "()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel", "Ljava/lang/String;", "impressionLogger", "LN8/d;", "openUrl", "showOfflineBanner", "getShowOfflineBanner", "setShowOfflineBanner", "mPlayerExpandedSubscriber", "Ljava/lang/Object;", "mPlayerCollapsedSubscriber", "mPlayerSlideSubscriber", "Landroidx/lifecycle/K;", "Ljava/lang/Runnable;", "playOnLaunchObserver", "Landroidx/lifecycle/K;", "Lcom/apple/android/music/utils/J0;", "storeHelper", "Lcom/apple/android/music/utils/J0;", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "metricsPageRenderEvent", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "editPlaylistSessionTrackCount", "I", "numOfFragmentsToPop", "Lcom/apple/android/music/common/views/l0;", "value", "scrollStateHolder", "Lcom/apple/android/music/common/views/l0;", "getScrollStateHolder", "()Lcom/apple/android/music/common/views/l0;", "titleScrollCallback", "Lcom/apple/android/music/common/I0$b;", "", "pageEventExtraFields", "Ljava/util/Map;", "getPageEventExtraFields", "()Ljava/util/Map;", "setPageEventExtraFields", "(Ljava/util/Map;)V", "LNj/r0;", "notificationCenterJob", "LNj/r0;", "getCurrentPlaybackId", "currentPlaybackId", "getCurrentPlaybackState", "currentPlaybackState", "getOfflineBannerVisible", "offlineBannerVisible", "Landroidx/recyclerview/widget/RecyclerView$f;", "getAdapter", "()Landroidx/recyclerview/widget/RecyclerView$f;", "adapter", "getDefaultConfigCollapsingToolbarPayload", "()Lkc/a;", "defaultConfigCollapsingToolbarPayload", "Companion", "a", "Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;", "playerViewModel", "Lcom/apple/android/music/common/ActivityViewModel;", "activityViewModel", "Lcom/apple/android/music/library/model/LibraryViewModel;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseActivityFragment extends com.apple.android.music.common.fragment.C3464a implements N8.q, p160h8.b, com.apple.android.music.common.I0.b, com.apple.android.music.common.P0 {
    public static final int $stable = 8;
    public static final com.apple.android.music.common.BaseActivityFragment.C3392a Companion = null;
    private static java.util.List<p160h8.a> DEFAULT_TITLE_SCROLL_LIST = null;
    private static final java.lang.String TAG = "BaseActivityFragment";
    private com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface;
    protected boolean areMusicVideosAllowed;
    public int editPlaylistSessionTrackCount;
    private final p020ai.k floatingElementsViewModel$delegate;
    private com.apple.android.music.viewmodel.b fragmentAttributesReaderWriterInterface;
    public final N8.d impressionLogger;
    private boolean isPageReadyForMetric;
    private final p020ai.k libraryViewModel$delegate;
    private java.lang.Object mPlayerCollapsedSubscriber;
    private java.lang.Object mPlayerExpandedSubscriber;
    private java.lang.Object mPlayerSlideSubscriber;
    private final p020ai.k mainViewModel$delegate;
    protected com.apple.android.music.figarometrics.events.PageRenderEvent metricsPageRenderEvent;
    private Nj.InterfaceC1721r0 notificationCenterJob;
    private com.apple.android.music.viewmodel.c notifyActivityOfChanges;
    protected int numOfFragmentsToPop;
    protected com.apple.android.music.viewmodel.d observeChangesFromActivity;
    private com.apple.android.music.viewmodel.d observeChangesFromPlayer;
    private java.lang.String openUrl;
    private java.util.Map<java.lang.String, ? extends java.lang.Object> pageEventExtraFields;
    public java.lang.String pageUrl;
    private com.apple.android.music.viewmodel.b parentFragmentAttributesReaderWriterInterface;
    private androidx.lifecycle.K<java.lang.Runnable> playOnLaunchObserver;
    private com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface;
    private com.apple.android.music.common.views.C3551l0 scrollStateHolder;
    private boolean showOfflineBanner;
    protected com.apple.android.music.utils.J0 storeHelper;
    protected com.apple.android.music.common.I0.b titleScrollCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40343a;

        public A(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40343a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.BaseActivityFragment r1 = r1.f40343a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40344a;

        public B(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40344a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40344a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40345a;

        public C(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40345a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40345a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40346a;

        public D(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40346a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.BaseActivityFragment r1 = r1.f40346a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40347a;

        public E(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40347a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40347a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class F extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40348a;

        public F(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40348a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40348a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class G extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40349a;

        public G(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40349a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.BaseActivityFragment r1 = r1.f40349a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class H extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40350a;

        public H(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40350a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40350a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class I extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment.H f40351a;

        public I(com.apple.android.music.common.BaseActivityFragment.H r1) {
                r0 = this;
                r0.f40351a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment$H r0 = r0.f40351a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class J extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40352a;

        public J(p020ai.k r1) {
                r0 = this;
                r0.f40352a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f40352a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class K extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40353a;

        public K(p020ai.k r1) {
                r0 = this;
                r0.f40353a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f40353a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class L extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40355b;

        public L(com.apple.android.music.common.BaseActivityFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f40354a = r1
                r0.f40355b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f40355b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.common.BaseActivityFragment r2 = r2.f40354a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.BaseActivityFragment$startListeningAppEvents$1", f = "BaseActivityFragment.kt", l = {570}, m = "invokeSuspend")
    public static final class M extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f40357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40358c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Nj.G f40359a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40360b;

            public a(Nj.G r1, com.apple.android.music.common.BaseActivityFragment r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f40359a = r1
                    r0.f40360b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    P9.d r2 = (P9.d) r2
                    com.apple.android.music.common.BaseActivityFragment.access$getTAG$cp()
                    int r3 = r2.f15330a
                    Nj.G r3 = r1.f40359a
                    Nj.H.g(r3)
                    com.apple.android.music.common.BaseActivityFragment r1 = r1.f40360b
                    r1.isHidden()
                    r1.isDetached()
                    boolean r3 = r1.isHidden()
                    if (r3 != 0) goto Lc0
                    boolean r3 = com.apple.android.music.common.BaseActivityFragment.access$isFragmentFinishing(r1)
                    if (r3 == 0) goto L22
                    goto Lc0
                L22:
                    com.apple.android.music.common.BaseActivityFragment.access$getTAG$cp()
                    java.lang.Object r3 = r2.f15331b
                    java.util.Objects.toString(r3)
                    r0 = 27
                    int r2 = r2.f15330a
                    if (r2 == r0) goto Lb4
                    r0 = 29
                    if (r2 == r0) goto Laa
                    r0 = 33
                    if (r2 == r0) goto La0
                    r0 = 41
                    if (r2 == r0) goto L96
                    r0 = 44
                    if (r2 == r0) goto L8c
                    r0 = 73
                    if (r2 == r0) goto L82
                    r0 = 76
                    if (r2 == r0) goto L78
                    switch(r2) {
                        case 37: goto L6e;
                        case 38: goto L64;
                        case 39: goto L5a;
                        default: goto L4b;
                    }
                L4b:
                    java.lang.String r1 = com.apple.android.music.common.BaseActivityFragment.access$getTAG$cp()
                    java.lang.String r2 = "No handling event"
                    int r1 = android.util.Log.d(r1, r2)
                    Nj.K.c(r1)
                    goto Lbd
                L5a:
                    boolean r2 = r3 instanceof com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent
                    if (r2 == 0) goto Lbd
                    com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r3 = (com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent) r3
                    r1.onRemoveFromLibraryFailedMLEvent(r3)
                    goto Lbd
                L64:
                    boolean r2 = r3 instanceof com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent
                    if (r2 == 0) goto Lbd
                    com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r3 = (com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent) r3
                    r1.onSetOfflineAvailableSuccessMLEvent(r3)
                    goto Lbd
                L6e:
                    boolean r2 = r3 instanceof com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent
                    if (r2 == 0) goto Lbd
                    com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent r3 = (com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) r3
                    r1.onRemoveOfflineAvailableFailedMLEvent(r3)
                    goto Lbd
                L78:
                    boolean r2 = r3 instanceof com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent
                    if (r2 == 0) goto Lbd
                    com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent r3 = (com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent) r3
                    r1.onUndoRemoveFromLibraryEvent(r3)
                    goto Lbd
                L82:
                    boolean r2 = r3 instanceof com.apple.android.music.medialibrary.events.RemoveFromPlaylistSuccessMLEvent
                    if (r2 == 0) goto Lbd
                    com.apple.android.music.medialibrary.events.RemoveFromPlaylistSuccessMLEvent r3 = (com.apple.android.music.medialibrary.events.RemoveFromPlaylistSuccessMLEvent) r3
                    r1.onRemoveItemFromPlaylistSuccessMLEvent(r3)
                    goto Lbd
                L8c:
                    boolean r2 = r3 instanceof com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent
                    if (r2 == 0) goto Lbd
                    com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r3 = (com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent) r3
                    r1.onRemoveOfflineAvailableSuccessMLEvent(r3)
                    goto Lbd
                L96:
                    boolean r2 = r3 instanceof com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent
                    if (r2 == 0) goto Lbd
                    com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent r3 = (com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent) r3
                    r1.onAddToLibraryFailedMLEvent(r3)
                    goto Lbd
                La0:
                    boolean r2 = r3 instanceof com.apple.android.music.medialibrary.events.ItemLoveSuccessMLEvent
                    if (r2 == 0) goto Lbd
                    com.apple.android.music.medialibrary.events.ItemLoveSuccessMLEvent r3 = (com.apple.android.music.medialibrary.events.ItemLoveSuccessMLEvent) r3
                    r1.updateLikedState(r3)
                    goto Lbd
                Laa:
                    boolean r2 = r3 instanceof com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent
                    if (r2 == 0) goto Lbd
                    com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r3 = (com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent) r3
                    r1.onRemoveFromLibrarySuccessMLEvent(r3)
                    goto Lbd
                Lb4:
                    boolean r2 = r3 instanceof com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent
                    if (r2 == 0) goto Lbd
                    com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r3 = (com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent) r3
                    r1.onAddToLibrarySuccessMLEvent(r3)
                Lbd:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
                Lc0:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public M(com.apple.android.music.common.BaseActivityFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.BaseActivityFragment.M> r2) {
                r0 = this;
                r0.f40358c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.BaseActivityFragment$M r0 = new com.apple.android.music.common.BaseActivityFragment$M
                com.apple.android.music.common.BaseActivityFragment r1 = r1.f40358c
                r0.<init>(r1, r3)
                r0.f40357b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.BaseActivityFragment$M r0 = (com.apple.android.music.common.BaseActivityFragment.M) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f40356a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L11:
                p020ai.r.b(r6)
                goto L3b
            L15:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f40357b
                Nj.G r6 = (Nj.G) r6
                com.apple.android.music.common.BaseActivityFragment.access$getTAG$cp()
                Nj.H.g(r6)
                P9.f r1 = P9.f.f15333a
                r1.getClass()
                Qj.k0 r1 = P9.f.f15343k
                com.apple.android.music.common.BaseActivityFragment$M$a r3 = new com.apple.android.music.common.BaseActivityFragment$M$a
                com.apple.android.music.common.BaseActivityFragment r4 = r5.f40358c
                r3.<init>(r6, r4)
                r5.f40356a = r2
                Qj.i0 r6 = r1.f16132a
                java.lang.Object r5 = r6.collect(r3, r5)
                if (r5 != r0) goto L3b
                return r0
            L3b:
                ai.h r5 = new ai.h
                r5.<init>()
                throw r5
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3392a {
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C3393b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40361a = null;

        static {
                com.apple.android.medialibrary.playlist.events.f$a[] r0 = com.apple.android.medialibrary.playlist.events.f.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.medialibrary.playlist.events.f$a r1 = com.apple.android.medialibrary.playlist.events.f.a.DUPLICATES_DIALOG     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.medialibrary.playlist.events.f$a r1 = com.apple.android.medialibrary.playlist.events.f.a.ITEMS_PROCESSED     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.medialibrary.playlist.events.f$a r1 = com.apple.android.medialibrary.playlist.events.f.a.PROCESSING_COMPLETE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.medialibrary.playlist.events.f$a r1 = com.apple.android.medialibrary.playlist.events.f.a.ITEM_UNDO_SELECT_PROCESSED     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.common.BaseActivityFragment.C3393b.f40361a = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3394c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40362a;

        public C3394c(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40362a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40362a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3395d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40363a;

        public C3395d(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40363a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40363a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3396e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40364a;

        public C3396e(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40364a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.BaseActivityFragment r1 = r1.f40364a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3397f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40365a;

        public C3397f(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40365a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40365a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3398g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40366a;

        public C3398g(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40366a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40366a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3399h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40367a;

        public C3399h(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40367a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.BaseActivityFragment r1 = r1.f40367a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3400i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40368a;

        public C3400i(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40368a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40368a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3401j extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40369a;

        public C3401j(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40369a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40369a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3402k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40370a;

        public C3402k(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40370a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.BaseActivityFragment r1 = r1.f40370a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3403l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40371a;

        public C3403l(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40371a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40371a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3404m extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40372a;

        public C3404m(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40372a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40372a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40373a;

        public n(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40373a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.BaseActivityFragment r1 = r1.f40373a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40374a;

        public o(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f40374a = r1
                return
        }

        public final void onEventMainThread(com.apple.android.music.events.PlayerFragmentExpandedEvent r1) {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40374a
                r0.onBottomSheetExpanded()
                return
        }
    }




















    /* JADX INFO: compiled from: MusicApp */
    public static final class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40375a;

        public p(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f40375a = r1
                return
        }

        public final void onEventMainThread(com.apple.android.music.events.PlayerFragmentCollapsedEvent r1) {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40375a
                r0.onBottomSheetCollapsed()
                return
        }
    }


    /* JADX INFO: compiled from: MusicApp */
    public static final class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40376a;

        public q(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f40376a = r1
                return
        }

        public final void onEventMainThread(com.apple.android.music.events.PlayerFragmentSlideEvent r2) {
                r1 = this;
                java.lang.String r0 = "event"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.common.BaseActivityFragment r1 = r1.f40376a
                float r2 = r2.f43085a
                r1.onBottomSheetSlide(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40377a;

        public r(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40377a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40377a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40378a;

        public s(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40378a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40378a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }


    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40379a;

        public t(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40379a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.BaseActivityFragment r1 = r1.f40379a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u extends p089e.t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40380d;

        public u(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40380d = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p089e.t
        public final void b() {
                r3 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r3.f40380d
                androidx.fragment.app.t r1 = r0.getActivity()
                r2 = 1
                if (r1 == 0) goto L10
                boolean r1 = r1.isFinishing()
                if (r1 != r2) goto L10
                goto L22
            L10:
                androidx.fragment.app.t r1 = r0.getActivity()
                if (r1 == 0) goto L26
                androidx.fragment.app.H r1 = r1.M()
                if (r1 == 0) goto L26
                boolean r1 = r1.Q()
                if (r1 != r2) goto L26
            L22:
                com.apple.android.music.common.BaseActivityFragment.access$getTAG$cp()
                return
            L26:
                boolean r1 = r0.onBackPressed()
                r3.f(r1)
                if (r1 != 0) goto L3b
                com.apple.android.music.common.BaseActivityFragment.access$getTAG$cp()
                androidx.fragment.app.t r3 = r0.getActivity()
                if (r3 == 0) goto L3b
                r3.onBackPressed()
            L3b:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class v extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40381a;

        public v(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40381a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40381a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40382a;

        public w(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40382a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40382a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class x extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40383a;

        public x(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40383a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.BaseActivityFragment r1 = r1.f40383a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40384a;

        public y(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40384a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40384a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f40385a;

        public z(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f40385a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f40385a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    static {
            com.apple.android.music.common.BaseActivityFragment$a r0 = new com.apple.android.music.common.BaseActivityFragment$a
            r0.<init>()
            com.apple.android.music.common.BaseActivityFragment.Companion = r0
            h8.a r0 = new h8.a
            r1 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r2 = 2131363387(0x7f0a063b, float:1.8346581E38)
            r3 = 2131363388(0x7f0a063c, float:1.8346583E38)
            r0.<init>(r2, r3, r1)
            h8.a[] r0 = new p160h8.a[]{r0}
            java.util.ArrayList r0 = p042bi.o.v(r0)
            com.apple.android.music.common.BaseActivityFragment.DEFAULT_TITLE_SCROLL_LIST = r0
            return
    }

    public BaseActivityFragment() {
            r5 = this;
            r5.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.library2.LibraryViewModel> r1 = com.apple.android.music.library2.LibraryViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.common.BaseActivityFragment$B r2 = new com.apple.android.music.common.BaseActivityFragment$B
            r2.<init>(r5)
            com.apple.android.music.common.BaseActivityFragment$C r3 = new com.apple.android.music.common.BaseActivityFragment$C
            r3.<init>(r5)
            com.apple.android.music.common.BaseActivityFragment$D r4 = new com.apple.android.music.common.BaseActivityFragment$D
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.libraryViewModel$delegate = r1
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r1 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.common.BaseActivityFragment$E r2 = new com.apple.android.music.common.BaseActivityFragment$E
            r2.<init>(r5)
            com.apple.android.music.common.BaseActivityFragment$F r3 = new com.apple.android.music.common.BaseActivityFragment$F
            r3.<init>(r5)
            com.apple.android.music.common.BaseActivityFragment$G r4 = new com.apple.android.music.common.BaseActivityFragment$G
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.mainViewModel$delegate = r1
            com.apple.android.music.common.BaseActivityFragment$H r1 = new com.apple.android.music.common.BaseActivityFragment$H
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.common.BaseActivityFragment$I r3 = new com.apple.android.music.common.BaseActivityFragment$I
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            java.lang.Class<com.apple.android.music.viewmodel.FloatingElementsViewModel> r2 = com.apple.android.music.viewmodel.FloatingElementsViewModel.class
            vi.d r0 = r0.b(r2)
            com.apple.android.music.common.BaseActivityFragment$J r2 = new com.apple.android.music.common.BaseActivityFragment$J
            r2.<init>(r1)
            com.apple.android.music.common.BaseActivityFragment$K r3 = new com.apple.android.music.common.BaseActivityFragment$K
            r3.<init>(r1)
            com.apple.android.music.common.BaseActivityFragment$L r4 = new com.apple.android.music.common.BaseActivityFragment$L
            r4.<init>(r5, r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r0, r2, r3, r4)
            r5.floatingElementsViewModel$delegate = r0
            N8.d r0 = new N8.d
            r0.<init>()
            r5.impressionLogger = r0
            r0 = 1
            r5.isPageReadyForMetric = r0
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.common.BaseActivityFragment.TAG
            return r0
    }

    public static final /* synthetic */ void access$handleEditSessionEvent(com.apple.android.music.common.BaseActivityFragment r0, com.apple.android.medialibrary.playlist.events.f r1) {
            r0.handleEditSessionEvent(r1)
            return
    }

    public static final /* synthetic */ boolean access$isFragmentFinishing(com.apple.android.music.common.BaseActivityFragment r0) {
            boolean r0 = r0.isFragmentFinishing()
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.viewmodel.PlayerActivityViewModel access$parseInitialBundleArguments$lambda$0(p020ai.k r0) {
            com.apple.android.music.viewmodel.PlayerActivityViewModel r0 = parseInitialBundleArguments$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ void configureTooltipPointer$default(com.apple.android.music.common.BaseActivityFragment r1, Bf.n r2, android.view.View r3, android.view.View r4, p252m1.A r5, int r6, java.lang.Object r7) {
            if (r7 != 0) goto L11
            r7 = r6 & 4
            r0 = 0
            if (r7 == 0) goto L8
            r4 = r0
        L8:
            r6 = r6 & 8
            if (r6 == 0) goto Ld
            r5 = r0
        Ld:
            r1.configureTooltipPointer(r2, r3, r4, r5)
            return
        L11:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Super calls with default arguments not supported in this target, function: configureTooltipPointer"
            r1.<init>(r2)
            throw r1
    }

    public static /* synthetic */ kotlin.Unit f1(com.apple.android.music.common.BaseActivityFragment r0, com.apple.android.music.common.v0 r1) {
            kotlin.Unit r0 = registerFavoriteUpdateListener$lambda$11(r0, r1)
            return r0
    }

    private final com.apple.android.music.common.EnumC3570z findContainingBottomTab() {
            r1 = this;
        L0:
            if (r1 == 0) goto L10
            boolean r0 = r1 instanceof com.apple.android.music.common.fragment.NavHostContainerFragment
            if (r0 == 0) goto Lb
            com.apple.android.music.common.fragment.NavHostContainerFragment r1 = (com.apple.android.music.common.fragment.NavHostContainerFragment) r1
            com.apple.android.music.common.z r1 = r1.f41508b
            return r1
        Lb:
            androidx.fragment.app.o r1 = r1.getParentFragment()
            goto L0
        L10:
            r1 = 0
            return r1
    }

    public static /* synthetic */ kotlin.Unit g1(com.apple.android.music.common.BaseActivityFragment r0, java.lang.Integer r1) {
            kotlin.Unit r0 = onViewCreated$lambda$5(r0, r1)
            return r0
    }

    private static final com.apple.android.music.library2.LibraryViewModel getCurrentLibraryState$lambda$16(p020ai.k<com.apple.android.music.library2.LibraryViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library2.LibraryViewModel r0 = (com.apple.android.music.library2.LibraryViewModel) r0
            return r0
    }

    private final p225kc.a getDefaultConfigCollapsingToolbarPayload() {
            r1 = this;
            kc.a r1 = new kc.a
            r1.<init>()
            r0 = 0
            r1.f62815f = r0
            return r1
    }

    public static /* synthetic */ void h1(com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r0, com.apple.android.music.common.BaseActivityFragment r1, android.view.View r2) {
            onSVPlaylistSessionEvent$lambda$15(r0, r1, r2)
            return
    }

    private final void handleEditSessionEvent(com.apple.android.medialibrary.playlist.events.f r6) {
            r5 = this;
            boolean r0 = r5.isProcessEditPlEvents()
            if (r0 != 0) goto L7
            return
        L7:
            r0 = 0
            if (r6 == 0) goto Ld
            com.apple.android.medialibrary.playlist.events.f$a r1 = r6.f37813a
            goto Le
        Ld:
            r1 = r0
        Le:
            r2 = -1
            if (r1 != 0) goto L13
            r1 = r2
            goto L1b
        L13:
            int[] r3 = com.apple.android.music.common.BaseActivityFragment.C3393b.f40361a
            int r1 = r1.ordinal()
            r1 = r3[r1]
        L1b:
            r3 = 1
            if (r1 == r3) goto L8f
            r3 = 2
            if (r1 == r3) goto L42
            r2 = 3
            if (r1 == r2) goto L3e
            r2 = 4
            if (r1 == r2) goto L2f
            if (r6 == 0) goto L2b
            com.apple.android.medialibrary.playlist.events.f$a r0 = r6.f37813a
        L2b:
            java.util.Objects.toString(r0)
            return
        L2f:
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.medialibrary.playlist.events.ItemUndoSelectProcessedEvent"
            kotlin.jvm.internal.l.e(r6, r0)
            com.apple.android.medialibrary.playlist.events.a r6 = (com.apple.android.medialibrary.playlist.events.a) r6
            java.lang.String r0 = r6.f37808b
            int r6 = r6.f37809c
            r5.uncheckCheckboxItemAtPosition(r0, r6)
            return
        L3e:
            r5.onSVPlaylistSessionEvent(r6)
            return
        L42:
            androidx.lifecycle.f0 r0 = r5.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r5.getDefaultViewModelProviderFactory()
            s3.a r3 = r5.getDefaultViewModelCreationExtras()
            java.lang.String r4 = "store"
            kotlin.jvm.internal.l.g(r0, r4)
            java.lang.String r4 = "factory"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "defaultCreationExtras"
            u3.d r0 = B3.b.b(r3, r4, r0, r1, r3)
            java.lang.Class<com.apple.android.music.common.PLSkipViewModel> r1 = com.apple.android.music.common.PLSkipViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r3 = r1.h()
            if (r3 == 0) goto L87
            java.lang.String r4 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r3 = r4.concat(r3)
            androidx.lifecycle.b0 r0 = r0.a(r3, r1)
            com.apple.android.music.common.PLSkipViewModel r0 = (com.apple.android.music.common.PLSkipViewModel) r0
            boolean r1 = r0.isSkipEvent()
            if (r1 == 0) goto L83
            r1 = 0
            r0.setSkipEvent(r1)
            r5.refreshAdapter(r2)
        L83:
            r5.onSVPlaylistSessionEvent(r6)
            return
        L87:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Local and anonymous classes can not be ViewModels"
            r5.<init>(r6)
            throw r5
        L8f:
            r5.onSVPlaylistSessionEvent(r6)
            return
    }

    public static /* synthetic */ void i1(com.apple.android.music.common.BaseActivityFragment r0, com.apple.android.medialibrary.playlist.events.f r1) {
            observeChangesForNavigationFragment$lambda$13(r0, r1)
            return
    }

    private static final com.apple.android.music.common.ActivityViewModel initViewModels$lambda$8(p020ai.k<? extends com.apple.android.music.common.ActivityViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            return r0
    }

    private static final com.apple.android.music.viewmodel.PlayerActivityViewModel initViewModels$lambda$9(p020ai.k<? extends com.apple.android.music.viewmodel.PlayerActivityViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.viewmodel.PlayerActivityViewModel r0 = (com.apple.android.music.viewmodel.PlayerActivityViewModel) r0
            return r0
    }

    public static /* synthetic */ kotlin.Unit j1(com.apple.android.music.common.BaseActivityFragment r0, java.lang.Integer r1) {
            kotlin.Unit r0 = onViewCreated$lambda$4(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit k1(com.apple.android.music.common.BaseActivityFragment r0, Ba.l0 r1) {
            kotlin.Unit r0 = onViewCreated$lambda$6(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit l1(com.apple.android.music.common.BaseActivityFragment r0, java.lang.Integer r1) {
            kotlin.Unit r0 = onViewCreated$lambda$3(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit m1(com.apple.android.music.common.BaseActivityFragment r0, java.lang.Boolean r1) {
            kotlin.Unit r0 = onViewCreated$lambda$1(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit n1(com.apple.android.music.common.BaseActivityFragment r0, java.lang.Boolean r1) {
            kotlin.Unit r0 = onViewCreated$lambda$2(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit o1(com.apple.android.music.common.BaseActivityFragment r0, com.apple.android.music.viewmodel.h r1) {
            kotlin.Unit r0 = onViewCreated$lambda$7(r0, r1)
            return r0
    }

    private static final com.apple.android.music.library.model.LibraryViewModel observeChangesForNavigationFragment$lambda$12(p020ai.k<? extends com.apple.android.music.library.model.LibraryViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library.model.LibraryViewModel r0 = (com.apple.android.music.library.model.LibraryViewModel) r0
            return r0
    }

    private static final void observeChangesForNavigationFragment$lambda$13(com.apple.android.music.common.BaseActivityFragment r0, com.apple.android.medialibrary.playlist.events.f r1) {
            r0.handleEditSessionEvent(r1)
            return
    }

    private static final com.apple.android.music.viewmodel.PlayerActivityViewModel onCreateView$lambda$10(p020ai.k<? extends com.apple.android.music.viewmodel.PlayerActivityViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.viewmodel.PlayerActivityViewModel r0 = (com.apple.android.music.viewmodel.PlayerActivityViewModel) r0
            return r0
    }

    private static final void onSVPlaylistSessionEvent$lambda$14(com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r0, android.view.View r1) {
            com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent$a r0 = r0.f37807d
            r1 = 1
            r0.a(r1)
            return
    }

    private static final void onSVPlaylistSessionEvent$lambda$15(com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r1, com.apple.android.music.common.BaseActivityFragment r2, android.view.View r3) {
            com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent$a r1 = r1.f37807d
            r3 = 0
            r1.a(r3)
            boolean r1 = r2.isAddMusicMode()
            if (r1 != 0) goto Ld
            return
        Ld:
            androidx.lifecycle.f0 r1 = r2.getViewModelStore()
            androidx.lifecycle.e0$c r3 = r2.getDefaultViewModelProviderFactory()
            s3.a r2 = r2.getDefaultViewModelCreationExtras()
            java.lang.String r0 = "store"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "factory"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "defaultCreationExtras"
            u3.d r1 = B3.b.b(r2, r0, r1, r3, r2)
            java.lang.Class<com.apple.android.music.common.PLSkipViewModel> r2 = com.apple.android.music.common.PLSkipViewModel.class
            vi.d r2 = p287ni.a.k(r2)
            java.lang.String r3 = r2.h()
            if (r3 == 0) goto L46
            java.lang.String r0 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r3 = r0.concat(r3)
            androidx.lifecycle.b0 r1 = r1.a(r3, r2)
            com.apple.android.music.common.PLSkipViewModel r1 = (com.apple.android.music.common.PLSkipViewModel) r1
            r2 = 1
            r1.setSkipEvent(r2)
            return
        L46:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Local and anonymous classes can not be ViewModels"
            r1.<init>(r2)
            throw r1
    }

    private static final kotlin.Unit onViewCreated$lambda$1(com.apple.android.music.common.BaseActivityFragment r2, java.lang.Boolean r3) {
            boolean r0 = r2.isHidden()
            if (r0 != 0) goto L31
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L14
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            r1 = 1
            if (r0 != r1) goto L14
            goto L31
        L14:
            com.apple.android.music.common.MainActivityViewModel r0 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r0 = r0.isTopGradientVisible()
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 != 0) goto L31
            com.apple.android.music.common.MainActivityViewModel r2 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r2 = r2.isTopGradientVisible()
            com.apple.android.music.utils.ExtensionsKt.x(r2, r3)
        L31:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit onViewCreated$lambda$2(com.apple.android.music.common.BaseActivityFragment r2, java.lang.Boolean r3) {
            boolean r0 = r2.isHidden()
            if (r0 != 0) goto L31
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L14
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            r1 = 1
            if (r0 != r1) goto L14
            goto L31
        L14:
            com.apple.android.music.common.MainActivityViewModel r0 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r0 = r0.isBottomGradientVisible()
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 != 0) goto L31
            com.apple.android.music.common.MainActivityViewModel r2 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r2 = r2.isBottomGradientVisible()
            com.apple.android.music.utils.ExtensionsKt.x(r2, r3)
        L31:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit onViewCreated$lambda$3(com.apple.android.music.common.BaseActivityFragment r2, java.lang.Integer r3) {
            boolean r0 = r2.isHidden()
            if (r0 != 0) goto L31
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L14
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            r1 = 1
            if (r0 != r1) goto L14
            goto L31
        L14:
            com.apple.android.music.common.MainActivityViewModel r0 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r0 = r0.getMusicContentContainerGradientsBaseColor()
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 != 0) goto L31
            com.apple.android.music.common.MainActivityViewModel r2 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r2 = r2.getMusicContentContainerGradientsBaseColor()
            com.apple.android.music.utils.ExtensionsKt.x(r2, r3)
        L31:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit onViewCreated$lambda$4(com.apple.android.music.common.BaseActivityFragment r2, java.lang.Integer r3) {
            boolean r0 = r2.isHidden()
            if (r0 != 0) goto L31
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L14
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            r1 = 1
            if (r0 != r1) goto L14
            goto L31
        L14:
            com.apple.android.music.common.MainActivityViewModel r0 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r0 = r0.getMusicContentContainerTopGradientOverlayColor()
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 != 0) goto L31
            com.apple.android.music.common.MainActivityViewModel r2 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r2 = r2.getMusicContentContainerTopGradientOverlayColor()
            com.apple.android.music.utils.ExtensionsKt.x(r2, r3)
        L31:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit onViewCreated$lambda$5(com.apple.android.music.common.BaseActivityFragment r2, java.lang.Integer r3) {
            boolean r0 = r2.isHidden()
            if (r0 != 0) goto L31
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L14
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            r1 = 1
            if (r0 != r1) goto L14
            goto L31
        L14:
            com.apple.android.music.common.MainActivityViewModel r0 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r0 = r0.getMusicContentContainerBottomGradientOverlayColor()
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 != 0) goto L31
            com.apple.android.music.common.MainActivityViewModel r2 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r2 = r2.getMusicContentContainerBottomGradientOverlayColor()
            com.apple.android.music.utils.ExtensionsKt.x(r2, r3)
        L31:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit onViewCreated$lambda$6(com.apple.android.music.common.BaseActivityFragment r2, Ba.l0 r3) {
            boolean r0 = r2.isHidden()
            if (r0 != 0) goto L31
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L14
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            r1 = 1
            if (r0 != r1) goto L14
            goto L31
        L14:
            com.apple.android.music.common.MainActivityViewModel r0 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r0 = r0.getFloatingElementColorScheme()
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 != 0) goto L31
            com.apple.android.music.common.MainActivityViewModel r2 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r2 = r2.getFloatingElementColorScheme()
            com.apple.android.music.utils.ExtensionsKt.x(r2, r3)
        L31:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit onViewCreated$lambda$7(com.apple.android.music.common.BaseActivityFragment r2, com.apple.android.music.viewmodel.h r3) {
            boolean r0 = r2.isHidden()
            if (r0 != 0) goto L2d
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L14
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            r1 = 1
            if (r0 != r1) goto L14
            goto L2d
        L14:
            com.apple.android.music.common.MainActivityViewModel r0 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r0 = r0.getSystemBarAppearance()
            java.lang.Object r0 = r0.getValue()
            if (r3 == r0) goto L2d
            com.apple.android.music.common.MainActivityViewModel r2 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r2 = r2.getSystemBarAppearance()
            com.apple.android.music.utils.ExtensionsKt.x(r2, r3)
        L2d:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static /* synthetic */ void p1(com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r0, android.view.View r1) {
            onSVPlaylistSessionEvent$lambda$14(r0, r1)
            return
    }

    private final void parseInitialBundleArguments() {
            r5 = this;
            android.os.Bundle r0 = r5.getArguments()
            java.lang.String r1 = "url"
            r2 = 0
            if (r0 == 0) goto Le
            java.lang.String r0 = r0.getString(r1)
            goto Lf
        Le:
            r0 = r2
        Lf:
            if (r0 == 0) goto L1f
            android.os.Bundle r0 = r5.getArguments()
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.getString(r1)
            goto L1d
        L1c:
            r0 = r2
        L1d:
            r5.pageUrl = r0
        L1f:
            android.os.Bundle r0 = r5.getArguments()
            if (r0 == 0) goto L2c
            java.lang.String r1 = "com.android.apple.music.INTENT_KEY_INSTALL_REFERRER_URI"
            java.lang.String r0 = r0.getString(r1)
            goto L2d
        L2c:
            r0 = r2
        L2d:
            java.lang.String r1 = "*/lyrics/*"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L79
            android.os.Bundle r0 = r5.getArguments()
            java.lang.String r1 = "metrics_page_url"
            if (r0 == 0) goto L42
            java.lang.String r0 = r0.getString(r1)
            goto L43
        L42:
            r0 = r2
        L43:
            if (r0 == 0) goto L79
            android.os.Bundle r0 = r5.getArguments()
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getString(r1)
            goto L51
        L50:
            r0 = r2
        L51:
            r5.pageUrl = r0
            androidx.lifecycle.K<java.lang.Runnable> r0 = r5.playOnLaunchObserver
            if (r0 != 0) goto L79
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.viewmodel.PlayerActivityViewModel> r1 = com.apple.android.music.viewmodel.PlayerActivityViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.common.BaseActivityFragment$v r1 = new com.apple.android.music.common.BaseActivityFragment$v
            r1.<init>(r5)
            com.apple.android.music.common.BaseActivityFragment$w r3 = new com.apple.android.music.common.BaseActivityFragment$w
            r3.<init>(r5)
            com.apple.android.music.common.BaseActivityFragment$x r4 = new com.apple.android.music.common.BaseActivityFragment$x
            r4.<init>(r5)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r0, r1, r3, r4)
            com.apple.android.music.common.BaseActivityFragment$parseInitialBundleArguments$1 r1 = new com.apple.android.music.common.BaseActivityFragment$parseInitialBundleArguments$1
            r1.<init>(r0)
            r5.playOnLaunchObserver = r1
        L79:
            android.os.Bundle r0 = r5.getArguments()
            java.lang.String r1 = "content_uri"
            if (r0 == 0) goto L86
            java.lang.String r0 = r0.getString(r1)
            goto L87
        L86:
            r0 = r2
        L87:
            if (r0 == 0) goto L96
            android.os.Bundle r0 = r5.getArguments()
            if (r0 == 0) goto L93
            java.lang.String r2 = r0.getString(r1)
        L93:
            r5.openUrl = r2
            goto Lb2
        L96:
            android.os.Bundle r0 = r5.getArguments()
            java.lang.String r1 = "original_url"
            if (r0 == 0) goto La3
            java.lang.String r0 = r0.getString(r1)
            goto La4
        La3:
            r0 = r2
        La4:
            if (r0 == 0) goto Lb2
            android.os.Bundle r0 = r5.getArguments()
            if (r0 == 0) goto Lb0
            java.lang.String r2 = r0.getString(r1)
        Lb0:
            r5.openUrl = r2
        Lb2:
            android.os.Bundle r0 = r5.getArguments()
            r1 = 0
            if (r0 == 0) goto Lc0
            java.lang.String r2 = "intent_key_playlist_track_count"
            int r0 = r0.getInt(r2, r1)
            goto Lc1
        Lc0:
            r0 = r1
        Lc1:
            r5.editPlaylistSessionTrackCount = r0
            android.os.Bundle r0 = r5.getArguments()
            if (r0 == 0) goto Ld3
            java.lang.String r2 = "intent_key_show_offline_banner"
            boolean r0 = r0.getBoolean(r2, r1)
            r2 = 1
            if (r0 != r2) goto Ld3
            r1 = r2
        Ld3:
            r5.showOfflineBanner = r1
            r5.setDisplayOfflineBanner(r1)
            return
    }

    private static final com.apple.android.music.viewmodel.PlayerActivityViewModel parseInitialBundleArguments$lambda$0(p020ai.k<? extends com.apple.android.music.viewmodel.PlayerActivityViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.viewmodel.PlayerActivityViewModel r0 = (com.apple.android.music.viewmodel.PlayerActivityViewModel) r0
            return r0
    }

    public static /* synthetic */ kotlin.Unit q1(com.apple.android.music.common.BaseActivityFragment r0, boolean r1) {
            kotlin.Unit r0 = setDisplayOfflineBanner$lambda$17(r0, r1)
            return r0
    }

    private final void refreshFloatingElementsState() {
            r3 = this;
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r3.getFloatingElementsViewModel()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r3.getFloatingElementsViewModel()
            androidx.lifecycle.H r1 = r1.isTopGradientVisible()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            r0.setTopGradientVisible(r1)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r3.getFloatingElementsViewModel()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r3.getFloatingElementsViewModel()
            androidx.lifecycle.H r1 = r1.isBottomGradientVisible()
            java.lang.Object r1 = r1.getValue()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            r0.setBottomGradientVisible(r1)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r3.getFloatingElementsViewModel()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r3.getFloatingElementsViewModel()
            androidx.lifecycle.H r1 = r1.getContainerGradientsBaseColor()
            java.lang.Object r1 = r1.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L49
            int r1 = r1.intValue()
            goto L54
        L49:
            android.content.Context r1 = r3.requireContext()
            r2 = 2131099697(0x7f060031, float:1.7811755E38)
            int r1 = r1.getColor(r2)
        L54:
            r0.setContainerGradientsBaseColor(r1)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r3.getFloatingElementsViewModel()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r3.getFloatingElementsViewModel()
            androidx.lifecycle.H r1 = r1.getContainerTopGradientOverlayColor()
            java.lang.Object r1 = r1.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            r2 = 0
            if (r1 == 0) goto L71
            int r1 = r1.intValue()
            goto L72
        L71:
            r1 = r2
        L72:
            r0.setContainerTopGradientOverlayColor(r1)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r3.getFloatingElementsViewModel()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r3.getFloatingElementsViewModel()
            androidx.lifecycle.H r1 = r1.getContainerBottomGradientOverlayColor()
            java.lang.Object r1 = r1.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L8d
            int r2 = r1.intValue()
        L8d:
            r0.setContainerBottomGradientOverlayColor(r2)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r3.getFloatingElementsViewModel()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r3.getFloatingElementsViewModel()
            androidx.lifecycle.H r1 = r1.getFloatingElementColorScheme()
            java.lang.Object r1 = r1.getValue()
            Ba.l0 r1 = (Ba.l0) r1
            if (r1 != 0) goto La6
            Ba.l0 r1 = Ba.l0.f1160c
        La6:
            r0.setFloatingElementColorScheme(r1)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r3.getFloatingElementsViewModel()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r3.getFloatingElementsViewModel()
            androidx.lifecycle.H r3 = r3.getSystemBarAppearance()
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.viewmodel.h r3 = (com.apple.android.music.viewmodel.h) r3
            if (r3 != 0) goto Lbf
            com.apple.android.music.viewmodel.h r3 = com.apple.android.music.viewmodel.h.AUTO
        Lbf:
            r0.setSystemBarAppearance(r3)
            return
    }

    private final void registerFavoriteUpdateListener() {
            r3 = this;
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            S.B0 r1 = new S.B0
            r2 = 3
            r1.<init>(r3, r2)
            com.apple.android.music.common.activity.H.a.a(r0, r1)
            return
    }

    private static final kotlin.Unit registerFavoriteUpdateListener$lambda$11(com.apple.android.music.common.BaseActivityFragment r1, com.apple.android.music.common.v0 r2) {
            java.lang.String r0 = "newEntityLikeState"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.isFragmentFinishing()
            if (r0 != 0) goto Le
            r1.reloadFromFavoriteUpdateEvent(r2)
        Le:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit setDisplayOfflineBanner$lambda$17(com.apple.android.music.common.BaseActivityFragment r2, boolean r3) {
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r1 = 47
            r2.setAndNotifyActivityAttributeChange(r1, r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.writeAttribute(r1, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final com.apple.android.music.common.ActivityViewModel shouldAllowPreviewPlayForItem$lambda$18(p020ai.k<? extends com.apple.android.music.common.ActivityViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            return r0
    }

    private final void startListeningAppEvents() {
            r4 = this;
            androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.common.BaseActivityFragment$M r1 = new com.apple.android.music.common.BaseActivityFragment$M
            r2 = 0
            r1.<init>(r4, r2)
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r2, r2, r1, r3)
            r4.notificationCenterJob = r0
            return
    }

    public boolean adapterAllowsExternalRefresh() {
            r0 = this;
            r0 = 1
            return r0
    }

    public void autoPlayContent() {
            r0 = this;
            return
    }

    public final void configureTooltipPointer(Bf.n r8, android.view.View r9) {
            r7 = this;
            r5 = 12
            r6 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            configureTooltipPointer$default(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public final void configureTooltipPointer(Bf.n r8, android.view.View r9, android.view.View r10) {
            r7 = this;
            r5 = 8
            r6 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            configureTooltipPointer$default(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public final void configureTooltipPointer(Bf.n r8, android.view.View r9, android.view.View r10, p252m1.A r11) {
            r7 = this;
            if (r8 == 0) goto La4
            if (r9 == 0) goto La4
            if (r10 != 0) goto La
            if (r11 != 0) goto La
            goto La4
        La:
            Bf.j r7 = r8.getShapeAppearanceModel()
            Bf.f r7 = r7.f1356i
            java.lang.String r0 = "getTopEdge(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            boolean r0 = r7 instanceof V7.a
            r1 = 0
            if (r0 == 0) goto L20
            r2 = r7
            V7.a r2 = (V7.a) r2
            float r2 = r2.f23513b
            goto L2b
        L20:
            boolean r2 = r7 instanceof com.apple.android.music.profiles.C4010b
            if (r2 == 0) goto L2a
            r2 = r7
            com.apple.android.music.profiles.b r2 = (com.apple.android.music.profiles.C4010b) r2
            float r2 = r2.f47699a
            goto L2b
        L2a:
            r2 = r1
        L2b:
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 >= 0) goto La4
            r1 = 1073741824(0x40000000, float:2.0)
            r2 = 0
            r3 = 2
            if (r10 == 0) goto L55
            int[] r11 = new int[r3]
            r10.getLocationOnScreen(r11)
            r11 = r11[r2]
            float r11 = (float) r11
            int r4 = r10.getPaddingLeft()
            float r4 = (float) r4
            float r11 = r11 + r4
            int r4 = r10.getWidth()
            int r5 = r10.getPaddingStart()
            int r4 = r4 - r5
            int r10 = r10.getPaddingEnd()
            int r4 = r4 - r10
            float r10 = (float) r4
            float r10 = r10 / r1
            float r10 = r10 + r11
            goto L6f
        L55:
            if (r11 == 0) goto La4
            r4 = 0
            long r4 = r11.y(r4)
            r10 = 32
            long r4 = r4 >> r10
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            long r5 = r11.a()
            long r10 = r5 >> r10
            int r10 = (int) r10
            float r10 = (float) r10
            float r10 = r10 / r1
            float r10 = r10 + r4
        L6f:
            Bf.j r11 = r8.getShapeAppearanceModel()
            Bf.c r11 = r11.f1352e
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            float r11 = r11.a(r1)
            int r1 = r9.getPaddingLeft()
            int[] r3 = new int[r3]
            r9.getLocationOnScreen(r3)
            r9 = r3[r2]
            float r10 = r10 - r11
            float r11 = (float) r1
            float r10 = r10 - r11
            float r9 = (float) r9
            float r10 = r10 - r9
            if (r0 == 0) goto L95
            V7.a r7 = (V7.a) r7
            r7.f23513b = r10
            goto L9d
        L95:
            boolean r9 = r7 instanceof com.apple.android.music.profiles.C4010b
            if (r9 == 0) goto L9d
            com.apple.android.music.profiles.b r7 = (com.apple.android.music.profiles.C4010b) r7
            r7.f47699a = r10
        L9d:
            Bf.j r7 = r8.getShapeAppearanceModel()
            r8.setShapeAppearanceModel(r7)
        La4:
            return
    }

    public void dismissKeyboard() {
            r3 = this;
            boolean r0 = r3.isAdded()
            if (r0 == 0) goto L34
            androidx.fragment.app.t r0 = r3.getActivity()
            r1 = 0
            if (r0 == 0) goto L12
            android.view.View r0 = r0.getCurrentFocus()
            goto L13
        L12:
            r0 = r1
        L13:
            if (r0 == 0) goto L34
            androidx.fragment.app.t r3 = r3.getActivity()
            if (r3 == 0) goto L22
            java.lang.String r2 = "input_method"
            java.lang.Object r3 = r3.getSystemService(r2)
            goto L23
        L22:
            r3 = r1
        L23:
            boolean r2 = r3 instanceof android.view.inputmethod.InputMethodManager
            if (r2 == 0) goto L2a
            r1 = r3
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
        L2a:
            if (r1 == 0) goto L34
            android.os.IBinder r3 = r0.getWindowToken()
            r0 = 0
            r1.hideSoftInputFromWindow(r3, r0)
        L34:
            return
    }

    @Override // p160h8.b
    public /* bridge */ /* synthetic */ android.app.Activity getActivity() {
            r0 = this;
            androidx.fragment.app.t r0 = r0.getActivity()
            return r0
    }

    public final com.apple.android.music.viewmodel.a getActivityLevelAttributesReaderInterface() {
            r0 = this;
            com.apple.android.music.viewmodel.a r0 = r0.activityLevelAttributesReaderInterface
            return r0
    }

    public final androidx.recyclerview.widget.RecyclerView.f<?> getAdapter() {
            r1 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r1.getRecyclerView()
            if (r0 != 0) goto L7
            goto L12
        L7:
            androidx.recyclerview.widget.RecyclerView r1 = r1.getRecyclerView()
            if (r1 == 0) goto L12
            androidx.recyclerview.widget.RecyclerView$f r1 = r1.getAdapter()
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final <T> T getAttribute(int r2, java.lang.Class<T> r3) {
            r1 = this;
            java.lang.String r0 = "expectedValue"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.viewmodel.b r1 = r1.fragmentAttributesReaderWriterInterface
            r0 = 0
            if (r1 != 0) goto Lb
            return r0
        Lb:
            if (r1 == 0) goto L12
            java.lang.Object r1 = r1.getAttributeValue(r2, r3)
            return r1
        L12:
            return r0
    }

    public final <T> T getAttribute(int r1, java.lang.Class<T> r2, T r3) {
            r0 = this;
            com.apple.android.music.viewmodel.b r0 = r0.fragmentAttributesReaderWriterInterface
            if (r0 == 0) goto L9
            java.lang.Object r0 = r0.getAttributeValue(r1, r2, r3)
            return r0
        L9:
            r0 = 0
            return r0
    }

    public com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            r0 = 0
            return r0
    }

    public com.apple.android.music.library.model.LibraryState getCurrentLibraryState() {
            r4 = this;
            androidx.fragment.app.t r0 = r4.getActivity()
            if (r0 == 0) goto L34
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L34
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.library2.LibraryViewModel> r1 = com.apple.android.music.library2.LibraryViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.common.BaseActivityFragment$c r1 = new com.apple.android.music.common.BaseActivityFragment$c
            r1.<init>(r4)
            com.apple.android.music.common.BaseActivityFragment$d r2 = new com.apple.android.music.common.BaseActivityFragment$d
            r2.<init>(r4)
            com.apple.android.music.common.BaseActivityFragment$e r3 = new com.apple.android.music.common.BaseActivityFragment$e
            r3.<init>(r4)
            androidx.lifecycle.d0 r4 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            com.apple.android.music.library2.LibraryViewModel r4 = getCurrentLibraryState$lambda$16(r4)
            com.apple.android.music.library.model.LibraryState r4 = r4.getCurrentLibraryState()
            if (r4 != 0) goto L33
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.NORMAL
        L33:
            return r4
        L34:
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.NORMAL
            return r4
    }

    public final java.lang.String getCurrentPlaybackId() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.playerLevelAttributesReaderInterface
            if (r2 == 0) goto Lf
            r0 = 41
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            java.lang.String r2 = (java.lang.String) r2
            return r2
        Lf:
            r2 = 0
            return r2
    }

    public final java.lang.Long getCurrentPlaybackPersistentId() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.playerLevelAttributesReaderInterface
            if (r2 == 0) goto Lf
            r0 = 39
            java.lang.Class r1 = java.lang.Long.TYPE
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            java.lang.Long r2 = (java.lang.Long) r2
            return r2
        Lf:
            r2 = 0
            return r2
    }

    public final int getCurrentPlaybackState() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.playerLevelAttributesReaderInterface
            if (r2 == 0) goto L10
            r0 = 40
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 != 0) goto L15
        L10:
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L15:
            int r2 = r2.intValue()
            return r2
    }

    public int getEditPlaylistSessionTrackCount() {
            r0 = this;
            int r0 = r0.editPlaylistSessionTrackCount
            return r0
    }

    public final com.apple.android.music.viewmodel.FloatingElementsViewModel getFloatingElementsViewModel() {
            r0 = this;
            ai.k r0 = r0.floatingElementsViewModel$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r0
            return r0
    }

    public final com.apple.android.music.library2.LibraryViewModel getLibraryViewModel() {
            r0 = this;
            ai.k r0 = r0.libraryViewModel$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library2.LibraryViewModel r0 = (com.apple.android.music.library2.LibraryViewModel) r0
            return r0
    }

    public final com.apple.android.music.common.MainActivityViewModel getMainViewModel() {
            r0 = this;
            ai.k r0 = r0.mainViewModel$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.MainActivityViewModel r0 = (com.apple.android.music.common.MainActivityViewModel) r0
            return r0
    }

    public N8.d getMetricImpressionLogger() {
            r1 = this;
            boolean r0 = r1.isMetricEnabled()
            if (r0 == 0) goto L9
            N8.d r1 = r1.impressionLogger
            return r1
        L9:
            r1 = 0
            return r1
    }

    public java.lang.String getMetricPage() {
            r2 = this;
            java.lang.String r0 = r2.getMetricPageType()
            if (r0 != 0) goto Lf
            java.lang.String r0 = r2.getMetricPageId()
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            r2 = 0
            return r2
        Lf:
            java.lang.String r0 = r2.getMetricPageType()
            java.lang.String r2 = r2.getMetricPageId()
            java.lang.String r1 = "_"
            java.lang.String r2 = J3.C1334e.a(r0, r1, r2)
            return r2
    }

    public java.lang.String getMetricPageContext() {
            r1 = this;
            com.apple.android.music.common.z r1 = r1.findContainingBottomTab()
            if (r1 == 0) goto Lb
            java.lang.String r1 = r1.name()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            if (r1 == 0) goto L53
            int r0 = r1.hashCode()
            switch(r0) {
                case -1853007448: goto L47;
                case 77184: goto L3b;
                case 2223327: goto L30;
                case 77732827: goto L24;
                case 884191387: goto L18;
                default: goto L17;
            }
        L17:
            goto L53
        L18:
            java.lang.String r0 = "LIBRARY"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L21
            goto L53
        L21:
            java.lang.String r1 = "Library"
            return r1
        L24:
            java.lang.String r0 = "RADIO"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L2d
            goto L53
        L2d:
            java.lang.String r1 = "Radio"
            return r1
        L30:
            java.lang.String r0 = "HOME"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L53
            java.lang.String r1 = "Home"
            return r1
        L3b:
            java.lang.String r0 = "NEW"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L44
            goto L53
        L44:
            java.lang.String r1 = "New"
            return r1
        L47:
            java.lang.String r0 = "SEARCH"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L50
            goto L53
        L50:
            java.lang.String r1 = "Search"
            return r1
        L53:
            java.lang.String r1 = ""
            return r1
    }

    public java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r1 = this;
            androidx.fragment.app.t r0 = r1.getActivity()
            if (r0 == 0) goto L1f
            androidx.fragment.app.t r0 = r1.getActivity()
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r0 == 0) goto L1f
            androidx.fragment.app.t r1 = r1.getActivity()
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.common.activity.TopNavigationActivity"
            kotlin.jvm.internal.l.e(r1, r0)
            com.apple.android.music.common.activity.TopNavigationActivity r1 = (com.apple.android.music.common.activity.TopNavigationActivity) r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            return r1
        L1f:
            r1 = 0
            return r1
    }

    public java.lang.String getMetricPageId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public java.lang.String getMetricPageSearchTerm() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getMetricPageType() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getMetricPageUrl() {
            r0 = this;
            java.lang.String r0 = r0.pageUrl
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = ""
            return r0
    }

    public final com.apple.android.music.viewmodel.d getObserveChangesFromPlayer() {
            r0 = this;
            com.apple.android.music.viewmodel.d r0 = r0.observeChangesFromPlayer
            return r0
    }

    public final boolean getOfflineBannerVisible() {
            r3 = this;
            com.apple.android.music.viewmodel.b r3 = r3.fragmentAttributesReaderWriterInterface
            if (r3 == 0) goto L15
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1 = 47
            java.lang.Class r2 = java.lang.Boolean.TYPE
            java.lang.Object r3 = r3.getAttributeValue(r1, r2, r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            return r3
        L15:
            r3 = 0
            return r3
    }

    public java.lang.String getOpenUrl() {
            r0 = this;
            java.lang.String r0 = r0.openUrl
            return r0
    }

    public int getOptionsMenuLayout() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getPageEventExtraFields() {
            r0 = this;
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r0.pageEventExtraFields
            return r0
    }

    public java.lang.String getPageUrl() {
            r0 = this;
            java.lang.String r0 = r0.pageUrl
            return r0
    }

    public final com.apple.android.music.viewmodel.a getPlayerLevelAttributesReaderInterface() {
            r0 = this;
            com.apple.android.music.viewmodel.a r0 = r0.playerLevelAttributesReaderInterface
            return r0
    }

    public J9.a getPlaylistSession() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.activityLevelAttributesReaderInterface
            if (r2 == 0) goto Lf
            r0 = 32
            java.lang.Class<J9.a> r1 = J9.a.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            J9.a r2 = (J9.a) r2
            return r2
        Lf:
            r2 = 0
            return r2
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getRefApp() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public java.lang.String getRefUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final com.apple.android.music.common.views.C3551l0 getScrollStateHolder() {
            r0 = this;
            com.apple.android.music.common.views.l0 r0 = r0.scrollStateHolder
            return r0
    }

    public final boolean getShowOfflineBanner() {
            r0 = this;
            boolean r0 = r0.showOfflineBanner
            return r0
    }

    public java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            java.util.List<h8.a> r0 = com.apple.android.music.common.BaseActivityFragment.DEFAULT_TITLE_SCROLL_LIST
            return r0
    }

    public void initViewModels() {
            r11 = this;
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.common.BaseActivityFragment$f r2 = new com.apple.android.music.common.BaseActivityFragment$f
            r2.<init>(r11)
            com.apple.android.music.common.BaseActivityFragment$g r3 = new com.apple.android.music.common.BaseActivityFragment$g
            r3.<init>(r11)
            com.apple.android.music.common.BaseActivityFragment$h r4 = new com.apple.android.music.common.BaseActivityFragment$h
            r4.<init>(r11)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r11, r1, r2, r3, r4)
            com.apple.android.music.common.ActivityViewModel r2 = initViewModels$lambda$8(r1)
            r11.notifyActivityOfChanges = r2
            com.apple.android.music.common.ActivityViewModel r1 = initViewModels$lambda$8(r1)
            r11.activityLevelAttributesReaderInterface = r1
            java.lang.Class<com.apple.android.music.viewmodel.PlayerActivityViewModel> r1 = com.apple.android.music.viewmodel.PlayerActivityViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.common.BaseActivityFragment$i r1 = new com.apple.android.music.common.BaseActivityFragment$i
            r1.<init>(r11)
            com.apple.android.music.common.BaseActivityFragment$j r2 = new com.apple.android.music.common.BaseActivityFragment$j
            r2.<init>(r11)
            com.apple.android.music.common.BaseActivityFragment$k r3 = new com.apple.android.music.common.BaseActivityFragment$k
            r3.<init>(r11)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r11, r0, r1, r2, r3)
            com.apple.android.music.viewmodel.PlayerActivityViewModel r1 = initViewModels$lambda$9(r0)
            r11.playerLevelAttributesReaderInterface = r1
            androidx.lifecycle.f0 r1 = r11.getViewModelStore()
            androidx.lifecycle.e0$c r2 = r11.getDefaultViewModelProviderFactory()
            s3.a r3 = r11.getDefaultViewModelCreationExtras()
            java.lang.String r4 = "store"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r5 = "factory"
            kotlin.jvm.internal.l.g(r2, r5)
            java.lang.String r6 = "defaultCreationExtras"
            u3.d r1 = B3.b.b(r3, r6, r1, r2, r3)
            java.lang.Class<com.apple.android.music.common.BaseActivityFragmentViewModel> r2 = com.apple.android.music.common.BaseActivityFragmentViewModel.class
            vi.d r3 = p287ni.a.k(r2)
            java.lang.String r7 = r3.h()
            java.lang.String r8 = "Local and anonymous classes can not be ViewModels"
            if (r7 == 0) goto Lc7
            java.lang.String r9 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r7 = r9.concat(r7)
            androidx.lifecycle.b0 r1 = r1.a(r7, r3)
            com.apple.android.music.common.BaseActivityFragmentViewModel r1 = (com.apple.android.music.common.BaseActivityFragmentViewModel) r1
            r11.fragmentAttributesReaderWriterInterface = r1
            androidx.fragment.app.o r3 = r11.getParentFragment()
            boolean r7 = r3 instanceof com.apple.android.music.common.BaseActivityFragment
            if (r7 == 0) goto Lbe
            java.lang.String r7 = "owner"
            kotlin.jvm.internal.l.g(r3, r7)
            androidx.lifecycle.f0 r7 = r3.getViewModelStore()
            androidx.lifecycle.e0$c r10 = r3.getDefaultViewModelProviderFactory()
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            kotlin.jvm.internal.l.g(r7, r4)
            kotlin.jvm.internal.l.g(r10, r5)
            u3.d r3 = B3.b.b(r3, r6, r7, r10, r3)
            vi.d r2 = p287ni.a.k(r2)
            java.lang.String r4 = r2.h()
            if (r4 == 0) goto Lb8
            java.lang.String r4 = r9.concat(r4)
            androidx.lifecycle.b0 r2 = r3.a(r4, r2)
            com.apple.android.music.viewmodel.b r2 = (com.apple.android.music.viewmodel.b) r2
            r11.parentFragmentAttributesReaderWriterInterface = r2
            goto Lbe
        Lb8:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            r11.<init>(r8)
            throw r11
        Lbe:
            r11.observeChangesFromActivity = r1
            com.apple.android.music.viewmodel.PlayerActivityViewModel r0 = initViewModels$lambda$9(r0)
            r11.observeChangesFromPlayer = r0
            return
        Lc7:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            r11.<init>(r8)
            throw r11
    }

    public final void initializeToolbarCollapseViewVisible(p225kc.a r2) {
            r1 = this;
            r0 = 29
            r1.setAndNotifyActivityAttributeChange(r0, r2)
            r1.writeAttribute(r0, r2)
            return
    }

    public void invalidateOptionsMenu() {
            r1 = this;
            com.apple.android.music.viewmodel.c r1 = r1.notifyActivityOfChanges
            if (r1 == 0) goto L9
            r0 = 22
            r1.notifyEvent(r0)
        L9:
            return
    }

    public final void invalidateSocialProfile() {
            r1 = this;
            com.apple.android.music.viewmodel.c r1 = r1.notifyActivityOfChanges
            if (r1 == 0) goto L9
            r0 = 72
            r1.notifyEvent(r0)
        L9:
            return
    }

    public boolean isAddMusicMode() {
            r0 = this;
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r0 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r0)
            boolean r0 = r0.isAddMusicMode()
            return r0
    }

    public boolean isAddMusicToPlaylistMode() {
            r0 = this;
            boolean r0 = r0.isAddMusicMode()
            return r0
    }

    public final boolean isAutoPlay() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.playerLevelAttributesReaderInterface
            if (r2 == 0) goto L13
            r0 = 30
            java.lang.Class r1 = java.lang.Boolean.TYPE
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
            return r2
        L13:
            r2 = 0
            return r2
    }

    public final boolean isCurrentNavigationDestination() {
            r1 = this;
            boolean r0 = r1.isAdded()
            if (r0 == 0) goto L10
            androidx.fragment.app.G r0 = r1.getParentFragmentManager()
            androidx.fragment.app.o r0 = r0.f30903y
            if (r0 != r1) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public boolean isDownloadedMusicMode() {
            r0 = this;
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r0 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r0)
            boolean r0 = r0.isDownloadMode()
            return r0
    }

    public boolean isMetricEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    public boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isPageReadyForMetric() {
            r0 = this;
            boolean r0 = r0.isPageReadyForMetric
            return r0
    }

    public boolean isProcessEditPlEvents() {
            r0 = this;
            boolean r0 = r0.isAddMusicMode()
            return r0
    }

    public boolean logPageEvent(java.lang.String r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public final com.apple.android.music.viewmodel.c notifyActivityOfChanges() {
            r0 = this;
            com.apple.android.music.viewmodel.c r0 = r0.notifyActivityOfChanges
            return r0
    }

    public final void notifyActivityOfEvent(int r2) {
            r1 = this;
            r0 = 0
            r1.notifyActivityOfEvent(r2, r0)
            return
    }

    public final void notifyActivityOfEvent(int r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.viewmodel.c r0 = r0.notifyActivityOfChanges
            if (r0 == 0) goto L7
            r0.notifyEvent(r1, r2)
        L7:
            return
    }

    public final void notifyActivityStickyEvent(int r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.viewmodel.c r0 = r0.notifyActivityOfChanges
            if (r0 == 0) goto L7
            r0.notifyStickyEvent(r1, r2)
        L7:
            return
    }

    public final void notifyStickyEvent(int r2) {
            r1 = this;
            r0 = 0
            r1.notifyActivityStickyEvent(r2, r0)
            return
    }

    public void observeChangesForNavigationFragment() {
            r4 = this;
            r4.startListeningAppEvents()
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto L14
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$1 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$1
            r2.<init>(r4, r1)
            r1 = 1
            r0.observeEvent(r1, r2)
        L14:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto L25
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$2 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$2
            r2.<init>(r4, r1)
            r1 = 2
            r0.observeEvent(r1, r2)
        L25:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto L36
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$3 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$3
            r2.<init>(r4, r1)
            r1 = 3
            r0.observeEvent(r1, r2)
        L36:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto L47
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$4 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$4
            r2.<init>(r4, r1)
            r1 = 4
            r0.observeEvent(r1, r2)
        L47:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto L59
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$5 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$5
            r2.<init>(r4, r1)
            r1 = 8
            r0.observeEvent(r1, r2)
        L59:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto L6b
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$6 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$6
            r2.<init>(r4, r1)
            r1 = 83
            r0.observeEvent(r1, r2)
        L6b:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto L7d
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$7 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$7
            r2.<init>(r4, r1)
            r1 = 10
            r0.observeEvent(r1, r2)
        L7d:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto L8e
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$8 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$8
            r2.<init>(r4, r1)
            r1 = 7
            r0.observeEvent(r1, r2)
        L8e:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto La0
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$9 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$9
            r2.<init>(r4, r1)
            r1 = 11
            r0.observeEvent(r1, r2)
        La0:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto Lb2
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$10 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$10
            r2.<init>(r4, r1)
            r1 = 46
            r0.observeEvent(r1, r2)
        Lb2:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto Lc4
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$11 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$11
            r2.<init>(r4, r1)
            r1 = 65
            r0.observeEvent(r1, r2)
        Lc4:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto Ld6
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$12 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$12
            r2.<init>(r4, r1)
            r1 = 66
            r0.observeEvent(r1, r2)
        Ld6:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto Le8
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$13 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$13
            r2.<init>(r4, r1)
            r1 = 74
            r0.observeEvent(r1, r2)
        Le8:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto Lfa
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$14 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$14
            r2.<init>(r4, r1)
            r1 = 64
            r0.observeEvent(r1, r2)
        Lfa:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromPlayer
            if (r0 != 0) goto L100
            goto L185
        L100:
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$15 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$15
            r2.<init>(r4, r1)
            r1 = 39
            r0.observeAttribute(r1, r2)
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromPlayer
            if (r0 == 0) goto L120
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$16 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$16
            r2.<init>(r4, r1)
            r1 = 40
            r0.observeAttribute(r1, r2)
        L120:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromPlayer
            if (r0 == 0) goto L132
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$17 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$17
            r2.<init>(r4, r1)
            r1 = 41
            r0.observeAttribute(r1, r2)
        L132:
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.library.model.LibraryViewModel> r1 = com.apple.android.music.library.model.LibraryViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.common.BaseActivityFragment$l r1 = new com.apple.android.music.common.BaseActivityFragment$l
            r1.<init>(r4)
            com.apple.android.music.common.BaseActivityFragment$m r2 = new com.apple.android.music.common.BaseActivityFragment$m
            r2.<init>(r4)
            com.apple.android.music.common.BaseActivityFragment$n r3 = new com.apple.android.music.common.BaseActivityFragment$n
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            com.apple.android.music.library.model.LibraryViewModel r0 = observeChangesForNavigationFragment$lambda$12(r0)
            androidx.lifecycle.MutableLiveData r0 = r0.getPlaylistSessionEventMutableLiveData()
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.d r2 = new com.apple.android.music.common.d
            r2.<init>(r4)
            r0.observe(r1, r2)
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto L173
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$19 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$19
            r2.<init>(r4, r1)
            r1 = 58
            r0.observeEvent(r1, r2)
        L173:
            com.apple.android.music.viewmodel.d r0 = r4.observeChangesFromActivity
            if (r0 == 0) goto L185
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$20 r2 = new com.apple.android.music.common.BaseActivityFragment$observeChangesForNavigationFragment$20
            r2.<init>(r4, r1)
            r4 = 45
            r0.observeAttribute(r4, r2)
        L185:
            return
    }

    public void onAddToLibraryFailedMLEvent(com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public boolean onBackPressed() {
            r2 = this;
            boolean r0 = r2.isFragmentFinishing()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            androidx.fragment.app.G r0 = r2.getChildFragmentManager()
            boolean r0 = r0.Q()
            if (r0 == 0) goto L13
            return r1
        L13:
            androidx.fragment.app.G r0 = r2.getChildFragmentManager()
            int r0 = r0.H()
            if (r0 != 0) goto L1e
            return r1
        L1e:
            androidx.fragment.app.G r2 = r2.getChildFragmentManager()
            r2.T()
            r2 = 1
            return r2
    }

    public void onBookKeeperUpdateEvent(com.apple.android.music.player.bookkeeper.BookKeeperUpdateEvent r1) {
            r0 = this;
            return
    }

    public void onBottomSheetCollapsed() {
            r0 = this;
            return
    }

    public void onBottomSheetExpanded() {
            r0 = this;
            return
    }

    public void onBottomSheetSlide(float r1) {
            r0 = this;
            return
    }

    public void onBrowserConnected(J4.C1483x r1) {
            r0 = this;
            java.lang.String r0 = "mediaBrowser"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r6) {
            r5 = this;
            super.onCreate(r6)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r5.getFloatingElementsViewModel()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r5.getFloatingElementsViewModel()
            int r1 = r1.getDefaultGradientBaseColor()
            r0.setContainerGradientsBaseColor(r1)
            com.apple.android.music.common.BaseActivityFragment$o r0 = new com.apple.android.music.common.BaseActivityFragment$o
            r0.<init>(r5)
            r5.mPlayerExpandedSubscriber = r0
            com.apple.android.music.common.BaseActivityFragment$p r0 = new com.apple.android.music.common.BaseActivityFragment$p
            r0.<init>(r5)
            r5.mPlayerCollapsedSubscriber = r0
            com.apple.android.music.common.BaseActivityFragment$q r0 = new com.apple.android.music.common.BaseActivityFragment$q
            r0.<init>(r5)
            r5.mPlayerSlideSubscriber = r0
            r5.initViewModels()
            r5.parseInitialBundleArguments()
            com.apple.android.music.utils.J0 r0 = new com.apple.android.music.utils.J0
            r0.<init>()
            r5.storeHelper = r0
            com.apple.android.music.common.views.l0 r0 = new com.apple.android.music.common.views.l0
            r0.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r0.f42610a = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f42611b = r1
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r0.f42612c = r1
            if (r6 == 0) goto L76
            java.lang.String r1 = "scroll_state_bundle"
            android.os.Bundle r6 = r6.getBundle(r1)
            if (r6 == 0) goto L76
            java.util.Set r1 = r6.keySet()
            java.util.Iterator r1 = r1.iterator()
        L60:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L76
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            android.os.Parcelable r3 = r6.getParcelable(r2)
            java.util.HashMap r4 = r0.f42611b
            r4.put(r2, r3)
            goto L60
        L76:
            r5.scrollStateHolder = r0
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r6 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r6 = r6.areMusicVideosAllowed()
            r5.areMusicVideosAllowed = r6
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreateOptionsMenu(android.view.Menu r2, android.view.MenuInflater r3) {
            r1 = this;
            java.lang.String r0 = "menu"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.clear()
            int r0 = r1.getOptionsMenuLayout()
            if (r0 == 0) goto L1a
            int r0 = r1.getOptionsMenuLayout()
            r3.inflate(r0, r2)
        L1a:
            super.onCreateOptionsMenu(r2, r3)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r5, r0)
            android.view.View r5 = super.onCreateView(r5, r6, r7)
            lh.b r6 = p248lh.b.b()
            java.lang.Object r7 = r4.mPlayerExpandedSubscriber
            r0 = 0
            r6.j(r0, r7, r0)
            lh.b r6 = p248lh.b.b()
            java.lang.Object r7 = r4.mPlayerCollapsedSubscriber
            r6.j(r0, r7, r0)
            lh.b r6 = p248lh.b.b()
            java.lang.Object r7 = r4.mPlayerSlideSubscriber
            r6.j(r0, r7, r0)
            androidx.lifecycle.K<java.lang.Runnable> r6 = r4.playOnLaunchObserver
            if (r6 == 0) goto L58
            kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.viewmodel.PlayerActivityViewModel> r7 = com.apple.android.music.viewmodel.PlayerActivityViewModel.class
            vi.d r6 = r6.b(r7)
            com.apple.android.music.common.BaseActivityFragment$r r7 = new com.apple.android.music.common.BaseActivityFragment$r
            r7.<init>(r4)
            com.apple.android.music.common.BaseActivityFragment$s r0 = new com.apple.android.music.common.BaseActivityFragment$s
            r0.<init>(r4)
            com.apple.android.music.common.BaseActivityFragment$t r1 = new com.apple.android.music.common.BaseActivityFragment$t
            r1.<init>(r4)
            androidx.lifecycle.d0 r6 = androidx.fragment.app.a0.a(r4, r6, r7, r0, r1)
            com.apple.android.music.viewmodel.PlayerActivityViewModel r6 = onCreateView$lambda$10(r6)
            androidx.lifecycle.H r6 = r6.getLivePlayAction()
            androidx.lifecycle.C r7 = r4.getViewLifecycleOwner()
            androidx.lifecycle.K<java.lang.Runnable> r0 = r4.playOnLaunchObserver
            kotlin.jvm.internal.l.d(r0)
            r6.observe(r7, r0)
        L58:
            int r6 = r4.getOptionsMenuLayout()
            if (r6 == 0) goto L62
            r6 = 1
            r4.setHasOptionsMenu(r6)
        L62:
            com.apple.android.music.common.views.l0 r6 = r4.scrollStateHolder
            if (r6 == 0) goto L88
            android.os.Bundle r7 = r6.f42612c
            if (r7 == 0) goto L88
            java.util.Set r0 = r7.keySet()
            java.util.Iterator r0 = r0.iterator()
        L72:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L88
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            android.os.Parcelable r2 = r7.getParcelable(r1)
            java.util.HashMap r3 = r6.f42611b
            r3.put(r1, r2)
            goto L72
        L88:
            com.apple.android.music.common.BaseActivityFragment$u r6 = new com.apple.android.music.common.BaseActivityFragment$u
            r6.<init>(r4)
            androidx.fragment.app.t r7 = r4.getActivity()
            if (r7 == 0) goto La5
            e.y r7 = r7.m0()
            if (r7 == 0) goto La5
            androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r7.a(r0, r6)
        La5:
            r4.registerFavoriteUpdateListener()
            return r5
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroy() {
            r1 = this;
            r0 = 0
            r1.observeChangesFromActivity = r0
            r1.fragmentAttributesReaderWriterInterface = r0
            r1.activityLevelAttributesReaderInterface = r0
            super.onDestroy()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r2 = this;
            super.onDestroyView()
            Nj.r0 r0 = r2.notificationCenterJob
            if (r0 == 0) goto Lc
            java.lang.String r1 = "fragment view destroyed"
            J3.I.a(r0, r1)
        Lc:
            r0 = 0
            r2.notificationCenterJob = r0
            java.lang.Object r0 = r2.mPlayerExpandedSubscriber
            if (r0 == 0) goto L1c
            lh.b r0 = p248lh.b.b()
            java.lang.Object r1 = r2.mPlayerExpandedSubscriber
            r0.l(r1)
        L1c:
            java.lang.Object r0 = r2.mPlayerCollapsedSubscriber
            if (r0 == 0) goto L29
            lh.b r0 = p248lh.b.b()
            java.lang.Object r1 = r2.mPlayerCollapsedSubscriber
            r0.l(r1)
        L29:
            java.lang.Object r0 = r2.mPlayerSlideSubscriber
            if (r0 == 0) goto L36
            lh.b r0 = p248lh.b.b()
            java.lang.Object r1 = r2.mPlayerSlideSubscriber
            r0.l(r1)
        L36:
            com.apple.android.music.viewmodel.d r0 = r2.observeChangesFromActivity
            if (r0 == 0) goto L3f
            if (r0 == 0) goto L3f
            r0.clearAllObservers(r2)
        L3f:
            com.apple.android.music.common.views.l0 r2 = r2.scrollStateHolder
            if (r2 == 0) goto L4f
            if (r2 == 0) goto L4f
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r2.f42612c = r0
            r2.b(r0)
        L4f:
            return
    }

    public void onFragmentChange(com.apple.android.music.viewmodel.a r4, com.apple.android.music.common.I0.b r5, boolean r6) {
            r3 = this;
            if (r4 != 0) goto L3
            goto L4c
        L3:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r0 = 28
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            java.lang.Object r0 = r4.getAttributeValue(r0, r1, r5)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.l.e(r0, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3.setToolbarCollapseViewVisible(r0)
            r0 = 47
            java.lang.Object r5 = r4.getAttributeValue(r0, r1, r5)
            java.lang.String r0 = "getAttributeValue(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r3.setDisplayOfflineBanner(r5)
            kc.a r5 = r3.getDefaultConfigCollapsingToolbarPayload()
            r0 = 29
            java.lang.Class<kc.a> r1 = p225kc.a.class
            java.lang.Object r4 = r4.getAttributeValue(r0, r1, r5)
            kc.a r4 = (p225kc.a) r4
            boolean r5 = p202ja.Y.f()
            r4.f62815f = r5
            r3.initializeToolbarCollapseViewVisible(r4)
            if (r6 == 0) goto L4c
            r4 = 0
            com.apple.android.music.metrics.c.i(r3, r4)
        L4c:
            return
    }

    public void onFragmentChange(boolean r3) {
            r2 = this;
            androidx.fragment.app.o r0 = r2.getParentFragment()
            if (r0 == 0) goto Lf
            androidx.fragment.app.o r0 = r2.getParentFragment()
            boolean r0 = r0 instanceof androidx.navigation.fragment.NavHostFragment
            if (r0 != 0) goto Lf
            return
        Lf:
            com.apple.android.music.viewmodel.b r0 = r2.fragmentAttributesReaderWriterInterface
            com.apple.android.music.common.I0$b r1 = r2.getCallback()
            r2.onFragmentChange(r0, r1, r3)
            return
    }

    public void onFragmentHidden(boolean r1) {
            r0 = this;
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onHiddenChanged(boolean r1) {
            r0 = this;
            super.onHiddenChanged(r1)
            if (r1 != 0) goto Le
            boolean r1 = r0.isVisible()
            if (r1 == 0) goto Le
            r0.refreshFloatingElementsState()
        Le:
            return
    }

    public void onNetworkConnectionStateChangeEvent() {
            r4 = this;
            androidx.lifecycle.f0 r0 = r4.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r4.getDefaultViewModelProviderFactory()
            s3.a r2 = r4.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "store"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "factory"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "defaultCreationExtras"
            u3.d r0 = B3.b.b(r2, r3, r0, r1, r2)
            java.lang.Class<com.apple.android.music.common.BaseViewModel> r1 = com.apple.android.music.common.BaseViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            if (r2 == 0) goto L4f
            java.lang.String r3 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r2 = r3.concat(r2)
            androidx.lifecycle.b0 r0 = r0.a(r2, r1)
            com.apple.android.music.common.BaseViewModel r0 = (com.apple.android.music.common.BaseViewModel) r0
            r0.updateNetworkConnectionStatus()
            android.view.View r0 = r4.errorPage
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r0.getTag()
            java.lang.String r1 = "NETWORK_ERROR_TAG"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L4b
            r4.reload()
            return
        L4b:
            r4.refreshViews()
            return
        L4f:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r4.<init>(r0)
            throw r4
    }

    public void onNewIntent(android.content.Intent r1) {
            r0 = this;
            return
    }

    public void onPageContentReady(java.lang.String r1) {
            r0 = this;
            r0.pageUrl = r1
            java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r0.pageEventExtraFields
            com.apple.android.music.metrics.c.i(r0, r1)
            com.apple.android.music.viewmodel.c r0 = r0.notifyActivityOfChanges
            if (r0 == 0) goto L11
            if (r0 == 0) goto L11
            r1 = 6
            r0.notifyEvent(r1)
        L11:
            return
    }

    public void onRemoveFromLibraryFailedMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void onRemoveItemFromPlaylistSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromPlaylistSuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void onRemoveOfflineAvailableFailedMLEvent(com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onResume() {
            r1 = this;
            super.onResume()
            boolean r0 = r1.isHidden()
            if (r0 != 0) goto L12
            boolean r0 = r1.isVisible()
            if (r0 == 0) goto L12
            r1.refreshFloatingElementsState()
        L12:
            return
    }

    public void onSVPlaylistSessionEvent(com.apple.android.medialibrary.playlist.events.f r7) {
            r6 = this;
            java.lang.String r0 = "svPlaylistSessionEvent"
            kotlin.jvm.internal.l.g(r7, r0)
            com.apple.android.medialibrary.playlist.events.f$a r0 = com.apple.android.medialibrary.playlist.events.f.a.DUPLICATES_DIALOG
            com.apple.android.medialibrary.playlist.events.f$a r1 = r7.f37813a
            if (r1 != r0) goto L6d
            com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r7 = (com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent) r7
            int r0 = r7.f37806c
            r1 = 1
            if (r0 != r1) goto L1a
            r0 = 2132018318(0x7f14048e, float:1.967494E38)
            java.lang.String r0 = r6.getString(r0)
            goto L2d
        L1a:
            int r0 = r7.f37805b
            if (r0 != r1) goto L26
            r0 = 2132018317(0x7f14048d, float:1.9674937E38)
            java.lang.String r0 = r6.getString(r0)
            goto L2d
        L26:
            r0 = 2132018316(0x7f14048c, float:1.9674935E38)
            java.lang.String r0 = r6.getString(r0)
        L2d:
            kotlin.jvm.internal.l.d(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 2
            r1.<init>(r2)
            com.apple.android.music.commerce.fragments.b$d r2 = new com.apple.android.music.commerce.fragments.b$d
            r3 = 2132017795(0x7f140283, float:1.9673878E38)
            java.lang.String r3 = r6.getString(r3)
            Gf.a r4 = new Gf.a
            r5 = 1
            r4.<init>(r7, r5)
            r2.<init>(r3, r4)
            r1.add(r2)
            com.apple.android.music.commerce.fragments.b$d r2 = new com.apple.android.music.commerce.fragments.b$d
            r3 = 2132017801(0x7f140289, float:1.967389E38)
            java.lang.String r3 = r6.getString(r3)
            com.apple.android.music.common.c r4 = new com.apple.android.music.common.c
            r4.<init>(r7, r6)
            r2.<init>(r3, r4)
            com.apple.android.music.commerce.fragments.b$c r7 = I6.P.d(r1, r2)
            r2 = 0
            r7.f40223a = r2
            r7.f40224b = r0
            r7.f40225c = r1
            r0 = 0
            r7.f40226d = r0
            r6.showCommonDialog(r7)
        L6d:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSaveInstanceState(r2)
            com.apple.android.music.common.views.l0 r1 = r1.scrollStateHolder
            if (r1 == 0) goto L1b
            if (r1 == 0) goto L1b
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.b(r0)
            java.lang.String r1 = "scroll_state_bundle"
            r2.putBundle(r1, r0)
        L1b:
            return
    }

    public void onSetOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void onSignInCancelled() {
            r0 = this;
            return
    }

    public void onSignInSuccessful() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
            r2 = this;
            super.onStop()
            boolean r0 = r2.isMetricEnabled()
            if (r0 == 0) goto L28
            N8.d r0 = r2.getMetricImpressionLogger()
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            if (r0 != 0) goto L12
            goto L28
        L12:
            java.util.ArrayList r0 = r0.f()
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L28
            com.apple.android.music.figarometrics.events.ImpressionEvent r1 = new com.apple.android.music.figarometrics.events.ImpressionEvent
            r1.<init>(r2, r0)
            N8.j r2 = N8.j.c()
            r2.d(r1)
        L28:
            return
    }

    public void onStoreFrontUpdateEvent(com.apple.android.music.commerce.events.StoreFrontUpdateEvent r1) {
            r0 = this;
            return
    }

    public void onSubscriptionStatusUpdateEvent(I7.b r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void onSupportNavigateUp() {
            r0 = this;
            return
    }

    public void onTitleViewScrolled(int r1, float r2) {
            r0 = this;
            com.apple.android.music.common.I0$b r0 = r0.titleScrollCallback
            if (r0 == 0) goto L9
            if (r0 == 0) goto L9
            r0.onTitleViewScrolled(r1, r2)
        L9:
            return
    }

    public void onUndoRemoveFromLibraryEvent(com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent r1) {
            r0 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            r2.observeChangesForNavigationFragment()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r2.getFloatingElementsViewModel()
            androidx.lifecycle.H r3 = r3.isTopGradientVisible()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            F7.r r0 = new F7.r
            r1 = 6
            r0.<init>(r2, r1)
            com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r2.getFloatingElementsViewModel()
            androidx.lifecycle.H r3 = r3.isBottomGradientVisible()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            O.g1 r0 = new O.g1
            r1 = 5
            r0.<init>(r2, r1)
            com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r2.getFloatingElementsViewModel()
            androidx.lifecycle.H r3 = r3.getContainerGradientsBaseColor()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            Sa.L r0 = new Sa.L
            r1 = 4
            r0.<init>(r2, r1)
            com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r2.getFloatingElementsViewModel()
            androidx.lifecycle.H r3 = r3.getContainerTopGradientOverlayColor()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            Aa.a r0 = new Aa.a
            r1 = 7
            r0.<init>(r2, r1)
            com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r2.getFloatingElementsViewModel()
            androidx.lifecycle.H r3 = r3.getContainerBottomGradientOverlayColor()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            S.M0 r0 = new S.M0
            r1 = 7
            r0.<init>(r2, r1)
            com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r2.getFloatingElementsViewModel()
            androidx.lifecycle.H r3 = r3.getFloatingElementColorScheme()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            O4.D r0 = new O4.D
            r1 = 4
            r0.<init>(r2, r1)
            com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r2.getFloatingElementsViewModel()
            androidx.lifecycle.H r3 = r3.getSystemBarAppearance()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            U5.N r0 = new U5.N
            r1 = 3
            r0.<init>(r2, r1)
            com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.common.BaseActivityFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r0)
            r3.observe(r4, r2)
            return
    }

    public final void popFragmentsInAddToPlaylist(android.content.Context r2, int r3) {
            r1 = this;
            r2 = 0
        L1:
            if (r2 >= r3) goto Ld
            O4.w r0 = E1.M.g(r1)
            r0.f()
            int r2 = r2 + 1
            goto L1
        Ld:
            return
    }

    public final void popUntilAddMusicFragment() {
            r2 = this;
            O4.w r2 = E1.M.g(r2)
            r0 = 2131361879(0x7f0a0057, float:1.8343523E38)
            r1 = 0
            r2.g(r0, r1)
            return
    }

    public void postAndNotifyActivityAttributeChange(int r2, java.lang.Object r3) {
            r1 = this;
            java.lang.String r0 = "payload"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r1.shouldNotify()
            if (r0 != 0) goto Lc
            goto L13
        Lc:
            com.apple.android.music.viewmodel.c r1 = r1.notifyActivityOfChanges
            if (r1 == 0) goto L13
            r1.setAndPostAttributeChange(r2, r3)
        L13:
            return
    }

    @p020ai.InterfaceC2824d
    public final void pushPlayActivityFeatureName(java.lang.String r2) {
            r1 = this;
            android.os.Bundle r1 = r1.getArguments()
            if (r1 == 0) goto L11
            java.lang.String r2 = "playActivityFeatureName"
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L11
            r1.getString(r2)
        L11:
            return
    }

    public void refreshViews() {
            r1 = this;
            androidx.recyclerview.widget.RecyclerView$f r0 = r1.getAdapter()
            if (r0 == 0) goto L15
            boolean r0 = r1.adapterAllowsExternalRefresh()
            if (r0 == 0) goto L15
            androidx.recyclerview.widget.RecyclerView$f r1 = r1.getAdapter()
            if (r1 == 0) goto L15
            r1.g()
        L15:
            return
    }

    public void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r1) {
            r0 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void reloadViews() {
            r1 = this;
            androidx.recyclerview.widget.RecyclerView$f r0 = r1.getAdapter()
            if (r0 == 0) goto L15
            boolean r0 = r1.adapterAllowsExternalRefresh()
            if (r0 == 0) goto L15
            androidx.recyclerview.widget.RecyclerView$f r1 = r1.getAdapter()
            if (r1 == 0) goto L15
            r1.g()
        L15:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public void scrollToTop() {
            r0 = this;
            return
    }

    public final void setActivityLevelAttributesReaderInterface(com.apple.android.music.viewmodel.a r1) {
            r0 = this;
            r0.activityLevelAttributesReaderInterface = r1
            return
    }

    public final void setAddMusicMode(boolean r2) {
            r1 = this;
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 69
            r1.notifyActivityOfEvent(r0, r2)
            return
    }

    public void setAndNotifyActivityAttributeChange(int r2, java.lang.Object r3) {
            r1 = this;
            boolean r0 = r1.shouldNotify()
            if (r0 != 0) goto L7
            goto Le
        L7:
            com.apple.android.music.viewmodel.c r1 = r1.notifyActivityOfChanges
            if (r1 == 0) goto Le
            r1.setAndNotifyAttributeChange(r2, r3)
        Le:
            return
    }

    public final void setDisplayOfflineBanner(boolean r3) {
            r2 = this;
            com.apple.android.music.common.e r0 = new com.apple.android.music.common.e
            r0.<init>(r2, r3)
            androidx.lifecycle.H r3 = r2.getViewLifecycleOwnerLiveData()
            java.lang.Object r3 = r3.getValue()
            androidx.lifecycle.C r3 = (androidx.lifecycle.C) r3
            if (r3 == 0) goto L15
            r0.invoke()
            return
        L15:
            androidx.lifecycle.H r3 = r2.getViewLifecycleOwnerLiveData()
            com.apple.android.music.common.BaseActivityFragment$setDisplayOfflineBanner$1 r1 = new com.apple.android.music.common.BaseActivityFragment$setDisplayOfflineBanner$1
            r1.<init>(r2, r0)
            r3.observe(r2, r1)
            return
    }

    public final void setDownloadedMusicMode(boolean r2) {
            r1 = this;
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 70
            r1.notifyActivityOfEvent(r0, r2)
            return
    }

    public final void setEditSessionBannerText() {
            r3 = this;
            J9.a r0 = r3.getPlaylistSession()
            if (r0 == 0) goto L35
            J9.a r0 = r3.getPlaylistSession()
            r1 = 0
            if (r0 == 0) goto L1a
            K9.i r0 = r0.z()
            int r0 = r0.a()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L1b
        L1a:
            r0 = r1
        L1b:
            r2 = 46
            r3.setAndNotifyActivityAttributeChange(r2, r0)
            J9.a r0 = r3.getPlaylistSession()
            if (r0 == 0) goto L32
            K9.i r0 = r0.z()
            int r0 = r0.a()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L32:
            r3.writeAttribute(r2, r1)
        L35:
            return
    }

    public void setIsShowLibrarySectionEditMode(boolean r2) {
            r1 = this;
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 71
            r1.notifyActivityOfEvent(r0, r2)
            return
    }

    public final void setObserveChangesFromPlayer(com.apple.android.music.viewmodel.d r1) {
            r0 = this;
            r0.observeChangesFromPlayer = r1
            return
    }

    public final void setPageEventExtraFields(java.util.Map<java.lang.String, ? extends java.lang.Object> r1) {
            r0 = this;
            r0.pageEventExtraFields = r1
            return
    }

    public void setPageReadyForMetric(boolean r1) {
            r0 = this;
            r0.isPageReadyForMetric = r1
            return
    }

    public final void setPageUrl(java.lang.String r1) {
            r0 = this;
            r0.pageUrl = r1
            return
    }

    @p020ai.InterfaceC2824d
    public final void setPlayActivityFeatureName(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "featureName"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public final void setPlayerLevelAttributesReaderInterface(com.apple.android.music.viewmodel.a r1) {
            r0 = this;
            r0.playerLevelAttributesReaderInterface = r1
            return
    }

    public final void setShowOfflineBanner(boolean r1) {
            r0 = this;
            r0.showOfflineBanner = r1
            return
    }

    public final void setTitleScrollCallback(com.apple.android.music.common.I0.b r1) {
            r0 = this;
            r0.titleScrollCallback = r1
            return
    }

    public final void setToolbarCollapseViewVisible(boolean r3) {
            r2 = this;
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r1 = 28
            r2.setAndNotifyActivityAttributeChange(r1, r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.writeAttribute(r1, r3)
            return
    }

    public final boolean shouldAllowPreviewPlayForItem(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L4
            goto L63
        L4:
            boolean r1 = r4.canLoadContent()
            if (r1 != 0) goto L1f
            r5.getTitle()
            r5.getId()
            gc.d r5 = p144gc.d.d()
            android.content.Context r4 = r4.getContext()
            r5.getClass()
            p144gc.d.i(r4)
            return r0
        L1f:
            boolean r1 = r5.isExplicit()
            if (r1 == 0) goto L64
            boolean r1 = p202ja.U.c()
            if (r1 != 0) goto L64
            r5.getTitle()
            r5.getId()
            androidx.fragment.app.t r5 = r4.getActivity()
            if (r5 == 0) goto L63
            boolean r5 = r5.isFinishing()
            if (r5 != 0) goto L63
            kotlin.jvm.internal.H r5 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r5 = r5.b(r1)
            com.apple.android.music.common.BaseActivityFragment$y r1 = new com.apple.android.music.common.BaseActivityFragment$y
            r1.<init>(r4)
            com.apple.android.music.common.BaseActivityFragment$z r2 = new com.apple.android.music.common.BaseActivityFragment$z
            r2.<init>(r4)
            com.apple.android.music.common.BaseActivityFragment$A r3 = new com.apple.android.music.common.BaseActivityFragment$A
            r3.<init>(r4)
            androidx.lifecycle.d0 r4 = androidx.fragment.app.a0.a(r4, r5, r1, r2, r3)
            com.apple.android.music.common.ActivityViewModel r4 = shouldAllowPreviewPlayForItem$lambda$18(r4)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r1 = 14
            r4.notifyEvent(r1, r5)
        L63:
            return r0
        L64:
            r4 = 1
            return r4
    }

    public boolean shouldNotify() {
            r4 = this;
            androidx.fragment.app.t r0 = r4.getActivity()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            androidx.fragment.app.t r0 = r4.getActivity()
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r0 != 0) goto L11
            return r1
        L11:
            androidx.fragment.app.t r0 = r4.getActivity()
            boolean r2 = r0 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            r3 = 0
            if (r2 == 0) goto L1d
            com.apple.android.music.common.activity.TopNavigationActivity r0 = (com.apple.android.music.common.activity.TopNavigationActivity) r0
            goto L1e
        L1d:
            r0 = r3
        L1e:
            if (r0 == 0) goto L25
            com.apple.android.music.common.BaseActivityFragment r0 = r0.Z0()
            goto L26
        L25:
            r0 = r3
        L26:
            if (r0 == r4) goto L3d
            androidx.fragment.app.t r0 = r4.getActivity()
            boolean r2 = r0 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r2 == 0) goto L33
            com.apple.android.music.common.activity.TopNavigationActivity r0 = (com.apple.android.music.common.activity.TopNavigationActivity) r0
            goto L34
        L33:
            r0 = r3
        L34:
            if (r0 == 0) goto L3a
            com.apple.android.music.common.BaseActivityFragment r3 = r0.Y0()
        L3a:
            if (r3 == r4) goto L3d
            return r1
        L3d:
            android.os.Bundle r4 = r4.getArguments()
            r0 = 1
            if (r4 == 0) goto L4b
            boolean r4 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r4)
            if (r4 != r0) goto L4b
            return r1
        L4b:
            return r0
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public void showCommonDialog(com.apple.android.music.commerce.fragments.C3368b.c r2) {
            r1 = this;
            com.apple.android.music.viewmodel.c r1 = r1.notifyActivityOfChanges
            if (r1 == 0) goto L9
            r0 = 17
            r1.notifyEvent(r0, r2)
        L9:
            return
    }

    public final void showContextualUpsell(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r0 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            r0.<init>()
            java.lang.String r1 = "contextualUpsell"
            r0.f51550a = r1
            r1 = 0
            r0.f51551b = r1
            r0.f51552c = r1
            r0.f51553d = r3
            r3 = 15
            r2.notifyActivityOfEvent(r3, r0)
            return
    }

    public final void showUpsell() {
            r3 = this;
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r0 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            java.lang.String r1 = "subscribe"
            r2 = 0
            r0.<init>(r1, r2, r2)
            r1 = 15
            r3.notifyActivityOfEvent(r1, r0)
            return
    }

    public final void startActivityOrFragment(android.content.Intent r2, int r3) {
            r1 = this;
            com.apple.android.music.viewmodel.c r1 = r1.notifyActivityOfChanges
            if (r1 == 0) goto L12
            kc.b r0 = new kc.b
            r0.<init>()
            r0.f62817a = r3
            r0.f62818b = r2
            r2 = 52
            r1.notifyEvent(r2, r0)
        L12:
            return
    }

    public void updateItemAt(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            java.util.Objects.toString(r2)
            boolean r0 = r2 instanceof M9.t
            if (r0 == 0) goto L12
            M9.t r2 = (M9.t) r2
            com.apple.android.music.storeapi.model.UserProfile r0 = r2.f12369a
            com.apple.android.music.storeapi.model.UserProfileImage r0 = r0.getProfileImage()
            java.util.Objects.toString(r0)
        L12:
            return
    }

    public void updateLikedState(com.apple.android.music.medialibrary.events.ItemLoveSuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void updatePlaybackState(int r1) {
            r0 = this;
            return
    }

    public void updatePlaybackTrack(java.lang.String r1, long r2) {
            r0 = this;
            return
    }

    public boolean useWidescreenLayout() {
            r1 = this;
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r1 = r1.getBoolean(r0)
            return r1
    }

    public void v0() {
            r0 = this;
            r0.isDownloadedMusicMode()
            return
    }

    public final void writeAttribute(int r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.viewmodel.b r0 = r0.fragmentAttributesReaderWriterInterface
            if (r0 == 0) goto L9
            if (r0 == 0) goto L9
            r0.setAttributeValue(r1, r2)
        L9:
            return
    }
}
